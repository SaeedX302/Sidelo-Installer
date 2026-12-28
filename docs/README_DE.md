# Sidelo Installer

**Sidelo by TSun Studio** · Install. Manage. Control.

[English](README.md) | [简体中文](README_CN.md) | [Español](README_ES.md) | [日本語](README_JA.md) | **Deutsch**

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![Latest Release](https://img.shields.io/github/v/release/Saeed-io/Sidelo-Installer?label=Stable)](https://github.com/Saeed-io/Sidelo-Installer/releases/latest)
[![Prerelease](https://img.shields.io/github/v/release/Saeed-io/Sidelo-Installer?include_prereleases&label=Beta)](https://github.com/Saeed-io/Sidelo-Installer/releases)
[![Issues](https://img.shields.io/badge/GitHub-Issues-blue)](https://github.com/Saeed-io/Sidelo-Installer/issues)

> Ein moderner und funktionaler Android-App-Installer. (Manche Vögel sind nicht dafür gemacht, eingesperrt zu werden, ihre Federn sind einfach zu hell.)

Du suchst nach einem besseren App-Installer? Probiere **Sidelo**.

**Sidelo**, auch **Sidelo Installer** genannt, ist ein moderner Android-Paketinstaller für APK-, APKS-, APKM- und XAPK-Dateien. Die Anwendungs-ID ist `io.sidelo.installer`.

Er soll eingeschränkte Stock- oder OEM-Installer durch eine klarere Oberfläche, breitere Paketunterstützung, konfigurierbare Installationsprofile und privilegierte Workflows über Shizuku, Root, Dhizuku oder den Systeminstaller-Modus ersetzen.

## Wenn der Android-Paketinstaller nicht funktioniert

Wenn der Stock- oder OEM-Paketinstaller immer wieder stoppt, eine APK sich nicht installieren lässt oder Android meldet, dass die App nicht installiert wurde, kann Sidelo Installer die Installation als eigener Paketinstaller übernehmen. Öffne die APK, APKS, APKM, XAPK oder ZIP in Sidelo, oder lege Sidelo als Standardinstaller fest, wenn die ROM das zulässt.

Sidelo ist in diesen Fällen nützlich:

- Der eingebaute Installer stürzt ab, stoppt oder öffnet den Installationsbildschirm nicht.
- Du brauchst einen APK-Installer für Android, der Split-Pakete (APKS, APKM, XAPK) oder APKs in einer ZIP-Datei ohne vorheriges Entpacken öffnen kann.
- Du möchtest bei einem Installationsfehler eine klarere Meldung sehen, etwa bei einem Parse-Fehler, fehlendem Split, ABI-Konflikt oder Signaturkonflikt.

Sidelo repariert die System-App Package Installer nicht. Android lehnt weiterhin Pakete ab, die beschädigt, unvollständig, mit dem Gerät inkompatibel oder anders signiert sind als ein bereits installiertes Update. Play Protect und OEM-Installationsprüfungen können eine Installation weiterhin blockieren. Stille Installation und einige OEM-Kompatibilitätspfade erfordern Shizuku, Root oder Dhizuku, außer Sidelo läuft bereits als System-Paketinstaller. Das Festlegen von Sidelo als Standardinstaller über die Startseite erfordert Shizuku, Root oder Dhizuku.

Wenn Sidelo als normale Benutzer-App ohne privilegierten Autorisierer installiert ist, erteile vor der Installation die Berechtigung **Unbekannte Apps installieren**. Diese Abfrage entfällt, wenn Sidelo bereits als System-Paketinstaller läuft. Einrichtung und ausführlichere Fehlerhilfe stehen auf der [Sidelo-Website](https://sidelo.tsunstudio.cv/).

## Dokumentation

Das vollständige Benutzerhandbuch, Installationsanweisungen, erweiterte Optionen, Hinweise zur Systemintegration und die FAQ stehen auf der [Dokumentationswebsite](https://sidelo.tsunstudio.cv/). Die Anleitung im Repository steht in [README_DE.md](README_DE.md).

## Hauptfunktionen

- **Paketformate:** APK, APKS, APKM, XAPK, APKs in ZIP-Archiven und Batch-Installation von APKs.
- **Installationsabläufe:** Dialoginstallation, Hintergrundinstallation per Benachrichtigung, automatische Installation, stille Installation bei ausreichenden Rechten und Android-16+-Live-Activity-Fortschritt auf unterstützten Systemen.
- **Autorisierungsarten:**
  - **Root:** kann alle privilegierten Operationen ausführen, kann aber wegen des kalten Starts von `app_process` langsamer sein.
  - **Shizuku:** erhält je nach Aktivierungsart shell- oder rootähnliche Rechte und reagiert meist schneller als direkter Root-Zugriff.
  - **Dhizuku:** kann DevicePolicyManager-basierte Operationen wie das Fixieren des Standardinstallers und App-Installationen ausführen, ist aber bei anderen privilegierten Aufgaben eingeschränkt.
  - **None:** ist vollständig durch das System begrenzt, kann aber lautlos installieren, wenn Sidelo als Systeminstaller läuft.
- **Profile:** legen fest, wie Installations- und Deinstallationsanfragen verarbeitet werden, einschließlich Installationsmodus, Autorisierer-Override, Installer-/Requester-Metadaten, Zielbenutzer, DexOpt, automatischem Löschen, Split-Auswahl, Sperrlisten und Signaturrichtlinien.
- **Systemintegration:** Sidelo kann über die Statuskarte auf der Startseite als Standardinstaller fixiert, mit LSPosed-Modulen wie [InxLocker](https://github.com/Chimioo/InxLocker) verwendet oder von fortgeschrittenen Nutzern als Ersatz für den Systeminstaller installiert werden.
- **Moderne Oberfläche:** Material 3 Expressive und Miuix, Dunkelmodus, dynamische Farben, erweiterte Paletten, System-Icon-Packs, farbige Dialoge, Standardbenachrichtigungen, Live Activity und Xiaomi-HyperOS-ähnliche Island-Benachrichtigungen auf unterstützten Xiaomi-Geräten.
- **Sicherheitskontrollen:** Sperrlisten nach Paketname und SharedUID, Richtlinien für Signaturabweichungen und unbekannte Signaturen, Berechtigungsvorschau, Installationsflags und einmalige intelligente Vorschläge für ausgewählte Blockierungen.

## Unterstützte Android-Versionen

- **Vollständige Unterstützung:** Android SDK 34 - 37.0
- **Eingeschränkte Unterstützung:** Android SDK 26 - 33

Eingeschränkte Unterstützung bedeutet, dass Sidelo funktionieren kann, einige Funktionen jedoch wegen Android-Framework-, OEM- oder Autorisierer-Einschränkungen fehlen oder anders arbeiten können.

## Downloads

- **Stabile Versionen:** https://github.com/Saeed-io/Sidelo-Installer/releases/latest
- **Preview-Builds:** https://github.com/Saeed-io/Sidelo-Installer/releases
- **CI-Builds:** https://github.com/Saeed-io/Sidelo-Installer/actions/workflows/auto-preview-dev.yml
- **GitHub Issues:** https://github.com/Saeed-io/Sidelo-Installer/issues

Wenn du Fehler meldest, reproduziere sie bitte nach Möglichkeit mit dem neuesten Preview- oder CI-Build, da Probleme aus Stable möglicherweise bereits behoben wurden.

Sidelo wird jetzt als eine einzige APK veröffentlicht. Der Netzwerkzugriff wird über eine Einstellung in der App gesteuert. Der Dateiname der Veröffentlichung enthält nur zur Kompatibilität mit älteren In-App-Update-Clients weiterhin `online`; er kennzeichnet keine separate Build-Variante mehr.

## Build

Sidelo ist ein Android-Gradle-Projekt.

### Voraussetzungen

- **JDK 25** mit korrekt gesetztem `JAVA_HOME`.
- Android SDK / Android Studio mit den benötigten Plattformen und Build-Tools.
- GitHub-Packages-Zugangsdaten für die Snapshot-Abhängigkeit `miuix`.

### GitHub-Packages-Authentifizierung

GitHub Packages erfordert auch für öffentliche Pakete eine Authentifizierung. Füge deinen GitHub-Benutzernamen und ein klassisches personal access token mit dem Scope `read:packages` in deine globale Gradle-Properties-Datei ein:

- Linux / macOS: `~/.gradle/gradle.properties`
- Windows: `%USERPROFILE%\.gradle\gradle.properties`

```properties
gpr.user=YOUR_GITHUB_USERNAME
gpr.key=YOUR_PERSONAL_ACCESS_TOKEN
```

Committe diese Zugangsdaten nicht in dieses Repository.

### Build-Befehle

Lokaler Debug-Build:

```bash
./gradlew assembleUnstableDebug
```

PR-Testbuild mit separater App-ID:

```bash
./gradlew assemblePreviewDebug -PAPP_ID="io.sidelo.installer.test"
```

## Häufige Fragen

### Der Android-Paketinstaller funktioniert nicht. Kann Sidelo helfen?

Ja, wenn der Fehler in der Installer-App selbst liegt: sie stoppt immer wieder, zeigt keinen Bestätigungsbildschirm oder kann das gewählte Paket nicht öffnen. Installiere Sidelo, öffne die APK oder das Split-Paket damit und erteile **Unbekannte Apps installieren**, wenn du Shizuku, Root oder Dhizuku nicht verwendest. Wenn die ROM es zulässt, lege Sidelo mit Shizuku, Root oder Dhizuku über die Statuskarte auf der Startseite als Standardinstaller fest.

Sidelo kann ein fehlerhaftes Paket nicht installierbar machen. Ein Parse-Fehler, ein fehlendes Zertifikat, ein ABI-Konflikt oder ein Signaturkonflikt bedeutet weiterhin, dass die APK oder das Split-Set ersetzt oder zum Gerät passen muss. Ausführlichere Hilfe steht auf der [Sidelo-Website](https://sidelo.tsunstudio.cv/).

### Ich kann keine APK installieren, oder Android sagt, die App wurde nicht installiert

Öffne dieselbe Datei in Sidelo und lies die angezeigte Fehlermeldung. Häufige Ursachen sind eine fehlende Berechtigung **Unbekannte Apps installieren**, wenig Speicher, ein fehlendes Split-APK, eine inkompatible CPU-Architektur oder ein Update mit anderem Zertifikat. Lade das Paket von einer vertrauenswürdigen Quelle erneut herunter, wenn Sidelo meldet, dass die APK ungültig ist oder nicht geparst werden konnte.

Wenn der Stock-Installer selbst defekt ist, ist Sidelo der praktische Ersatz. Wenn Android das Paket selbst ablehnt, zeigt Sidelo diese Ablehnung an und umgeht sie nicht.

### Wo melde ich Fehler oder stelle Fragen?

Nutze [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues) für reproduzierbare Bugs und konkrete Feature Requests. Gute Vorschläge sind ebenfalls willkommen. Nutze [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues) für allgemeine Fragen und Kompatibilitätsdiskussionen.

Lies vor dem Öffnen eines Issues [CONTRIBUTING.md](../CONTRIBUTING.md), um die erforderlichen Logs und Reproduktionsdetails bereitzustellen.

### Sidelo lässt sich nicht als Standardinstaller fixieren

Einige OEM-Systeme kontrollieren den Standard-Paketinstaller sehr streng. Öffne die Seite des Standardinstallers über die Statuskarte auf der Startseite und versuche es dort. Wenn die ROM es weiterhin verhindert, nutze ein LSPosed-Modul wie [InxLocker](https://github.com/Chimioo/InxLocker).

### HyperOS meldet, dass System-App-Installationen einen gültigen Installer benötigen

Das ist eine OEM-Sicherheitsbeschränkung. Sidelo kann Installer-Metadaten über Profile deklarieren und verwendet unter HyperOS `com.android.shell` als Standard-Kompatibilitätsinstallerpaket. Dieser Workflow erfordert Shizuku oder Root; Dhizuku reicht nicht aus.

### Der Fortschritt der Benachrichtigungsinstallation bleibt hängen

Einige ROMs beschränken Hintergrunddienste sehr aggressiv. Setze Sidelo auf uneingeschränkte Hintergrund-/Akkunutzung, wenn die Benachrichtigungsinstallation hängen bleibt. Sidelo räumt seinen Vordergrunddienst kurz nach Abschluss der Installation auf.

### Wie ersetze ich den Systeminstaller?

Das ist ein risikoreicher Workflow für fortgeschrittene Nutzer. Kurz gesagt: Verwende Core Patch, um das APK zu überschreiben, flashe ein passendes Modul oder integriere das passende Paket in `super` / einen ROM-Build. Prüfe vor dem Flashen oder Packen Paketnamen, Mount-Pfad und Berechtigungsdatei deiner ROM.

Siehe die Anleitung zur Systemintegration: https://sidelo.tsunstudio.cv/ oder [README_DE.md](README_DE.md) in diesem Repository.

## Lokalisierung

Melde fehlende oder unpassende Übersetzungen über [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues).

## Lizenz

Copyright (C) [iamr0s](https://github.com/iamr0s) and contributors

Ursprüngliche Copyright-Hinweise bleiben in den Quelldateien erhalten.

Sidelo wird unter der [GNU General Public License v3](http://www.gnu.org/licenses/gpl-3.0) veröffentlicht.

Wenn du deine Arbeit auf Sidelo stützt, musst du die Open-Source-Lizenzbedingungen der konkret verwendeten Quellversion einhalten.

## Danksagungen

Dieses Projekt verwendet Code aus folgenden Projekten oder basiert auf deren Implementierung:

- [tiann/KernelSU](https://github.com/tiann/KernelSU)
- [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku)
- [zacharee/InstallWithOptions](https://github.com/zacharee/InstallWithOptions)
- [vvb2060/PackageInstaller](https://github.com/vvb2060/PackageInstaller)
- [compose-miuix-ui/miuix](https://github.com/compose-miuix-ui/miuix)
