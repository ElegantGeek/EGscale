// Copyright (c) Tailscale Inc & AUTHORS
// SPDX-License-Identifier: BSD-3-Clause

package com.eg.scale.ui.dataSource

import com.eg.scale.ui.localapi.Client
import com.eg.scale.ui.model.Ipn
import com.eg.scale.ui.notifier.Notifier
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow

interface SubnetRoutingDataSource {
  val prefs: StateFlow<Ipn.Prefs?>

  fun editPrefs(
      scope: CoroutineScope,
      prefsOut: Ipn.MaskedPrefs,
      callback: (Result<Ipn.Prefs>) -> Unit,
  )

  fun reloadPrefs(
      scope: CoroutineScope,
      callback: (Result<Ipn.Prefs>) -> Unit,
  )
}

class SubnetRoutingDataSourceImpl : SubnetRoutingDataSource {
  override val prefs: StateFlow<Ipn.Prefs?> = Notifier.prefs

  override fun editPrefs(
      scope: CoroutineScope,
      prefsOut: Ipn.MaskedPrefs,
      callback: (Result<Ipn.Prefs>) -> Unit,
  ) {
    Client(scope).editPrefs(prefsOut, callback)
  }

  override fun reloadPrefs(
      scope: CoroutineScope,
      callback: (Result<Ipn.Prefs>) -> Unit,
  ) {
    Client(scope).prefs(callback)
  }
}
