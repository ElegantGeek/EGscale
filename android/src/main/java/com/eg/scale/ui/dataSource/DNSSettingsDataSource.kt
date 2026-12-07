// Copyright (c) Tailscale Inc & AUTHORS
// SPDX-License-Identifier: BSD-3-Clause

package com.eg.scale.ui.dataSource

import com.eg.scale.mdm.AlwaysNeverUserDecides
import com.eg.scale.mdm.MDMSettings
import com.eg.scale.mdm.SettingState
import com.eg.scale.ui.localapi.Client
import com.eg.scale.ui.model.Ipn
import com.eg.scale.ui.model.Tailcfg
import com.eg.scale.ui.notifier.Notifier
import com.eg.scale.ui.notifier.SelfNodeUpdate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow

interface DNSSettingsDataSource {
  val prefs: StateFlow<Ipn.Prefs?>
  val dnsSettingsPolicy: StateFlow<SettingState<AlwaysNeverUserDecides>>
  val state: StateFlow<Ipn.State>
  val selfNodeUpdate: StateFlow<SelfNodeUpdate?>

  fun editPrefs(
      scope: CoroutineScope,
      prefs: Ipn.MaskedPrefs,
      callback: (Result<Ipn.Prefs>) -> Unit,
  )

  fun dnsConfig(
      scope: CoroutineScope,
      callback: (Result<Tailcfg.DNSConfig>) -> Unit,
  )
}

class DNSSettingsDataSourceImpl : DNSSettingsDataSource {
  override val prefs = Notifier.prefs
  override val dnsSettingsPolicy = MDMSettings.useTailscaleDNSSettings.flow
  override val state = Notifier.state
  override val selfNodeUpdate = Notifier.selfNodeUpdate

  override fun editPrefs(
      scope: CoroutineScope,
      prefs: Ipn.MaskedPrefs,
      callback: (Result<Ipn.Prefs>) -> Unit,
  ) {
    Client(scope).editPrefs(prefs, callback)
  }

  override fun dnsConfig(
      scope: CoroutineScope,
      callback: (Result<Tailcfg.DNSConfig>) -> Unit,
  ) {
    Client(scope).dnsConfig(callback)
  }
}
