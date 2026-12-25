#!/bin/sh
# Ubuntu packages: aapt apksigner zipalign dalvik-exchange android-sdk-platform-23, plus a JDK.
# Usage: ./build.sh <output-dir> <keystore> (keystore password in KS_PASS)
set -e
cd "$(dirname "$0")"
JAR=/usr/lib/android-sdk/platforms/android-23/android.jar
T=$(mktemp -d)
mkdir -p "$T/gen" "$T/classes"
aapt package -f -m -J "$T/gen" -M AndroidManifest.xml -S res -I $JAR
javac --release 8 -cp $JAR -d "$T/classes" "$T"/gen/au/com/saturnelectrical/screensaver/R.java src/au/com/saturnelectrical/screensaver/*.java
dalvik-exchange --dex --output="$T/classes.dex" "$T/classes"
aapt package -f -M AndroidManifest.xml -S res -I $JAR -F "$T/unaligned.apk"
(cd "$T" && aapt add unaligned.apk classes.dex >/dev/null)
zipalign -f 4 "$T/unaligned.apk" "$T/aligned.apk"
apksigner sign --ks "$2" --ks-pass env:KS_PASS --out "$1/SaturnScreenSaver.apk" "$T/aligned.apk"
rm -rf "$T"
