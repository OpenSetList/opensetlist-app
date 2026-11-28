#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")/.."

export GOLDIE_CONFIG="$PWD/goldie/goldie.config.ts"
GOLDIE="${GOLDIE:-/tmp/opencode/goldie-branch}"
DEVICE="${GOLDIE_EXPORT_DEVICE:-android-tablet-11}"
LOCALE="${GOLDIE_EXPORT_LOCALE:-pt-BR}"

bun "$GOLDIE/src/cli.ts" frame --device "$DEVICE" --locale "$LOCALE"
bun "$GOLDIE/src/cli.ts" preview --device "$DEVICE" --locale "$LOCALE"
bun "$GOLDIE/src/cli.ts" manifest
bun "$GOLDIE/src/cli.ts" verify --device "$DEVICE" --locale "$LOCALE"
