# Sidelo Installer

**Sidelo by TSun Studio**

> Install. Manage. Control.

**Sidelo**, also called **Sidelo Installer**, is an open-source Android package installer for APK, APKS, APKM, and XAPK files. The application id is `io.sidelo.installer`.

If the built-in Android package installer is not working — it keeps stopping, an APK install fails, Android reports that the app was not installed, or a split package such as XAPK, APKM, or APKS will not open — Sidelo can handle those install requests on many devices and show a clearer result. Android still checks the package, so Sidelo cannot repair a corrupted, incompatible, or wrongly signed APK, and it does not bypass Play Protect.

Download Sidelo from [GitHub Releases](https://github.com/Saeed-io/Sidelo-Installer/releases). Setup notes, feature details, and install-failure help are on the [Sidelo website](https://sidelo.tsunstudio.cv/). The full repository guide is in [docs/README.md](docs/README.md).

When Sidelo is installed as a user app without Shizuku, Root, or Dhizuku, Android still requires the **Install unknown apps** permission. Locking Sidelo as the default installer from the Home page needs Shizuku, Root, or Dhizuku. Silent installs and some OEM compatibility paths need a privileged authorizer, unless Sidelo is already running as the system package installer.

Licensed under [GPL-3.0](LICENSE).
