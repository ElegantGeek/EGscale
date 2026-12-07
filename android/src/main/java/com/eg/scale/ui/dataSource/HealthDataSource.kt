// Copyright (c) Tailscale Inc & AUTHORS
// SPDX-License-Identifier: BSD-3-Clause

package com.eg.scale.ui.dataSource

import com.eg.scale.App
import com.eg.scale.ui.model.Health
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

interface HealthDataSource {
  val currentWarnings: StateFlow<Set<Health.UnhealthyState>>
}

class HealthDataSourceImpl : HealthDataSource {
  override val currentWarnings: StateFlow<Set<Health.UnhealthyState>> =
      App.get().healthNotifier?.currentWarnings ?: MutableStateFlow(emptySet())
}
