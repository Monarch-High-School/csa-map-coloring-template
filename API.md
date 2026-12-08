# Supplied classes

`MAP.java` is complete and ready to use. It handles file reading, input checks and name lookup. Use its methods without changing the class. Put the graph-construction loop in `MapDriver.build`.

`Node` is one implementation of a region. Its private neighbor storage is support code. Use ordinary indexed `for` loops.

| Call | Result |
|---|---|
| `new Node(name)` | A named node, color 0, visited false. |
| `node.getName()` | Its name. |
| `node.connect(other)` | Adds both directions. Repeated connections have no effect. |
| `node.getNeighborCount()` | Number of neighbors. |
| `node.getNeighbor(i)` | Neighbor at index i, starting at 0. |
| `node.getColor()` | 0 for uncolored, otherwise 1 through 4. |
| `node.setColor(c)` | Changes its color. |
| `node.isVisited()` | Whether the current traversal has visited it. |
| `node.setVisited(value)` | Changes the visit mark. |
| `new MAP(filename)` | Reads and checks the input file. It does not construct connections. |
| `map.hasNext()` | Whether another connection line remains. |
| `map.next()` | Next nonblank connection line. Advances the reader. |
| `map.getOrCreateNode(name)` | Existing object for this name, or a new object. |
| `map.getStartNode()` | First created node, or null before any node exists. |
| `NodeTools.clearVisited(start)` | Clears visit marks throughout the connected graph. Preserves colors. |
| `NodeTools.clearColors(start)` | Clears colors. Preserves visit marks. |

A completed map is represented by a reference to one node. `MAP` provides temporary file reading and name lookup. It is not the recursive solver's graph representation.

Names are case-sensitive. Use letters, digits, underscores or hyphens. Each line has two different names and `<->`, separated by spaces or tabs. Blank lines and whole-line comments starting with `#` are permitted. Duplicate and reversed connections have no extra effect. Files can list connections in any order. Our map files describe one connected graph with no isolated nodes. Not every possible graph represents a geographic map.

`Scanner connection = new Scanner(line);` reads tokens from one line. Each `connection.next()` reads the next token. `MAP` handles opening the file. See [Java Scanner documentation](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html).
