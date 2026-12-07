// Copyright (c) Tailscale Inc & AUTHORS
// SPDX-License-Identifier: BSD-3-Clause

package com.eg.scale.ui.dataSource

import com.eg.scale.App
import com.eg.scale.ui.model.Favorites
import com.eg.scale.ui.model.Netmap
import com.eg.scale.ui.model.StableNodeID
import com.eg.scale.ui.notifier.FavoritesManager
import com.eg.scale.ui.notifier.Notifier
import kotlinx.coroutines.flow.StateFlow

interface PeerDetailsDataSource {
  val netmap: StateFlow<Netmap.NetworkMap?>
  val favorites: StateFlow<Favorites?>
  val isWritingFavorites: StateFlow<Boolean>

  fun toggleFavorite(id: StableNodeID)
}

class PeerDetailsDataSourceImpl : PeerDetailsDataSource {
  private val favoritesManager: FavoritesManager = App.get().favoritesManager

  override val netmap: StateFlow<Netmap.NetworkMap?> = Notifier.netmap
  override val favorites: StateFlow<Favorites?> = favoritesManager.favorites
  override val isWritingFavorites: StateFlow<Boolean> = favoritesManager.writing

  override fun toggleFavorite(id: StableNodeID) {
    favoritesManager.toggleDevice(id)
  }
}
