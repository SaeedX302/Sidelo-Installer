// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2023-2026 iamr0s, Sidelo contributors
package com.rosan.installer.core.resParser.model

data class ArscMapEntryEntity(val parent: Int, val valueMap: Map<Int, ArscValueEntity>) : ArscEntry
