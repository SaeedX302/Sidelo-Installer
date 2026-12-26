// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 Sidelo contributors
// Manifest-first streaming follows vvb2060/PackageInstaller's ZipParser.
package com.rosan.installer.data.engine.parser

import com.rosan.installer.core.device.model.Architecture
import com.rosan.installer.domain.engine.exception.DescriptorAnalysisUnsupportedException
import com.rosan.installer.domain.engine.model.source.DataEntity
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream
import java.util.zip.ZipInputStream

internal const val MAX_STREAMING_MANIFEST_BYTES = 4 * 1024 * 1024
internal const val MAX_STREAMING_MANIFEST_PREFIX_BYTES = 32 * 1024 * 1024L
internal const val MAX_NESTED_APK_SCAN_ENTRIES = 8192
internal const val MAX_NESTED_APK_SCAN_BYTES = 256L * 1024 * 1024

/** Stop after the manifest; do not drain the base APK or download later entries. */
internal fun readStreamingApkManifest(
    input: InputStream,
    maxManifestBytes: Int = MAX_STREAMING_MANIFEST_BYTES,
    maxPrefixBytes: Long = MAX_STREAMING_MANIFEST_PREFIX_BYTES,
): ByteArray = ZipInputStream(input).use { zip ->
    var skipped = 0L
    val buffer = ByteArray(16 * 1024)
    repeat(4096) {
        val entry = zip.nextEntry ?: throw IOException("Base APK has no AndroidManifest.xml")
        if (entry.name == "AndroidManifest.xml") return@use readBoundedManifest(zip, maxManifestBytes)
        while (true) {
            val count = zip.read(buffer)
            if (count < 0) break
            skipped += count
            if (skipped > maxPrefixBytes) throw IOException("Base APK manifest exceeds the streaming scan budget")
        }
    }
    throw IOException("Too many APK entries before AndroidManifest.xml")
}

internal fun readBoundedManifest(input: InputStream, maxBytes: Int = MAX_STREAMING_MANIFEST_BYTES): ByteArray = readBoundedArchiveEntry(input, maxBytes, "AndroidManifest.xml")

internal data class NestedApkMetadata(
    val manifestBytes: ByteArray,
    val architectures: Set<Architecture>,
)

/**
 * Reads a nested base APK as a stream: capture AndroidManifest.xml and scan
 * native library entry names under lib/ without writing the APK to a temp file.
 */
internal fun scanNestedApkMetadata(
    input: InputStream,
    maxManifestBytes: Int = MAX_STREAMING_MANIFEST_BYTES,
    maxEntries: Int = MAX_NESTED_APK_SCAN_ENTRIES,
    maxUncompressedBytes: Long = MAX_NESTED_APK_SCAN_BYTES,
): NestedApkMetadata {
    var manifestBytes: ByteArray? = null
    val architectures = mutableSetOf<Architecture>()
    var entryCount = 0
    var uncompressedBytes = 0L
    val buffer = ByteArray(16 * 1024)
    ZipInputStream(input).use { zip ->
        var entry = zip.nextEntry
        while (entry != null) {
            entryCount += 1
            if (entryCount > maxEntries) {
                throw IOException("Nested APK exceeds the streaming entry scan budget")
            }
            val name = entry.name
            val isDirectory = entry.isDirectory || name.endsWith("/")
            if (!isDirectory) {
                architectureFromNativeLibraryName(name)?.let(architectures::add)
            }
            if (!isDirectory && name == "AndroidManifest.xml") {
                if (manifestBytes != null) {
                    throw IOException("Nested APK has more than one AndroidManifest.xml")
                }
                manifestBytes = readBoundedManifest(zip, maxManifestBytes)
                uncompressedBytes += manifestBytes.size
            } else {
                while (true) {
                    val count = zip.read(buffer)
                    if (count < 0) break
                    uncompressedBytes += count
                    if (uncompressedBytes > maxUncompressedBytes) {
                        throw IOException("Nested APK exceeds the streaming scan budget")
                    }
                }
            }
            if (uncompressedBytes > maxUncompressedBytes) {
                throw IOException("Nested APK exceeds the streaming scan budget")
            }
            zip.closeEntry()
            entry = zip.nextEntry
        }
    }
    return NestedApkMetadata(
        manifestBytes = manifestBytes ?: throw IOException("Base APK has no AndroidManifest.xml"),
        architectures = architectures,
    )
}

private fun architectureFromNativeLibraryName(name: String): Architecture? {
    if (!name.startsWith("lib/") || !name.endsWith(".so") || name.count { it == '/' } < 2) return null
    return Architecture.fromArchString(name.split('/')[1]).takeIf { it != Architecture.UNKNOWN }
}

/** JSON sidecars must not turn a metadata probe into an unbounded network download. */
internal fun UnifiedZipFile.openContainerMetadata(entry: UnifiedZipEntry): InputStream {
    val source = file
    if (source !is DataEntity.FileDescriptorEntity || !source.isNetworkSource) return openEntry(entry)
    return try {
        openEntry(entry).use { readBoundedArchiveEntry(it, MAX_STREAMING_MANIFEST_BYTES, entry.name) }.inputStream()
    } catch (error: IOException) {
        // Type detection must not swallow an over-budget remote sidecar and reinterpret the archive.
        throw DescriptorAnalysisUnsupportedException(source, error)
    }
}

private fun readBoundedArchiveEntry(input: InputStream, maxBytes: Int, name: String): ByteArray {
    require(maxBytes > 0)
    val output = ByteArrayOutputStream(minOf(maxBytes, 16 * 1024))
    val buffer = ByteArray(16 * 1024)
    while (true) {
        val count = input.read(buffer, 0, minOf(buffer.size.toLong(), maxBytes.toLong() - output.size() + 1).toInt())
        if (count < 0) break
        if (output.size().toLong() + count > maxBytes) throw IOException("$name is too large for streaming analysis")
        output.write(buffer, 0, count)
    }
    if (output.size() == 0) throw IOException("Empty $name")
    return output.toByteArray()
}
