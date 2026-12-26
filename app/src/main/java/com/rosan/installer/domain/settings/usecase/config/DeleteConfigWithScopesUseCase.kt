// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 Sidelo contributors
package com.rosan.installer.domain.settings.usecase.config

import com.rosan.installer.domain.settings.model.config.ConfigModel
import com.rosan.installer.domain.settings.model.config.DeletedConfigSnapshot
import com.rosan.installer.domain.settings.repository.ConfigRepository

class DeleteConfigWithScopesUseCase(private val configRepo: ConfigRepository) {
    suspend operator fun invoke(model: ConfigModel): DeletedConfigSnapshot = configRepo.deleteWithScopes(model)
}
