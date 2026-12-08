#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
case "${1:-}" in
    view)
        if [ ! -f output/graph.html ]; then
            echo "No graph is available. Complete TODOs 1–4, then run ./run.sh build maps/practice.txt." >&2
            exit 1
        fi
        echo "Open http://localhost:8000/graph.html (Codespaces: open forwarded port 8000)."
        exec python3 -m http.server 8000 --bind 0.0.0.0 --directory output
        ;;
    test)
        if [ "$#" -ne 2 ] || ! [[ "$2" =~ ^([0-8]|all)$ ]]; then
            echo "Use ./run.sh test N, where N is 0 through 8, or ./run.sh test all." >&2
            exit 1
        fi
        ;;
    build|four)
        if [ "$#" -ne 2 ]; then
            echo "Use ./run.sh $1 maps/practice.txt." >&2
            exit 1
        fi
        ;;
    *) echo "Use ./run.sh test N, build FILE, four FILE, or view." >&2; exit 1 ;;
esac
mkdir -p out output
# A failed build must not leave an old graph. Tests do not replace the last successful display.
if [ "$1" != test ]; then rm -f output/graph.html; fi
if [ -n "${JAVA_HOME:-}" ] && [ -x "$JAVA_HOME/bin/javac" ]; then
    export PATH="$JAVA_HOME/bin:$PATH"
elif [ -x /opt/homebrew/opt/openjdk/bin/javac ] && [ "$(uname -s)" = "Darwin" ]; then
    export PATH="/opt/homebrew/opt/openjdk/bin:$PATH"
fi
javac -g --release 17 -encoding UTF-8 -d out src/*.java
case "$1" in
    test) exec java -cp out CheckpointTests "$2" ;;
    build|four) exec java -cp out MapDriver "$@" ;;
esac
