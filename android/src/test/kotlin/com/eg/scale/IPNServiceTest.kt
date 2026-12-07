// Copyright (c) Tailscale Inc & AUTHORS
// SPDX-License-Identifier: BSD-3-Clause

package com.eg.scale

import org.junit.Assert.assertEquals
import org.junit.Test

class IPNServiceTest {
  @Test
  fun allowedPackagesIncludeTailscale() {
    val packages =
        packagesForVpnBuilder(
            packagesList = listOf("com.termux"),
            allowPackages = true,
            tailscalePackageName = "com.eg.scale",
            builtInDisallowedPackages = emptyList(),
        )

    assertEquals(listOf("com.termux", "com.eg.scale"), packages)
  }

  @Test
  fun excludedPackagesIncludeBuiltInDisallowedPackages() {
    val packages =
        packagesForVpnBuilder(
            packagesList = listOf("com.example.excluded"),
            allowPackages = false,
            tailscalePackageName = "com.eg.scale",
            builtInDisallowedPackages = listOf("com.example.builtin"),
        )

    assertEquals(listOf("com.example.excluded", "com.example.builtin"), packages)
  }

  @Test
  fun emptyAllowedPackagesDoesNotAddTailscale() {
    val packages =
        packagesForVpnBuilder(
            packagesList = emptyList(),
            allowPackages = true,
            tailscalePackageName = "com.eg.scale",
            builtInDisallowedPackages = emptyList(),
        )

    assertEquals(emptyList<String>(), packages)
  }

  @Test
  fun allowedPackagesDeduplicatesTailscale() {
    val packages =
        packagesForVpnBuilder(
            packagesList = listOf("com.termux", "com.eg.scale"),
            allowPackages = true,
            tailscalePackageName = "com.eg.scale",
            builtInDisallowedPackages = emptyList(),
        )

    assertEquals(listOf("com.termux", "com.eg.scale"), packages)
  }
}
