// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 Sidelo contributors
package com.rosan.installer.ui.feature.settings.preferred.installer.authorizer

import com.rosan.installer.domain.settings.model.config.Authorizer

data class AuthorizerCustState(
    val authorizer: Authorizer = Authorizer.Shizuku,
    val alwaysUseRootInSystem: Boolean = false,
    val closeSessionCountDown: Int = 5,
    val allowInstallWithoutUserAction: Boolean = false,
)
