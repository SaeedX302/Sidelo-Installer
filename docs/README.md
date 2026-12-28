# Sidelo Installer

**English** | [简体中文](README_CN.md) | [Español](README_ES.md) | [日本語](README_JA.md) | [Deutsch](README_DE.md)

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![Latest Release](https://img.shields.io/github/v/release/Saeed-io/Sidelo-Installer?label=Stable)](https://github.com/Saeed-io/Sidelo-Installer/releases/latest)
[![Prerelease](https://img.shields.io/github/v/release/Saeed-io/Sidelo-Installer?include_prereleases&label=Preview)](https://github.com/Saeed-io/Sidelo-Installer/releases)

> Install. Manage. Control.

**Sidelo**, also called **Sidelo Installer**, is a modern, open-source Android package installer supporting APK, APKS, APKM and XAPK files. The application id is `io.sidelo.installer`.

Sidelo by TSun Studio replaces limited stock or OEM package installers with a cleaner interface, broader package support, configurable installation profiles, and privileged workflows through Shizuku, Root, Dhizuku, or the system package manager mode.

Documentation: [https://sidelo.tsunstudio.cv/](https://sidelo.tsunstudio.cv/)
Repository guide: [docs/README.md](README.md)
Source: [https://github.com/Saeed-io/Sidelo-Installer](https://github.com/Saeed-io/Sidelo-Installer)

## If the Android package installer is not working

If the stock or OEM package installer keeps stopping, an APK will not install, or Android reports that the app was not installed, Sidelo Installer can handle the install as a separate package installer. Open the APK, APKS, APKM, XAPK, or ZIP in Sidelo, or set Sidelo as the default installer when your ROM allows it.

Sidelo is useful in these cases:

- The built-in installer crashes, stops, or never opens the install screen.
- You need an APK installer for Android that can open split packages (APKS, APKM, XAPK) or APKs inside a ZIP without extracting them first.
- You want a clearer error when installation fails, such as a parse error, missing split, ABI mismatch, or signature conflict.

Sidelo does not repair the system Package Installer app. Android still rejects packages that are corrupted, incomplete, incompatible with the device, or signed differently from an installed update. Play Protect and OEM install checks can still block an install. Silent install and some OEM compatibility paths require Shizuku, Root, or Dhizuku, unless Sidelo is already running as the system package installer. Locking Sidelo as the default installer from the Home page needs Shizuku, Root, or Dhizuku.

When Sidelo is installed as a user app without a privileged authorizer, grant the **Install unknown apps** permission before installing. That prompt is skipped when Sidelo is already running as the system package installer. For setup steps and fuller troubleshooting, see the [Sidelo website](https://sidelo.tsunstudio.cv/).

## Highlights

- **Package formats:** APK, APKS, APKM, XAPK, APK files inside ZIP archives, and batch APK installation.
- **Dialog batch selection:** clearing a single-version package row clears its files; selecting it again restores the file choices from before clearing, including split and dex metadata choices. This applies to both UI styles within the same analysis; individual file edits or explicit APK-wide selection changes supersede the saved choices.
- **Install flows:** dialog installation, background notification installation, automatic installation, silent installation when privileges allow it, and Android 16+ Live Activity progress on supported systems.
- **Authorizers:**
  - **Root:** can perform all privileged operations, but may be slower because of cold `app_process` startup.
  - **Shizuku:** obtains shell or root capabilities depending on how it is activated, and is usually faster than direct Root.
  - **Dhizuku:** can perform DevicePolicyManager-based operations such as default installer locking and app installation, but is limited for other privileged tasks.
  - **None:** is fully limited by the system, but can silently install when Sidelo is running as the system package installer.
- **Profiles:** define how installation and uninstallation requests are handled, including install mode, authorizer override, installer/requester metadata, target user, DexOpt, auto-delete behavior, split selection, blacklist policy, and signature gates.
- **System integration:** Sidelo can be locked as the default installer from the Home page status card, used with LSPosed modules such as [InxLocker](https://github.com/Chimioo/InxLocker), or installed as a replacement system package manager by advanced users.
- **Modern UI:** Material 3 Expressive and Miuix interface styles, dark mode, dynamic color, advanced palettes, system icon packs, colorful dialogs, standard notifications, Live Activity, and Xiaomi HyperOS-style island notifications on supported Xiaomi devices.
- **Safety controls:** package-name and SharedUID blacklists, signature mismatch and unknown-signature policy gates, permission preview with permission changes on update, install flags, one-time smart suggestions for selected blocked cases, and a native architecture chip (the shipped ABI such as arm64-v8a or armeabi-v7a, multi-ABI, or no native code) with a warning when an update drops the installed app's architecture.

## Supported Android Versions

- **Full support:** Android SDK 34 - 37.0
- **Limited support:** Android SDK 26 - 33

Limited support means Sidelo may work, but some features can be unavailable or behave differently because of Android framework, OEM, or authorizer limitations.

## Downloads

- **Releases:** https://github.com/Saeed-io/Sidelo-Installer/releases
- **CI builds:** https://github.com/Saeed-io/Sidelo-Installer/actions

When reporting bugs, please reproduce them on the latest preview or CI build whenever possible.

Sidelo is published as a single APK. Network access is controlled by an in-app setting. The release filename continues to include `online` only for compatibility with older in-app update clients; it no longer identifies a separate build variant.

## Building

Sidelo Installer is an Android Gradle project.

### Prerequisites

- **JDK 25** with `JAVA_HOME` configured correctly.
- Android SDK / Android Studio with the required platform and build tools installed.
- GitHub Packages credentials for the snapshot `miuix` dependency.

### GitHub Packages Authentication

GitHub Packages requires authentication even for public packages. Add your GitHub username and a classic personal access token with the `read:packages` scope to your global Gradle properties file:

- Linux / macOS: `~/.gradle/gradle.properties`
- Windows: `%USERPROFILE%\.gradle\gradle.properties`

```properties
gpr.user=YOUR_GITHUB_USERNAME
gpr.key=YOUR_PERSONAL_ACCESS_TOKEN
```

Do not commit these credentials to this repository.

### Build Commands

For a local debug build:

```bash
./gradlew assembleUnstableDebug
```

For a PR-style test build with a separate application id:

```bash
./gradlew assemblePreviewDebug -PAPP_ID="io.sidelo.installer.test"
```

### Local stable release without GitHub Actions

GitHub Actions may be unavailable. Build a signed StableRelease APK locally:

1. Create `keystore.properties` in the repository root, or export `KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, and `KEY_PASSWORD`.
2. Run:

```bash
./scripts/build-release.sh 1.0.0
```

The script writes `release-out/Sidelo-Installer-online-1.0.0.apk` and `release-out/mapping-1.0.0.zip`.

Publish those files with GitHub CLI:

```bash
gh release create 1.0.0 \
  release-out/Sidelo-Installer-online-1.0.0.apk \
  release-out/mapping-1.0.0.zip \
  --title "Sidelo Installer 1.0.0"
```

You can also upload the same files from the GitHub Releases page.

## Common Questions

### The Android package installer is not working. Can Sidelo help?

Yes, when the failure is in the installer app itself: it keeps stopping, never shows a confirmation screen, or cannot open the package you selected. Install Sidelo, open the APK or split package with it, and grant **Install unknown apps** if you are not using Shizuku, Root, or Dhizuku. If your ROM allows it, use Shizuku, Root, or Dhizuku to lock Sidelo as the default installer from the Home page status card so later install requests open in Sidelo.

Sidelo cannot make a bad package installable. A parse error, missing certificate, ABI mismatch, or signature conflict still means the APK or split set needs to be replaced or matched to the device. See the [Sidelo website](https://sidelo.tsunstudio.cv/) for fuller troubleshooting.

### I cannot install an APK, or Android says the app was not installed

Open the same file in Sidelo and read the error it reports. Common causes include missing **Install unknown apps** permission, low storage, a missing split APK, an incompatible CPU architecture, or an update signed with a different certificate. Re-download the package from a trusted source if Sidelo reports that the APK is invalid or failed to parse.

If the stock installer is the part that is broken, using Sidelo as the installer is the practical workaround. If the package itself is rejected by Android, Sidelo will show that rejection rather than override it.

### Where should I report bugs or ask questions?

Use [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues) for reproducible bugs and concrete feature requests.

Before opening an issue, please read [CONTRIBUTING.md](../CONTRIBUTING.md) for the required logs and reproduction details.

### I cannot lock Sidelo as the default installer

Some OEM systems strictly control the default package installer. Open the default installer page from the Home page status card and try locking from there. If the ROM still prevents it, use an LSPosed module such as [InxLocker](https://github.com/Chimioo/InxLocker).

### HyperOS says installing system apps requires a valid installer

This is an OEM security restriction. Sidelo can declare installer metadata through profiles, and on HyperOS it uses `com.android.shell` as the default compatibility installer package. Shizuku or Root is required for this workflow; Dhizuku is not enough.

### Notification installation progress is stuck

Some ROMs restrict background services aggressively. Set Sidelo to unrestricted background/battery mode if notification installation stalls. Sidelo cleans up its foreground service shortly after the installation task finishes.

### How do I replace the system package manager?

This is a high-risk advanced workflow. The short version is: use Core Patch to overwrite the APK, flash a matching module, or integrate the matching package into `super` / a ROM build. Before flashing or packaging, verify the package name, mount path, and permissions file for your ROM.

## License

Copyright (C) [iamr0s](https://github.com/iamr0s) and contributors, and Sidelo contributors.

Original copyright notices are retained in the source files.

Sidelo Installer is released under the [GNU General Public License v3](http://www.gnu.org/licenses/gpl-3.0).

If you base your work on Sidelo, you must comply with the open-source license terms of the specific source version you use.

## Acknowledgements

This project uses code from, or is based on the implementation of, the following projects:

- [tiann/KernelSU](https://github.com/tiann/KernelSU)
- [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku)
- [zacharee/InstallWithOptions](https://github.com/zacharee/InstallWithOptions)
- [vvb2060/PackageInstaller](https://github.com/vvb2060/PackageInstaller)
- [compose-miuix-ui/miuix](https://github.com/compose-miuix-ui/miuix)
