#!/usr/bin/env bash
set -euo pipefail

JACOCO_XML="${1:-build/reports/jacoco/test/jacocoTestReport.xml}"
THRESH="${2:-0.70}"

# This will:
# 1. Select all @name attributes of <class> elements whose line-rate < THRESH
# 2. Print them like: name="com/foo/Bar.class" name="com/foo/Baz.class"
# 3. Use sed to extract the value and put each on a new line
# 4. Convert slashes to dots and strip ".class"
xmllint --xpath \
  "//package/class[@name and number(@line-rate) < ${THRESH}]/@name" \
  "$JACOCO_XML" 2>/dev/null \
  | sed -E 's/name="([^"]*)"/\1\n/g' \
  | sed 's|/|.|g; s/\.class$//' \
  | sed '/^\s*$/d' \
  | sort -u