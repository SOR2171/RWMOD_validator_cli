#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

if [ $# -eq 0 ] || [ -z "${1:-}" ]; then
    exec "$SCRIPT_DIR/gradlew" -q validate
else
    TARGET="$1"
    if [ "$TARGET" != "/" ]; then
        TARGET="${TARGET%/}"
    fi
    exec "$SCRIPT_DIR/gradlew" -q validate -Pmod="$TARGET"
fi
