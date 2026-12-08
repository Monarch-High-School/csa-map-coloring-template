# Supplied code and student methods

`MAP.java`, `Node.java`, `GraphView.java`, `ColorTools.java`, and `CheckpointTests.java` are supplied. Do not edit them. The file loop, starting-node reference, command-line driver, and full-run coloring wrapper are also supplied.

The eight TODOs appear in dependency order in `MapDriver.java` and `Solver.java`.

| Method | Contract |
|---|---|
| TODO 1: `MapDriver.readConnection(line)` | Returns the three Scanner tokens in the supplied array: first name, arrow, second name. |
| TODO 2: `MapDriver.find(current, name)` | Returns the same named Node object reachable from current, or null. Stops at null or visited nodes. Marks before checking the name. |
| TODO 3: `MapDriver.clearVisited(current)` | Clears marks left by a search. Stops at null or an unmarked node. Preserves colors. |
| TODO 4: `MapDriver.build(map)` | Reuses existing nodes, creates missing nodes, and connects both names on each line. Clears marks after each search. Returns the supplied starting reference. |
| TODO 5: `Solver.canUseColor(node, color)` | Returns whether no neighbor uses the candidate color. Does not change colors. |
| TODO 6: `Solver.findUncolored(current)` | Returns a reachable node with color 0, or null. Stops at null or visited nodes. Marks before checking the color. |
| TODO 7: `Solver.nextUncolored(start)` | Clears visit marks, then starts a fresh uncolored-node search. |
| TODO 8: `Solver.colorFour(start)` | Tries colors 1–4 recursively. True leaves a complete valid coloring. False undoes this call's attempted choices. Preserves earlier choices during recursion. |

The supplied `Solver.fourColor(start)` clears colors before a full run. It calls `colorFour` and clears visit marks afterward. Recursive calls use `colorFour`, so earlier choices remain in place.

The supplied file loop uses `map.hasNext()` and `map.next()`. `hasNext()` says whether a connection line remains. `next()` returns that line and advances the reader. MAP does not build nodes or connections.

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
