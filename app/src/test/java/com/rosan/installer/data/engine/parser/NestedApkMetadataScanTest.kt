// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 Sidelo contributors
package com.rosan.installer.data.engine.parser

import com.rosan.installer.core.device.model.Architecture
import java.io.ByteArrayOutputStream
import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.file.Files
import java.util.Base64
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class NestedApkMetadataScanTest {
    private lateinit var tempDirectory: File
    private lateinit var provider: UnifiedZipFileProvider

    @BeforeTest
    fun setUp() {
        tempDirectory = Files.createTempDirectory("nested-apk-metadata").toFile()
        provider = UnifiedZipFileProvider(CommonsZipFileProvider(), SeekableZipReader())
    }

    @AfterTest
    fun tearDown() {
        tempDirectory.deleteRecursively()
    }

    @Test
    fun `streaming nested APK metadata reads permissions SDK levels and ABIs without a temp copy`() {
        val cache = File(tempDirectory, "cache").apply { mkdirs() }
        val nested = nestedApk(
            manifest = FIXTURE_MANIFEST,
            nativeLib = "lib/arm64-v8a/libfoo.so",
        )
        val container = File(tempDirectory, "bundle.apkm")
        ZipOutputStream(container.outputStream()).use { zip ->
            zip.putNextEntry(ZipEntry("base.apk"))
            zip.write(nested)
            zip.closeEntry()
        }

        provider.open(container).use { archive ->
            val entry = requireNotNull(archive.getEntry("base.apk"))
            val scanned = archive.openEntry(entry).use { scanNestedApkMetadata(it) }
            val decoded = decodeBinaryManifest(scanned.manifestBytes)
            assertEquals("24", decoded.minSdk)
            assertEquals("28", decoded.targetSdk)
            assertEquals(
                listOf("android.permission.INTERNET", "android.permission.CAMERA"),
                decoded.permissions,
            )
            assertEquals(setOf(Architecture.ARM64), scanned.architectures)
        }
        assertTrue(cache.listFiles().isNullOrEmpty())
        assertTrue(tempDirectory.walkTopDown().none { it.name.startsWith("anl_meta_") })
    }

    @Test
    fun `streaming scan rejects a nested APK without a manifest`() {
        val nested = nestedApk(manifest = null, nativeLib = "lib/x86_64/libfoo.so")
        val error = runCatching { scanNestedApkMetadata(nested.inputStream()) }.exceptionOrNull()
        assertTrue(error is java.io.IOException)
    }

    @Test
    fun `streaming scan rejects duplicate manifests so analysis can fall back`() {
        val error = runCatching {
            scanNestedApkMetadata(duplicateManifestZip().inputStream())
        }.exceptionOrNull()
        assertTrue(error is java.io.IOException)
        assertTrue(error.message?.contains("more than one AndroidManifest.xml") == true)
    }

    private fun duplicateManifestZip(): ByteArray {
        fun localEntry(name: String, data: ByteArray): ByteArray {
            val nameBytes = name.toByteArray()
            val crc = java.util.zip.CRC32().apply { update(data) }.value.toInt()
            val header = ByteBuffer.allocate(30 + nameBytes.size).order(ByteOrder.LITTLE_ENDIAN)
            header.putInt(0x04034b50)
            header.putShort(20)
            header.putShort(0)
            header.putShort(0)
            header.putShort(0)
            header.putShort(0)
            header.putInt(crc)
            header.putInt(data.size)
            header.putInt(data.size)
            header.putShort(nameBytes.size.toShort())
            header.putShort(0)
            header.put(nameBytes)
            return header.array() + data
        }
        return localEntry("AndroidManifest.xml", FIXTURE_MANIFEST) +
            localEntry("AndroidManifest.xml", FIXTURE_MANIFEST)
    }

    private fun nestedApk(manifest: ByteArray?, nativeLib: String?): ByteArray {
        val bytes = ByteArrayOutputStream()
        ZipOutputStream(bytes).use { zip ->
            if (manifest != null) {
                zip.putNextEntry(ZipEntry("AndroidManifest.xml"))
                zip.write(manifest)
                zip.closeEntry()
            }
            if (nativeLib != null) {
                zip.putNextEntry(ZipEntry(nativeLib))
                zip.write(byteArrayOf(0x7f, 0x45, 0x4c, 0x46))
                zip.closeEntry()
            }
        }
        return bytes.toByteArray()
    }

    private data class DecodedManifest(
        val minSdk: String?,
        val targetSdk: String?,
        val permissions: List<String>,
    )

    private fun decodeBinaryManifest(bytes: ByteArray): DecodedManifest {
        val data = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
        require(data.getShort(0).toInt() == 0x0003)
        val poolHeaderSize = data.getShort(8 + 2).toInt() and 0xffff
        val poolSize = data.getInt(8 + 4)
        val stringCount = data.getInt(8 + 8)
        val flags = data.getInt(8 + 16)
        val stringsStart = data.getInt(8 + 20)
        val utf8 = flags and (1 shl 8) != 0
        val strings = List(stringCount) { index ->
            val offset = data.getInt(8 + poolHeaderSize + index * 4)
            readPoolString(bytes, 8 + stringsStart + offset, utf8)
        }
        var minSdk: String? = null
        var targetSdk: String? = null
        val permissions = mutableListOf<String>()
        var offset = 8 + poolSize
        while (offset + 8 <= bytes.size) {
            val type = data.getShort(offset).toInt() and 0xffff
            val chunkSize = data.getInt(offset + 4)
            if (chunkSize <= 0) break
            if (type == 0x0102) {
                val name = strings[data.getInt(offset + 20)]
                val attrStart = data.getShort(offset + 24).toInt() and 0xffff
                val attrSize = data.getShort(offset + 26).toInt() and 0xffff
                val attrCount = data.getShort(offset + 28).toInt() and 0xffff
                val attrs = mutableMapOf<String, String>()
                repeat(attrCount) { index ->
                    val attr = offset + 16 + attrStart + index * attrSize
                    val attrName = strings[data.getInt(attr + 4)]
                    val raw = data.getInt(attr + 8)
                    val dataType = bytes[attr + 15].toInt() and 0xff
                    val typed = data.getInt(attr + 16)
                    attrs[attrName] = when {
                        raw >= 0 -> strings[raw]
                        dataType == 0x10 || dataType == 0x11 -> typed.toString()
                        else -> typed.toString()
                    }
                }
                when (name) {
                    "uses-sdk" -> {
                        minSdk = attrs["minSdkVersion"]
                        targetSdk = attrs["targetSdkVersion"]
                    }

                    "uses-permission", "uses-permission-sdk-23", "uses-permission-sdk-m" -> {
                        attrs["name"]?.let(permissions::add)
                    }
                }
            }
            offset += chunkSize
        }
        return DecodedManifest(minSdk, targetSdk, permissions)
    }

    private fun readPoolString(bytes: ByteArray, offset: Int, utf8: Boolean): String {
        var index = offset
        fun readLen8(): Int {
            val first = bytes[index].toInt() and 0xff
            index += 1
            return if (first and 0x80 != 0) {
                val second = bytes[index].toInt() and 0xff
                index += 1
                ((first and 0x7f) shl 8) or second
            } else {
                first
            }
        }
        return if (utf8) {
            readLen8()
            val size = readLen8()
            String(bytes, index, size, Charsets.UTF_8)
        } else {
            val size = (bytes[index].toInt() and 0xff) or ((bytes[index + 1].toInt() and 0xff) shl 8)
            index += 2
            String(bytes, index, size * 2, Charsets.UTF_16LE)
        }
    }

    private companion object {
        // Binary manifest produced from a minSdk 24 / targetSdk 28 package that
        // requests INTERNET and CAMERA.
        val FIXTURE_MANIFEST: ByteArray = Base64.getDecoder().decode(
            "AwAIAGQFAAABABwAGAMAABQAAAAAAAAAAAAAAGwAAAAAAAAAAAAAAA4AAAAaAAAAOAAAAFwAAACCAAAAuAAAAMAAAADSAAAA5AAAABoBAABUAQAAbgEAAI4BAADmAQAA+gEAAAwCAABAAgAAdAIAAJYCAAAFAGwAYQBiAGUAbAAAAAQAbgBhAG0AZQAAAA0AbQBpAG4AUwBkAGsAVgBlAHIAcwBpAG8AbgAAABAAdABhAHIAZwBlAHQAUwBkAGsAVgBlAHIAcwBpAG8AbgAAABEAYwBvAG0AcABpAGwAZQBTAGQAawBWAGUAcgBzAGkAbwBuAAAAGQBjAG8AbQBwAGkAbABlAFMAZABrAFYAZQByAHMAaQBvAG4AQwBvAGQAZQBuAGEAbQBlAAAAAgAxADcAAAAHAEUAeABhAG0AcABsAGUAAAAHAGEAbgBkAHIAbwBpAGQAAAAZAGEAbgBkAHIAbwBpAGQALgBwAGUAcgBtAGkAcwBzAGkAbwBuAC4AQwBBAE0ARQBSAEEAAAAbAGEAbgBkAHIAbwBpAGQALgBwAGUAcgBtAGkAcwBzAGkAbwBuAC4ASQBOAFQARQBSAE4ARQBUAAAACwBhAHAAcABsAGkAYwBhAHQAaQBvAG4AAAAOAGUAeABhAG0AcABsAGUALgBiAHUAbgBkAGwAZQAAACoAaAB0AHQAcAA6AC8ALwBzAGMAaABlAG0AYQBzAC4AYQBuAGQAcgBvAGkAZAAuAGMAbwBtAC8AYQBwAGsALwByAGUAcwAvAGEAbgBkAHIAbwBpAGQAAAAIAG0AYQBuAGkAZgBlAHMAdAAAAAcAcABhAGMAawBhAGcAZQAAABgAcABsAGEAdABmAG8AcgBtAEIAdQBpAGwAZABWAGUAcgBzAGkAbwBuAEMAbwBkAGUAAAAYAHAAbABhAHQAZgBvAHIAbQBCAHUAaQBsAGQAVgBlAHIAcwBpAG8AbgBOAGEAbQBlAAAADwB1AHMAZQBzAC0AcABlAHIAbQBpAHMAcwBpAG8AbgAAAAgAdQBzAGUAcwAtAHMAZABrAAAAAACAAQgAIAAAAAEAAQEDAAEBDAIBAXACAQFyBQEBcwUBAQABEAAYAAAAAgAAAP////8IAAAADQAAAAIBEACIAAAAAgAAAP//////////DgAAABQAFAAFAAAAAAAAAA0AAAAEAAAA/////wgAABAlAAAADQAAAAUAAAAGAAAACAAAAwYAAAD/////DwAAAAwAAAAIAAADDAAAAP////8QAAAA/////wgAABAlAAAA/////xEAAAD/////CAAAEBEAAAACARAATAAAAAQAAAD//////////xMAAAAUABQAAgAAAAAAAAANAAAAAgAAAP////8IAAAQGAAAAA0AAAADAAAA/////wgAABAcAAAAAwEQABgAAAAEAAAA//////////8TAAAAAgEQADgAAAAFAAAA//////////8SAAAAFAAUAAEAAAAAAAAADQAAAAEAAAAKAAAACAAAAwoAAAADARAAGAAAAAUAAAD//////////xIAAAACARAAOAAAAAYAAAD//////////xIAAAAUABQAAQAAAAAAAAANAAAAAQAAAAkAAAAIAAADCQAAAAMBEAAYAAAABgAAAP//////////EgAAAAIBEAA4AAAABwAAAP//////////CwAAABQAFAABAAAAAAAAAA0AAAAAAAAABwAAAAgAAAMHAAAAAwEQABgAAAAHAAAA//////////8LAAAAAwEQABgAAAACAAAA//////////8OAAAAAQEQABgAAAACAAAA/////wgAAAANAAAA",
        )
    }
}
