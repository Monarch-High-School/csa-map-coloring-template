# Supplied classes for today

`MAP.java` is complete. Use it without changes. It opens and checks your input file. The supplied loop in `src/MapDriver.java` uses these calls:

| Call | Result |
|---|---|
| `map.hasNext()` | Whether another connection line remains. |
| `map.next()` | Returns the next connection line and advances the reader. |

Complete the two TODO tasks inside `MapDriver.build`. A `Scanner` reads the three tokens from each line. The supplied code then makes `first` and `second` available as Node references. Your connection statement must join these nodes.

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

A completed map is represented by a reference to one node. Keep the supplied return statement in `build`.

## Input files

Use the `.txt` extension. Each line has two different names and `<->`, separated by spaces or tabs. For example: `A <-> B`.

Names are case-sensitive. Use letters, digits, underscores or hyphens. Blank lines and whole-line comments starting with `#` are permitted. Connections can appear in any order. Duplicate and reversed connections have no extra effect. Each file must describe one connected graph with no isolated nodes.

`Scanner connection = new Scanner(line);` creates a Scanner for one line. Use the Scanner documentation to find the method that reads its next token. MAP handles opening the file.
