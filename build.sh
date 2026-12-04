#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")" && pwd)"
SDK="${ANDROID_SDK_ROOT:-${ANDROID_HOME:-}}"
if [[ -z "$SDK" || ! -d "$SDK" ]]; then
  echo "ERROR: define ANDROID_SDK_ROOT o ANDROID_HOME apuntando al Android SDK."
  exit 1
fi
PLATFORM="$(find "$SDK/platforms" -maxdepth 2 -name android.jar -print 2>/dev/null | sort -V | tail -n 1)"
BT_DIR="$(find "$SDK/build-tools" -mindepth 1 -maxdepth 1 -type d -print 2>/dev/null | sort -V | tail -n 1)"
if [[ -z "$PLATFORM" || -z "$BT_DIR" ]]; then
  echo "ERROR: faltan Android SDK Platforms o Build Tools."
  exit 1
fi
AAPT2="$BT_DIR/aapt2"
D8="$BT_DIR/d8"
ZIPALIGN="$BT_DIR/zipalign"
APKSIGNER="$BT_DIR/apksigner"
for tool in "$AAPT2" "$D8" "$ZIPALIGN" "$APKSIGNER"; do
  if [[ ! -x "$tool" ]]; then
    echo "ERROR: no encuentro la herramienta ejecutable: $tool"
    exit 1
  fi
done
OUT="$ROOT/build"
CLASSES="$OUT/classes"
DEX="$OUT/dex"
mkdir -p "$CLASSES" "$DEX"
echo "[1/5] Empaquetando el manifest..."
"$AAPT2" link --manifest "$ROOT/app/src/main/AndroidManifest.xml" \
  -I "$PLATFORM" --min-sdk-version 24 --target-sdk-version 28 \
  --version-code 1 --version-name 0.1.0 -o "$OUT/resources.apk"
echo "[2/5] Compilando Java..."
javac -source 8 -target 8 -bootclasspath "$PLATFORM" -d "$CLASSES" \
  "$ROOT/app/src/main/java/com/lpp/vernasta/MainActivity.java"
echo "[3/5] Convirtiendo bytecode a DEX..."
"$D8" --lib "$PLATFORM" --min-api 24 --output "$DEX" "$CLASSES"
echo "[4/5] Armando APK..."
cp "$OUT/resources.apk" "$OUT/unsigned.apk"
(cd "$DEX" && zip -q -u "$OUT/unsigned.apk" classes.dex)
echo "[5/5] Alineando y firmando APK..."
"$ZIPALIGN" -f 4 "$OUT/unsigned.apk" "$OUT/aligned.apk"
KEYSTORE="$OUT/debug.keystore"
if [[ ! -f "$KEYSTORE" ]]; then
  keytool -genkeypair -v -keystore "$KEYSTORE" -storepass android \
    -alias androiddebugkey -keypass android -keyalg RSA -keysize 2048 \
    -validity 10000 -dname "CN=Vernasta Debug,O=LPP,C=MX"
fi
"$APKSIGNER" sign --ks "$KEYSTORE" --ks-key-alias androiddebugkey \
  --ks-pass pass:android --key-pass pass:android \
  --out "$OUT/Vernasta-debug.apk" "$OUT/aligned.apk"
echo "APK lista: $OUT/Vernasta-debug.apk"
