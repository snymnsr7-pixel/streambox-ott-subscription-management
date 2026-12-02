#!/usr/bin/env bash
cd "$(dirname "$0")" || exit 1
if [ "$1" = "run" ]; then
  mvn -q compile exec:java -Dexec.mainClass=com.streambox.app.Tester 2>/dev/null \
    || { mkdir -p target/classes && javac -d target/classes $(find src/main -name '*.java') && java -cp target/classes com.streambox.app.Tester; }
else
  mvn test
fi
