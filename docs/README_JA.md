# Sidelo Installer

**Sidelo by TSun Studio** · Install. Manage. Control.

[English](README.md) | [简体中文](README_CN.md) | [Español](README_ES.md) | **日本語** | [Deutsch](README_DE.md)

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![安定版](https://img.shields.io/github/v/release/Saeed-io/Sidelo-Installer?label=安定版)](https://github.com/Saeed-io/Sidelo-Installer/releases/latest)
[![ベータ版](https://img.shields.io/github/v/release/Saeed-io/Sidelo-Installer?include_prereleases&label=ベータ版)](https://github.com/Saeed-io/Sidelo-Installer/releases)
[![Issues](https://img.shields.io/badge/GitHub-Issues-blue)](https://github.com/Saeed-io/Sidelo-Installer/issues)

> モダンで機能的な Android アプリインストーラー。（鳥の中には、檻に入れるべきではないものもいます。その羽はあまりにも鮮やかだからです。）

より良いアプリインストーラーを探していますか？ **Sidelo** を試してみてください。

**Sidelo**（**Sidelo Installer** とも呼ばれます）は、APK、APKS、APKM、XAPK に対応したモダンな Android パッケージインストーラーです。アプリケーション ID は `io.sidelo.installer` です。

制限の多い標準または OEM インストーラーを置き換え、より分かりやすい UI、幅広いパッケージ形式、設定可能なインストールプロファイル、Shizuku / Root / Dhizuku / システムインストーラーモードによる特権ワークフローを提供します。

## Android のパッケージインストーラーが動作しない場合

標準または OEM のパッケージインストーラーが繰り返し停止する、APK をインストールできない、またはアプリがインストールされなかったと表示される場合、Sidelo Installer を別のパッケージインストーラーとして使えます。Sidelo で APK、APKS、APKM、XAPK、ZIP を開くか、ROM が許可する場合は Sidelo をデフォルトインストーラーに設定してください。

Sidelo が役立つのは次のような場合です。

- 内蔵インストーラーがクラッシュする、停止する、またはインストール画面が開かない。
- 分割パッケージ（APKS、APKM、XAPK）や ZIP 内の APK を、先に展開せずに開ける Android 向け APK インストーラーが必要。
- 解析エラー、分割 APK の不足、ABI 不一致、署名の不一致など、失敗理由をより明確に知りたい。

Sidelo はシステムの Package Installer アプリを修復しません。破損、不完全、端末非対応、またはインストール済みアプリと署名が異なるパッケージは、引き続き Android に拒否されます。Play Protect や OEM のインストール検査も、インストールを止めることがあります。サイレントインストールと一部の OEM 互換処理には Shizuku、Root、または Dhizuku が必要です。ただし、Sidelo がすでにシステムパッケージインストーラーとして動作している場合は除きます。ホーム画面から Sidelo をデフォルトインストーラーとして固定するには、Shizuku、Root、または Dhizuku が必要です。

Sidelo を通常のユーザーアプリとしてインストールし、特権の認可方式を使わない場合は、インストール前に **不明なアプリのインストール** 権限を付与してください。Sidelo がすでにシステムパッケージインストーラーとして動作している場合、この許可は求められません。セットアップ手順と詳しいトラブルシューティングは [Sidelo のサイト](https://sidelo.tsunstudio.cv/) を参照してください。

## ドキュメント

完全なユーザーガイド、インストール手順、高度なオプション、システム統合の注意事項、FAQ は [ドキュメントサイト](https://sidelo.tsunstudio.cv/) にあります。リポジトリ内の説明は [README_JA.md](README_JA.md) にあります。

## 主な機能

- **パッケージ形式:** APK、APKS、APKM、XAPK、ZIP 内 APK、一括 APK インストール。
- **インストール方式:** ダイアログ、バックグラウンド通知、自動インストール、権限がある場合のサイレントインストール、対応システムでの Android 16+ Live Activity 進捗表示。
- **認可方式:**
  - **Root:** すべての特権操作を実行できますが、`app_process` のコールドスタートにより遅くなる場合があります。
  - **Shizuku:** 起動方式に応じて shell または root 相当の権限を取得し、通常は直接 Root より高速です。
  - **Dhizuku:** DevicePolicyManager ベースの操作、たとえばデフォルトインストーラーの固定やアプリのインストールを実行できますが、その他の特権操作には制限があります。
  - **None:** 完全にシステムの制限を受けますが、Sidelo がシステムインストーラーとして動作している場合はサイレントインストールできます。
- **プロファイル:** インストール/アンインストール要求の処理方法を定義します。インストールモード、認可方式の上書き、インストーラー/要求元メタデータ、対象ユーザー、DexOpt、自動削除、split 選択、ブラックリスト、署名ポリシーを含みます。
- **システム統合:** ホーム画面のステータスカードからデフォルトインストーラーとして固定でき、[InxLocker](https://github.com/Chimioo/InxLocker) などの LSPosed モジュールと併用できます。上級者はシステムインストーラーの置き換えとしても導入できます。
- **モダン UI:** Material 3 Expressive と Miuix、ダークモード、動的カラー、高度なパレット、システムアイコンパック、カラフルなダイアログ、標準通知、Live Activity、対応 Xiaomi デバイスでの Xiaomi HyperOS 風アイランド通知。
- **安全制御:** パッケージ名/SharedUID ブラックリスト、署名不一致/不明署名ポリシー、権限プレビュー、インストールフラグ、一部のブロックに対する一回限りのスマート提案。

## 対応 Android バージョン

- **完全サポート:** Android SDK 34 - 37.0
- **限定サポート:** Android SDK 26 - 33

限定サポートでは Sidelo が動作する可能性はありますが、Android フレームワーク、OEM、認可方式の制限により一部機能が使えない、または異なる挙動になる場合があります。

## ダウンロード

- **安定版:** https://github.com/Saeed-io/Sidelo-Installer/releases/latest
- **Preview ビルド:** https://github.com/Saeed-io/Sidelo-Installer/releases
- **CI ビルド:** https://github.com/Saeed-io/Sidelo-Installer/actions/workflows/auto-preview-dev.yml
- **GitHub Issues:** https://github.com/Saeed-io/Sidelo-Installer/issues

不具合を報告する場合は、Stable では既に修正済みの可能性があるため、可能な限り最新の Preview または CI ビルドで再現してください。

Sidelo は現在、単一の APK として公開されています。ネットワークアクセスはアプリ内設定で制御されます。公開ファイル名の `online` は古いアプリ内更新クライアントとの互換性のためだけに残されており、独立したビルドバリアントを示すものではありません。

## ビルド

Sidelo は Android Gradle プロジェクトです。

### 前提条件

- **JDK 25** と正しく設定された `JAVA_HOME`。
- 必要な platform と build tools を含む Android SDK / Android Studio。
- snapshot `miuix` 依存関係用の GitHub Packages 認証情報。

### GitHub Packages 認証

GitHub Packages は公開パッケージでも認証が必要です。`read:packages` scope を持つ classic personal access token と GitHub ユーザー名をグローバル Gradle properties に追加してください:

- Linux / macOS: `~/.gradle/gradle.properties`
- Windows: `%USERPROFILE%\.gradle\gradle.properties`

```properties
gpr.user=YOUR_GITHUB_USERNAME
gpr.key=YOUR_PERSONAL_ACCESS_TOKEN
```

これらの認証情報をこのリポジトリにコミットしないでください。

### ビルドコマンド

ローカル debug ビルド:

```bash
./gradlew assembleUnstableDebug
```

別のアプリ ID を使う PR 向けテストビルド:

```bash
./gradlew assemblePreviewDebug -PAPP_ID="io.sidelo.installer.test"
```

## よくある質問

### Android のパッケージインストーラーが動作しません。Sidelo は役立ちますか？

インストーラーアプリ自体に問題がある場合は役立ちます。繰り返し停止する、確認画面が出ない、選んだパッケージを開けない、といったケースです。Sidelo をインストールし、APK または分割パッケージを Sidelo で開いてください。Shizuku、Root、Dhizuku を使わない場合は **不明なアプリのインストール** を許可します。ROM が許可する場合は、Shizuku、Root、または Dhizuku を使ってホーム画面のステータスカードから Sidelo をデフォルトインストーラーとして固定できます。

Sidelo は不良パッケージをインストール可能にはできません。解析エラー、証明書の欠落、ABI 不一致、署名の不一致は、APK や分割セットを差し替えるか、端末に合うものを使う必要があることを意味します。詳しい対処は [Sidelo のサイト](https://sidelo.tsunstudio.cv/) を参照してください。

### APK をインストールできない、またはアプリがインストールされなかったと表示される

同じファイルを Sidelo で開き、表示されたエラーを確認してください。よくある原因は、**不明なアプリのインストール** 権限がない、空き容量不足、分割 APK の不足、CPU アーキテクチャの非対応、別の証明書で署名された更新です。Sidelo が APK が無効、または解析に失敗したと表示した場合は、信頼できる入手元から再ダウンロードしてください。

標準インストーラー自体が壊れている場合は、Sidelo をインストーラーとして使うのが現実的な回避策です。Android がパッケージ自体を拒否している場合、Sidelo はその拒否を表示し、回避はしません。

### 不具合報告や質問はどこで行えばよいですか？

再現可能な不具合や具体的な feature request は [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues) に投稿してください。良い提案も歓迎します。一般的な質問や互換性に関する相談は [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues) を利用してください。

Issue を作成する前に、必要なログと再現情報について [CONTRIBUTING.md](../CONTRIBUTING.md) を読んでください。

### Sidelo をデフォルトインストーラーとして固定できない

一部の OEM システムはデフォルトインストーラーを厳しく制御します。ホーム画面のステータスカードからデフォルトインストーラーページを開き、そこで固定を試してください。ROM がまだ阻止する場合は、[InxLocker](https://github.com/Chimioo/InxLocker) などの LSPosed モジュールを使用してください。

### HyperOS でシステムアプリのインストールに有効なインストーラーが必要と表示される

これは OEM のセキュリティ制限です。Sidelo はプロファイルを通じてインストーラーメタデータを宣言でき、HyperOS では互換用のデフォルトインストーラーパッケージとして `com.android.shell` を使用します。このワークフローには Shizuku または Root が必要で、Dhizuku では不十分です。

### 通知インストールの進捗が止まる

一部の ROM はバックグラウンドサービスを厳しく制限します。通知インストールが止まる場合は、Sidelo のバックグラウンド/バッテリー制限を解除してください。Sidelo はインストール完了後すぐにフォアグラウンドサービスを整理します。

### システムインストーラーを置き換えるには？

これは高リスクな上級者向けワークフローです。概要としては、Core Patch で APK を上書きする、対応モジュールをフラッシュする、または該当パッケージを `super` / ROM ビルドに組み込みます。フラッシュや組み込みの前に、ROM のパッケージ名、マウントパス、権限ファイルを確認してください。

詳細はシステム統合ガイドを参照してください: https://sidelo.tsunstudio.cv/ 。リポジトリ内の説明は [README_JA.md](README_JA.md) にあります。

## ローカライズ

不足している翻訳や不適切な訳は [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues) で報告してください。

## ライセンス

Copyright (C) [iamr0s](https://github.com/iamr0s) and contributors

元の著作権表示はソースファイルに保持されています。

Sidelo は [GNU General Public License v3](http://www.gnu.org/licenses/gpl-3.0) の下で公開されています。

Sidelo を基に作業する場合、使用する特定のソースバージョンのオープンソースライセンス条件に従う必要があります。

## 謝辞

このプロジェクトは、以下のプロジェクトのコードを使用、または実装を参考にしています:

- [tiann/KernelSU](https://github.com/tiann/KernelSU)
- [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku)
- [zacharee/InstallWithOptions](https://github.com/zacharee/InstallWithOptions)
- [vvb2060/PackageInstaller](https://github.com/vvb2060/PackageInstaller)
- [compose-miuix-ui/miuix](https://github.com/compose-miuix-ui/miuix)
