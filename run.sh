#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
case "${1:-}" in
    view)
        if [ ! -f output/graph.html ]; then
            echo "No graph is available. Complete MapDriver.build, then run ./run.sh build maps/practice.txt." >&2
            exit 1
        fi
        echo "Open http://localhost:8000/graph.html (Codespaces: open forwarded port 8000)."
        exec python3 -m http.server 8000 --bind 0.0.0.0 --directory output
        ;;
    build|test1) ;;
    *) echo "Use ./run.sh build maps/practice.txt, ./run.sh test1, or ./run.sh view." >&2; exit 1 ;;
esac
mkdir -p out output
# Remove the earlier display before compilation, so a failed attempt cannot leave a stale graph.
rm -f output/graph.html
if [ -n "${JAVA_HOME:-}" ] && [ -x "$JAVA_HOME/bin/javac" ]; then
    export PATH="$JAVA_HOME/bin:$PATH"
elif [ -x /opt/homebrew/opt/openjdk/bin/javac ] && [ "$(uname -s)" = "Darwin" ]; then
    export PATH="/opt/homebrew/opt/openjdk/bin:$PATH"
fi
javac -g --release 17 -encoding UTF-8 -d out src/*.java
case "$1" in
    test1) exec java -cp out GraphTests ;;
    build) exec java -cp out MapDriver "$@" ;;
esac
