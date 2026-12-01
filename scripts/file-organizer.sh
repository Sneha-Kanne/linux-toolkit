#!/bin/bash
set -euo pipefail

DIR="${1:-$HOME/day2/organizer}"
mkdir -p "$DIR"

for file in "$DIR"/*; do
    [ -f "$file" ] || continue
    ext="${file##*.}"
    [ "$ext" = "$file" ] && ext="others"
    mkdir -p "$DIR/$ext"
    mv "$file" "$DIR/$ext/"
done

echo "Files organized successfully!"
