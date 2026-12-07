// Copyright (c) Tailscale Inc & AUTHORS
// SPDX-License-Identifier: BSD-3-Clause

package com.eg.scale.ui.dataSource

import com.eg.scale.App
import com.eg.scale.ui.localapi.Client
import com.eg.scale.ui.model.Ipn
import com.eg.scale.ui.model.IpnState
import com.eg.scale.ui.model.Netmap
import com.eg.scale.ui.notifier.Notifier
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow

interface SettingsDataSource {
  val netmap: StateFlow<Netmap.NetworkMap?>
  val prefs: StateFlow<Ipn.Prefs?>

  fun tailnetLockStatus(
      scope: CoroutineScope,
      callback: (Result<IpnState.NetworkLockStatus>) -> Unit,
  )

  fun isClientLoggingEnabled(): Boolean

  fun setClientLoggingEnabled(enabled: Boolean)
}

class SettingsDataSourceImpl : SettingsDataSource {
  override val netmap = Notifier.netmap
  override val prefs = Notifier.prefs

  override fun tailnetLockStatus(
      scope: CoroutineScope,
      callback: (Result<IpnState.NetworkLockStatus>) -> Unit,
  ) {
    Client(scope).tailnetLockStatus(callback)
  }

  override fun isClientLoggingEnabled() = App.get().isClientLoggingEnabled

  override fun setClientLoggingEnabled(enabled: Boolean) {
    App.get().updateIsClientLoggingEnabled(enabled)
  }
}
