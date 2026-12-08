# Build the Graph — December 8

Today's goal: paper map → connection file → Node objects → graph display → visual check.

## Open your copy

When Archer publishes the template, select **Use this template > Create a new repository**. Choose **Monarch-High-School** as Owner. Use `map-coloring-YOUR-GITHUB-USERNAME` and **Private**. Keep **Include all branches** off. If your copy already exists, continue in it. Open that copy in Codespaces or local VS Code. Give Archer its repository link. This local review copy is not yet published.

## Complete the build

Write today's code in `src/MapDriver.java`.

1. Complete TODO 1 in `build`. Replace the three `null` values with Scanner calls that read the first name, the arrow, and the second name.
2. Complete TODO 2, `find(current, name)`. It returns the node named `name` that can be reached from `current`, or `null`.
3. Complete TODO 3, `clearVisited(current)`. It removes the visit marks that `find` leaves.
4. Complete TODO 4 in `build`. Search from `start` for each name, create a node only when the search finds none, and connect `first` and `second`.

Keep the supplied loop, checks, start node, and return statement. `MAP.java`, `Node.java`, `GraphView.java`, and `GraphTests.java` are complete supplied code. Read [the class reference](API.md). Students do not need to change these files.

The unfinished starter compiles, but its build stops with an error. It generates no graph until construction checks pass.

```bash
./run.sh test1
./run.sh build maps/practice.txt
./run.sh view
```

Run `test1` first. Both checks must pass. Then build the practice file and open the viewer. The tests cover exact neighbors, both directions, a cycle, a new region in either position, repeated and reversed borders, one object per region name, and cleared visit marks.

Open `http://localhost:8000/graph.html`. In Codespaces, open port **8000** from the Ports panel. Keep the server terminal running. Use a second terminal for later builds. Reload after each successful build. If the port is busy, use the existing server.

A failed build removes the previous generated graph. An already open browser page may still show its old drawing. Read the terminal result and reload the page. The `view` command stops if no successful build is available.

## Make your map

Draw a connected paper map. Label each region. Use one connected piece per region. Replace the example in `maps/my-map.txt` with your map's borders. Write one `A <-> B` connection per line. Each line after the first must include a region from an earlier line. Start at one region and add borders outward from the regions already written.

```bash
./run.sh build maps/my-map.txt
```

Reload the viewer. Drag nodes to inspect the connections. Compare every paper border with the text file. Then compare every text-file connection with the graph and its neighbor table. Check for missing and extra connections.

The viewer draws the objects your code constructs. A successful build proves that those objects match the file. You must still check that the file matches your paper map.

## Save today's work

```bash
git status
git add src maps
git commit -m "Build the graph"
git push
```

Confirm that your new commit appears on your private GitHub repository. Generated `out/` and `output/` files stay outside commits.

## Environment

Java 17 or later and Python 3 are required. The supplied Codespaces configuration requests Java 21 and Python 3.12. Local compilation targets Java 17. Student-account Codespaces execution remains a classroom check.
