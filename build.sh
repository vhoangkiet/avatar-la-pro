#!/bin/bash
# Build dist/Avatar_LAPRO.jar from src/ + hybrid remap of failed-decompile classes.
set -e
cd "$(dirname "$0")"

MICROEMU_JAR=${MICROEMU_JAR:-/home/hoangkiet/microemu/microemulator.jar}
ASM_JAR=$(find "$HOME/.gradle" -name 'asm-9.9.jar' 2>/dev/null | head -1)
ASM_TREE_JAR=$(find "$HOME/.gradle" -name 'asm-tree-9.9.jar' 2>/dev/null | head -1)
[ -n "$ASM_JAR" ] && [ -n "$ASM_TREE_JAR" ] || { echo "asm jars not found under ~/.gradle" >&2; exit 1; }
[ -f "$MICROEMU_JAR" ] || { echo "microemulator.jar not found: $MICROEMU_JAR" >&2; exit 1; }

echo "== compile src =="
rm -rf build/classes build/stage build/tools_classes build/orig_classes
mkdir -p build/classes build/stage build/tools_classes build/orig_classes dist
find src -name '*.java' > build/src_files.txt
javac --release 8 -encoding UTF-8 -Xmaxerrs 5000 -cp "$MICROEMU_JAR" -d build/classes @build/src_files.txt

echo "== prepare orig classes + tools =="
(cd build/orig_classes && jar xf ../../Avatar_LAPRO.jar)
javac -cp "$ASM_JAR:$ASM_TREE_JAR" -d build/tools_classes tools/DumpAll.java tools/RemapSmart.java
java -cp "build/tools_classes:$ASM_JAR" DumpAll build/orig_classes > build/orig_members.txt
java -cp "build/tools_classes:$ASM_JAR" DumpAll build/classes > build/new_members.txt
python3 tools/gen_rename_map.py build/orig_members.txt build/new_members.txt build/rename_map.tsv

echo "== remap failed-decompile classes from orig bytecode =="
for c in vo r e3 s9 lb m9 t8 _p s7 s4; do
  java -cp "build/tools_classes:$ASM_JAR:$ASM_TREE_JAR" RemapSmart build/rename_map.tsv "build/orig_classes/$c.class" "build/classes/avatar/$c.class"
done

echo "== package =="
cp -r build/classes/* build/stage/
cp -r normal build/stage/
cp -r META-INF build/stage/
for f in icon.png hello16.png agent.txt provider.txt DataVQBD vietnamese.cm.dict LICENSE.vietnamese.cm.dict a.clazz captcha.bin; do
  [ -f "$f" ] && cp "$f" build/stage/
done
jar cfm dist/Avatar_LAPRO.jar build/stage/META-INF/MANIFEST.MF -C build/stage .

cat > dist/Avatar_LAPRO.jad <<EOF
MIDlet-Name: Avatar LAPRO
MIDlet-Vendor: TeaMobi
MIDlet-Version: 26.11.8
MIDlet-1: Avatar LAPRO,/icon.png, vn.lapro.GameMidlet
MicroEdition-Configuration: CLDC-1.0
MicroEdition-Profile: MIDP-2.0
MIDlet-Permissions: javax.microedition.io.Connector.socket,javax.microedition.io.Connector.http,javax.microedition.io.Connector.sms,javax.wireless.messaging.sms.send
MIDlet-Jar-URL: file://$PWD/dist/Avatar_LAPRO.jar
MIDlet-Jar-Size: 1200000
EOF
echo "OK dist/Avatar_LAPRO.jar"
echo "Run: java -jar $MICROEMU_JAR dist/Avatar_LAPRO.jar"
