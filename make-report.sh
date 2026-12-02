#!/usr/bin/env bash
cd "$(dirname "$0")" || exit 1
rm -rf report && mkdir -p report/html
javac -d target/classes $(find src/main -name '*.java') 2>/dev/null || { mkdir -p target/classes && javac -d target/classes $(find src/main -name '*.java'); }
javadoc -quiet -d report/html -overview overview.html -sourcepath src/main/java \
  -tag concept:a:"Concept:" -tag contributor:a:"Written by:" -encoding UTF-8 -charset UTF-8 \
  -subpackages com.streambox || exit 1
for c in google-chrome chromium chromium-browser microsoft-edge; do
  if command -v "$c" >/dev/null 2>&1; then
    "$c" --headless --disable-gpu --no-sandbox --print-to-pdf="$PWD/report/Project-Report.pdf" "file://$PWD/report/html/index.html" && break
  fi
done
echo "HTML: report/html/index.html"; echo "PDF : report/Project-Report.pdf"
