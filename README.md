# EGscale

自建 Tailscale 控制面（Headscale）用的安卓客户端。基于 [tailscale/tailscale-android](https://github.com/tailscale/tailscale-android) 的二次开发版本，只做汉化与官方入口裁剪，不新增功能。

**本项目与 Tailscale Inc. 无任何关联，未获其背书或支持。**「Tailscale」是其各自权利人的商标，本项目仅在上游代码的署名与许可证文本中保留该名称。

## 与上游的差异

| 改动 | 说明 |
|---|---|
| 完整中文界面 | `values-zh-rCN`，334 条，覆盖全部被引用的界面字符串 |
| 应用名 | `EGscale`，包名 `com.eg.scale`（可与官方版共存） |
| 官方登录链路 | 已删除。VPN 授权后不再自动发起官方登录，也不打开 `login.tailscale.com` |
| 官方入口 | 全部保留，点击无动作（首页 Log in、管理后台、账号页增删改、关于页外链等） |
| 自建入口 | 设置 → 账号 → 右上角 ⋮ →「使用自建服务器」/「使用预授权密钥」 |
| 控制端地址 | 修正上游 `ControlURL` 只能经 `Start(Options.UpdatePrefs)` 生效的问题，填了地址会真正生效 |

## 使用

1. 先在服务端准备好 Headscale，拿到控制端域名或预授权密钥；
2. 安装 APK，点「连接」并允许 VPN；
3. 设置 → 账号 → ⋮ →「使用自建服务器」，填入 `https://<你的控制端域名>`；
4. 或选「使用预授权密钥」，填 `hskey-auth-...`，全程不打开浏览器。

## 构建

```bash
export JAVA_HOME=/path/to/jdk21
export ANDROID_HOME=/path/to/Android/Sdk

cd tailscale-android
make libtailscale GOMOBILE_TARGET=android/arm64
cd android && ./gradlew assembleRelease
```

发布签名读取 `android/keystore.properties`（不入库），文件不存在时回落 debug 签名。

## 版本

版本号与上游最新版同步。当前基于 `b110133` / `1.107.2`。

## 许可证

上游代码为 BSD 3-Clause，见 [LICENSE](LICENSE)。本项目的修改同样以 BSD 3-Clause 发布，保留原始版权声明。二进制分发需随附版权声明与本许可证文本。

```
Copyright (c) 2020 Tailscale & AUTHORS. All rights reserved.
Copyright (c) 2026 ElegantGeek (modifications)
```
