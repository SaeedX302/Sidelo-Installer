// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 Sidelo contributors
package com.rosan.installer.domain.engine.provider

interface InstalledPackageSignatureProvider {
    fun hasSigningCertificate(packageName: String, certificateSha256: String): Boolean
}
