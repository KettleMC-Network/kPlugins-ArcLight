#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
WRAPPER=""
CANDS=(
  "kLanguage-master(1)/kLanguage-master"
  "kLoader-bukkit-master(1)/kLoader-bukkit-master"
  "kChat-master/kChat-master"
  "kEssentials-master(7)/kEssentials-master"
  "."
)
for d in "${CANDS[@]}"; do
  if [[ -x "$ROOT/$d/gradlew" ]]; then WRAPPER="$ROOT/$d/gradlew"; break; fi
done
if [[ -z "$WRAPPER" ]]; then
  echo "[build-all] No Gradle wrapper found. Install Gradle and run: gradle assembleAll"
  exit 1
fi
"$WRAPPER" -p "$ROOT" assembleAll "$@"
