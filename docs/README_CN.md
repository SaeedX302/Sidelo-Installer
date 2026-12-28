# Sidelo Installer

**Sidelo by TSun Studio** · Install. Manage. Control.

[English](README.md) | **简体中文** | [Español](README_ES.md) | [日本語](README_JA.md) | [Deutsch](README_DE.md)

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![Latest Release](https://img.shields.io/github/v/release/Saeed-io/Sidelo-Installer?label=稳定版)](https://github.com/Saeed-io/Sidelo-Installer/releases/latest)
[![Prerelease](https://img.shields.io/github/v/release/Saeed-io/Sidelo-Installer?include_prereleases&label=测试版)](https://github.com/Saeed-io/Sidelo-Installer/releases)
[![Issues](https://img.shields.io/badge/GitHub-Issues-blue)](https://github.com/Saeed-io/Sidelo-Installer/issues)

> A modern and functional Android app installer. (You know some birds are not meant to be caged, their feathers are just too bright.)

一款应用安装程序，为什么不试试 **Sidelo**？

**Sidelo**（也称为 **Sidelo Installer**）是一款现代 Android 软件包安装器，支持 APK、APKS、APKM 和 XAPK。应用 ID 为 `io.sidelo.installer`。

它旨在替代功能受限的原生或 OEM 安装器，提供更完整的包格式支持、更清晰的安装界面、可按来源定制的配置文件，以及基于 Shizuku、Root、Dhizuku 或系统包管理器模式的特权工作流。

## 系统安装器无法使用时

如果系统或 OEM 自带的软件包安装器反复停止、APK 无法安装，或系统提示应用未安装，可以使用 Sidelo 作为独立的软件包安装器。在 Sidelo 中打开 APK、APKS、APKM、XAPK 或包含 APK 的 ZIP，或在系统允许时将 Sidelo 设为默认安装器。

Sidelo 适用于这些情况：

- 内置安装器崩溃、停止运行，或没有弹出安装界面。
- 需要能直接安装分包（APKS、APKM、XAPK）或 ZIP 内 APK 的 Android 安装器。
- 安装失败时需要更明确的错误说明，例如解析失败、缺少分包、ABI 不匹配或签名冲突。

Sidelo 不会修复系统自带的 Package Installer 应用。损坏、不完整、与设备不兼容，或与已安装应用签名不一致的安装包，仍会被 Android 拒绝。Play Protect 和 OEM 安装检查仍可能拦截安装。静默安装以及部分 OEM 兼容路径需要 Shizuku、Root 或 Dhizuku，除非 Sidelo 已经作为系统包管理器运行。在首页锁定 Sidelo 为默认安装器需要 Shizuku、Root 或 Dhizuku。

当 Sidelo 作为普通用户应用安装、且未使用特权授权时，请先授予 **安装未知应用** 权限。若 Sidelo 已经作为系统包管理器运行，则不会出现该授权提示。更完整的设置说明和故障排查见 [Sidelo 网站](https://sidelo.tsunstudio.cv/)。

## 文档

完整用户指南、安装说明、高级选项、系统集成和 FAQ 见[文档网站](https://sidelo.tsunstudio.cv/)。仓库内说明见 [README_CN.md](README_CN.md)。

## 核心能力

- **安装包格式：** APK、APKS、APKM、XAPK、ZIP 压缩包内 APK，以及批量 APK 安装。
- **对话框批量选择：** 取消单版本安装包行时会清空其文件选择，再次选中时恢复取消前的选择，包括分包和 dex 元数据。两套界面在同一次分析中行为一致；单独修改文件选择或显式全选、清空 APK 会取代已保存的选择。
- **安装流程：** 对话框安装、通知栏后台安装、自动安装、具备权限时的静默安装，以及支持系统上的 Android 16+ 实时活动进度。
- **授权方式：**
  - **Root：** 能以最高权限执行所有特权操作，但冷启动 `app_process` 时性能通常略弱。
  - **Shizuku：** 根据激活方式获得 shell 或 root 权限，通常比直接 Root 响应更快。
  - **Dhizuku：** 受 DevicePolicyManager API 限制，可完成锁定安装器、安装应用等部分操作，但面对其他特权场景能力有限。
  - **无特权：** 完全受系统限制，但 Sidelo 作为系统包管理器运行时可以获得静默安装能力。
- **配置文件：** 定义安装和卸载请求如何处理，包括安装模式、授权覆盖、安装者/请求方信息、目标用户、DexOpt、自动删除、分包选择、黑名单策略和签名门禁。
- **系统集成：** 可从首页状态卡进入默认安装器页面完成锁定，必要时配合 [InxLocker](https://github.com/Chimioo/InxLocker) 等 LSPosed 模块，也可由高级用户作为系统包管理器替换系统安装器。
- **现代界面：** Material 3 Expressive 与 Miuix 两套界面，深色模式、动态取色、高级调色板、系统图标包、多彩对话框、标准通知、实时活动，以及在支持的小米设备上以小米超级岛发送通知。
- **安全控制：** 包名和 SharedUID 黑名单、签名不匹配和未知签名策略门禁、权限预览、安装标志位，以及部分阻止场景的一次性智能建议。

## 支持版本

- **完整支持：** Android SDK 34 - 37.0
- **有限支持：** Android SDK 26 - 33

有限支持表示 Sidelo 可能可以运行，但部分功能会受到 Android 框架、OEM 系统或授权方式限制。

## 下载

- **稳定版：** https://github.com/Saeed-io/Sidelo-Installer/releases/latest
- **Preview 构建：** https://github.com/Saeed-io/Sidelo-Installer/releases
- **CI 构建：** https://github.com/Saeed-io/Sidelo-Installer/actions/workflows/auto-preview-dev.yml
- **GitHub Issues：** https://github.com/Saeed-io/Sidelo-Installer/issues

反馈问题时请尽量使用最新 Preview 或 CI 版本复现，因为 Stable 中的问题可能已经被修复。

Sidelo 现在只发布一个 APK，联网功能由应用内设置控制。发布文件名继续保留 `online` 仅用于兼容旧版应用内更新客户端，不再代表独立的构建变体。

## 构建项目

Sidelo 是 Android Gradle 项目。

### 环境要求

- **JDK 25**，并正确配置 `JAVA_HOME`。
- Android SDK / Android Studio，并安装所需平台和构建工具。
- 用于下载 snapshot `miuix` 依赖的 GitHub Packages 凭据。

### GitHub Packages 认证

GitHub Packages 即使下载公开包也需要认证。请创建一个带有 `read:packages` 权限的 classic personal access token，并写入全局 Gradle 配置：

- Linux / macOS: `~/.gradle/gradle.properties`
- Windows: `%USERPROFILE%\.gradle\gradle.properties`

```properties
gpr.user=YOUR_GITHUB_USERNAME
gpr.key=YOUR_PERSONAL_ACCESS_TOKEN
```

不要把这些凭据提交到仓库中。

### 构建命令

本地 Debug 构建：

```bash
./gradlew assembleUnstableDebug
```

使用单独应用 ID 的 PR 检查构建：

```bash
./gradlew assemblePreviewDebug -PAPP_ID="io.sidelo.installer.test"
```

### 不使用 GitHub Actions 的本地稳定版构建

如果 GitHub Actions 不可用，可以在本地构建已签名的 StableRelease APK：

1. 在仓库根目录创建 `keystore.properties`，或导出 `KEYSTORE_FILE`、`KEYSTORE_PASSWORD`、`KEY_ALIAS` 和 `KEY_PASSWORD`。
2. 运行：

```bash
./scripts/build-release.sh 1.0.0
```

脚本会生成 `release-out/Sidelo-Installer-online-1.0.0.apk` 和 `release-out/mapping-1.0.0.zip`。

使用 GitHub CLI 发布：

```bash
gh release create 1.0.0 \
  release-out/Sidelo-Installer-online-1.0.0.apk \
  release-out/mapping-1.0.0.zip \
  --title "Sidelo Installer 1.0.0"
```

也可以在 GitHub Releases 页面手动上传这两个文件。

## 常见问题

### 系统安装器无法使用，Sidelo 能帮忙吗？

可以，前提是问题出在安装器本身：反复停止、没有弹出确认界面，或无法打开所选安装包。安装 Sidelo 后，用它打开 APK 或分包文件；如果未使用 Shizuku、Root 或 Dhizuku，请授予 **安装未知应用** 权限。若系统允许，可通过 Shizuku、Root 或 Dhizuku 在首页状态卡将 Sidelo 锁定为默认安装器，之后的安装请求会由 Sidelo 处理。

Sidelo 不能让损坏的安装包变得可安装。解析失败、缺少证书、ABI 不匹配或签名冲突，通常意味着需要更换安装包或选择与设备匹配的版本。更完整的故障排查见 [Sidelo 网站](https://sidelo.tsunstudio.cv/)。

### 无法安装 APK，或系统提示应用未安装？

用 Sidelo 打开同一个文件并查看它给出的错误。常见原因包括未授予 **安装未知应用** 权限、存储空间不足、缺少分包、CPU 架构不兼容，或更新包与已安装应用的签名不一致。如果 Sidelo 提示 APK 无效或解析失败，请从可信来源重新下载。

如果损坏的是系统安装器，改用 Sidelo 安装是可行的替代办法。如果是 Android 拒绝了安装包本身，Sidelo 会显示该拒绝结果，而不会绕过系统检查。

### 应该在哪里反馈问题或提问？

可复现的 bug 和明确的 feature request 请提交到 [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues)，如果有好的建议也欢迎提出。一般问题和兼容性讨论请使用 [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues)。

提交 issue 前请先阅读 [CONTRIBUTING.md](../CONTRIBUTING.md)，并按要求提供日志和复现信息。

### 无法锁定 Sidelo 为默认安装器？

部分 OEM 系统会严格限制默认安装器。请从首页状态卡进入默认安装器页面后尝试锁定。如果 ROM 仍然阻止锁定，请配合 [InxLocker](https://github.com/Chimioo/InxLocker) 等 LSPosed 模块使用。

### HyperOS 提示安装系统应用需要有效安装者？

这是 OEM 安全限制。Sidelo 可以通过配置文件声明安装者信息，并在 HyperOS 上默认使用 `com.android.shell` 作为兼容安装者包名。该功能需要 Shizuku 或 Root，Dhizuku 不支持。

### 通知安装进度卡住？

部分 ROM 对后台服务限制很严格。如果通知安装卡住，请将 Sidelo 的后台电量策略设为无限制。Sidelo 会在安装任务结束后短时间内清理前台服务。

### 如何替换系统包管理器？

这是高风险高级操作。简要来说，可以在核心破解后覆盖安装 APK，也可以刷入匹配模块，或在打包 `super` / 制作 ROM 时内置匹配包。刷入或打包前必须确认包名、挂载路径和权限文件与当前 ROM 完全匹配。

详见系统集成文档：https://sidelo.tsunstudio.cv/ ，或本仓库的 [README_CN.md](README_CN.md)。

## 本地化

如需补充或修正翻译，请通过 [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues) 反馈。

## 开源协议

Copyright (C) [iamr0s](https://github.com/iamr0s) and contributors

原始版权声明保留在源文件中。

Sidelo 基于 [GNU General Public License v3](http://www.gnu.org/licenses/gpl-3.0) 开源。

如果你基于 Sidelo 进行开发，需要遵循你所使用的具体源码版本对应的开源协议。

## 致谢

本项目使用了以下项目的代码，或参考了它们的实现：

- [tiann/KernelSU](https://github.com/tiann/KernelSU)
- [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku)
- [zacharee/InstallWithOptions](https://github.com/zacharee/InstallWithOptions)
- [vvb2060/PackageInstaller](https://github.com/vvb2060/PackageInstaller)
- [compose-miuix-ui/miuix](https://github.com/compose-miuix-ui/miuix)
