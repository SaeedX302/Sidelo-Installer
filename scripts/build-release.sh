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
  python3 - "$key" "$file" <<'PY'
import sys
key, path = sys.argv[1], sys.argv[2]
value = None
present = False
with open(path, encoding="utf-8") as handle:
    logical = ""
    for raw in handle:
        line = raw.rstrip("\n")
        if line.endswith("\\") and not line.endswith("\\\\"):
            logical += line[:-1]
            continue
        logical += line
        stripped = logical.lstrip()
        logical = ""
        if not stripped or stripped[0] in "#!":
            continue
        sep = None
        for index, char in enumerate(stripped):
            if char in "=:":
                sep = index
                break
            if char.isspace():
                sep = index
                break
        if sep is None:
            current_key, current_value = stripped, ""
        else:
            current_key = stripped[:sep].rstrip()
            rest = stripped[sep:].lstrip()
            if rest[:1] in "=:":
                rest = rest[1:].lstrip()
            current_value = rest
        if current_key == key:
            present = True
            value = current_value
print("1" if present else "0")
print("" if value is None else value)
PY
}

apply_property() {
  local key="$1"
  local env_name="$2"
  local parsed present value
  parsed="$(read_property "$key" "$ROOT/keystore.properties")"
  present="$(printf '%s\n' "$parsed" | sed -n '1p')"
  value="$(printf '%s\n' "$parsed" | sed -n '2p')"
  if [[ "$present" == "1" ]]; then
    printf -v "$env_name" '%s' "$value"
  fi
}

if [[ -f "$ROOT/keystore.properties" ]]; then
  apply_property storeFile KEYSTORE_FILE
  apply_property storePassword KEYSTORE_PASSWORD
  apply_property keyAlias KEY_ALIAS
  apply_property keyPassword KEY_PASSWORD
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
