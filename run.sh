#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
if [ "${1:-}" = "view" ]; then
    echo "Open http://localhost:8000/graph.html (Codespaces: open forwarded port 8000)."
    exec python3 -m http.server 8000 --bind 0.0.0.0 --directory output
fi
if [ -n "${JAVA_HOME:-}" ] && [ -x "$JAVA_HOME/bin/javac" ]; then
    export PATH="$JAVA_HOME/bin:$PATH"
elif [ -x /opt/homebrew/opt/openjdk/bin/javac ] && [ "$(uname -s)" = "Darwin" ]; then
    export PATH="/opt/homebrew/opt/openjdk/bin:$PATH"
fi
mkdir -p out output
javac --release 17 -encoding UTF-8 -d out src/*.java
case "${1:-}" in
    test1) exec java -cp out GraphTests 1 ;;
    test2) exec java -cp out GraphTests 2 ;;
    test3) exec java -cp out GraphTests 3 ;;
    test-all) exec java -cp out GraphTests all ;;
    student-tests) exec java -cp out StudentTests ;;
    build|four|three) exec java -cp out MapDriver "$@" ;;
    *) echo "Use ./run.sh build|four|three maps/practice.map, test1, test2, test3, student-tests, or view." ;;
esac
