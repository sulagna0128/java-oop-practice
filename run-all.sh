#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
mkdir -p out
javac --release 17 -Xlint:all -d out src/*.java
for file in src/*.java; do
    class="$(basename "$file" .java)"
    printf '\n=== %s ===\n' "$class"
    java -cp out "$class"
done
