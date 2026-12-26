#!/usr/bin/env bash
# Build a signed Sidelo StableRelease APK without GitHub Actions.
#
# Usage:
#   ./scripts/build-release.sh <version>
#
# Signing material is read from keystore.properties at the repository root:
#   storeFile=...
#   storePassword=...
#   keyAlias=...
#   keyPassword=...
# or from KEYSTORE_FILE, KEYSTORE_PASSWORD, KEY_ALIAS, and KEY_PASSWORD.
#
# Outputs:
#   release-out/Sidelo-Installer-online-<version>.apk
#   release-out/mapping-<version>.zip
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT"

VERSION="${1:-}"
if [[ -z "$VERSION" ]]; then
  echo "Usage: $0 <version>" >&2
  echo "Example: $0 1.0.0" >&2
  exit 1
fi

read_property() {
  local key="$1"
  local file="$2"
  sed -n "s/^[[:space:]]*${key}[[:space:]]*[=:][[:space:]]*//p" "$file" | tr -d '\r' | head -n 1
}

if [[ -f "$ROOT/keystore.properties" ]]; then
  storeFile="$(read_property storeFile "$ROOT/keystore.properties")"
  storePassword="$(read_property storePassword "$ROOT/keystore.properties")"
  keyAlias="$(read_property keyAlias "$ROOT/keystore.properties")"
  keyPassword="$(read_property keyPassword "$ROOT/keystore.properties")"
  KEYSTORE_FILE="${storeFile:-${KEYSTORE_FILE:-}}"
  KEYSTORE_PASSWORD="${storePassword:-${KEYSTORE_PASSWORD:-}}"
  KEY_ALIAS="${keyAlias:-${KEY_ALIAS:-}}"
  KEY_PASSWORD="${keyPassword:-${KEY_PASSWORD:-}}"
fi
export KEYSTORE_FILE KEYSTORE_PASSWORD KEY_ALIAS KEY_PASSWORD

if [[ -z "${KEYSTORE_FILE:-}" || -z "${KEYSTORE_PASSWORD:-}" || -z "${KEY_ALIAS:-}" || -z "${KEY_PASSWORD:-}" ]]; then
  echo "Missing signing material. Provide keystore.properties or KEYSTORE_FILE, KEYSTORE_PASSWORD, KEY_ALIAS, and KEY_PASSWORD." >&2
  exit 1
fi

if [[ ! -f "$KEYSTORE_FILE" && ! -f "$ROOT/$KEYSTORE_FILE" ]]; then
  echo "Keystore file not found: $KEYSTORE_FILE" >&2
  exit 1
fi

echo "Building StableRelease $VERSION"
./gradlew assembleStableRelease -PVERSION_NAME="$VERSION"

APK_DIR="$(find app/build/outputs/apk -type d | grep -iE '/stable/release$' | head -n 1 || true)"
if [[ -z "$APK_DIR" ]]; then
  echo "Stable APK output directory not found" >&2
  find app/build/outputs/apk -type d || true
  exit 1
fi

ORIGINAL_APK="$(find "$APK_DIR" -maxdepth 1 -type f -name '*.apk' | head -n 1 || true)"
if [[ -z "$ORIGINAL_APK" ]]; then
  echo "Stable APK not found in $APK_DIR" >&2
  exit 1
fi

MAPPING_DIR="app/build/outputs/mapping/StableRelease"
if [[ ! -f "$MAPPING_DIR/mapping.txt" ]]; then
  echo "R8 mapping.txt not found in $MAPPING_DIR" >&2
  exit 1
fi

OUT_DIR="$ROOT/release-out"
mkdir -p "$OUT_DIR"
APK_OUT="$OUT_DIR/Sidelo-Installer-online-${VERSION}.apk"
MAPPING_TXT="$OUT_DIR/mapping-${VERSION}.txt"
MAPPING_ZIP="$OUT_DIR/mapping-${VERSION}.zip"

cp "$ORIGINAL_APK" "$APK_OUT"
cp "$MAPPING_DIR/mapping.txt" "$MAPPING_TXT"
rm -f "$MAPPING_ZIP"
(
  cd "$OUT_DIR"
  zip -q -9 "mapping-${VERSION}.zip" "mapping-${VERSION}.txt"
)
rm -f "$MAPPING_TXT"

echo "Wrote $APK_OUT"
echo "Wrote $MAPPING_ZIP"
echo
echo "Publish a GitHub Release without GitHub Actions:"
echo "  gh release create \"$VERSION\" \"$APK_OUT\" \"$MAPPING_ZIP\" --title \"Sidelo Installer $VERSION\""
echo "Or upload those two files from the GitHub Releases page."
