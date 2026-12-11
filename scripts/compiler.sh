#!/usr/bin/env bash
set -euo pipefail
cd -- "$(dirname -- "$0")/.."
shopt -s nullglob
sources=(src/*.java)
if (( ${#sources[@]} == 0 )); then
    echo "Le dossier src est vide. Crée ton premier fichier Aeroport.java dans VS Code."
    exit 0
fi
mkdir -p bin
/usr/lib/jvm/java-21-openjdk/bin/javac --release 21 -encoding UTF-8 --module-path lib --add-modules javafx.controls -cp 'lib/*' -d bin "${sources[@]}"
printf 'Compilation réussie.\n'
