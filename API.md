# Supplied classes for today

`MAP.java` is complete. Use it without changes. It opens and checks your input file. The supplied loop in `src/MapDriver.java` uses these calls:

| Call | Result |
|---|---|
| `map.hasNext()` | Whether another connection line remains. |
| `map.next()` | Returns the next connection line and advances the reader. |

Complete four TODO tasks in `src/MapDriver.java`:

| Task | Responsibility |
|---|---|
| TODO 1, in `build` | A `Scanner` reads the three tokens from each line. |
| TODO 2, `find(current, name)` | Returns the node named `name` that can be reached from `current`, or `null`. It marks each node it reaches as visited and does not search from a visited node again. `current` is `null` before the first line. |
| TODO 3, `clearVisited(current)` | Sets visited to false on every node that `find` marked. `current` can be `null`. |
| TODO 4, in `build` | Gives `first` and `second` their Node objects and connects them. Search from `start` for each name. Call `clearVisited(start)` after each search. Create a new Node only when `find` returns `null`. |

The supplied code remembers the first line's first node as `start`. A completed map is represented by that one node reference. Keep the supplied checks and return statement in `build`.

`Node` is one implementation of a region. Its storage is supplied code.

| Call | Result |
|---|---|
| `new Node(name)` | Creates a named node, color 0, visited false. |
| `node.getName()` | Returns its name. |
| `node.connect(other)` | Adds both directions. Repeated connections have no effect. |
| `node.getNeighborCount()` | Returns the number of neighbors. |
| `node.getNeighbor(i)` | Returns the neighbor at index i, starting at 0. |
| `node.getColor()` | Returns 0 for uncolored, otherwise 1 through 4. |
| `node.setColor(c)` | Changes its color. |
| `node.isVisited()` | Returns its visit mark. |
| `node.setVisited(value)` | Changes its visit mark. |

## Input files

Use the `.txt` extension. Each line has two different names and `<->`, separated by spaces or tabs. For example: `A <-> B`.

Each line after the first must include a region from an earlier line. Then a search from `start` can reach every region that is already on the map. MAP stops with the line number when a line breaks this rule. Move that line after a line that names one of its regions.

Names are case-sensitive. Use letters, digits, underscores or hyphens. Blank lines and whole-line comments starting with `#` are permitted. Duplicate and reversed connections have no extra effect. Each file must describe one connected graph with no isolated nodes.

`Scanner connection = new Scanner(line);` creates a Scanner for one line. Use the Scanner documentation to find the method that reads its next token. MAP handles opening the file.
