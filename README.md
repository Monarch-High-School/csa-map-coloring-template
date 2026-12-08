# Map Coloring

Three class lessons use the same repository. Keep your work in this copy each day.

| Class | Code you write | What you check |
|---|---|---|
| December 8 | `MapDriver.build` | Paper map, connection file and displayed graph agree. |
| December 9 | Search and four-color methods in `Solver` | Every node has a color from 1 through 4. Every edge joins different colors. |
| December 11 | Three-color method and calls in `StudentTests` | Correct yes/no decisions on examples with known answers. |

## Open your copy

When Archer publishes the template, select **Use this template > Create a new repository**. Choose **Monarch-High-School** as Owner. Use `map-coloring-YOUR-GITHUB-USERNAME` and **Private**. Keep **Include all branches** off. If your copy already exists, continue in it. Open that copy in Codespaces or local VS Code. Give Archer its repository link. This review copy has no published GitHub URL yet.

## Day 1: construct the graph

`src/MAP.java` is complete supplied code. Use it without changes. Write today's code only in `build` in `src/MapDriver.java`.

Read [the supplied API](API.md). Complete the construction loop in `build` in `src/MapDriver.java`. Use `map.hasNext()` and `map.next()` in a `while` loop. A line looks like `A <-> B`. Connect the regions described by each line. Keep the supplied return statement.

```bash
./run.sh build maps/practice.map
./run.sh view
```

Open `http://localhost:8000/graph.html`. In Codespaces, open port **8000** from the Ports panel. Keep this server terminal running. Use a second terminal for later runs. Reload the page after each run. If port 8000 is busy, use the existing server instead of starting another.

The viewer draws the Node objects your code constructs. It does not draw the input file for you. Drag nodes to inspect connections. The neighbor table shows every constructed connection. A correct display cannot prove that your file matches your paper map. Check both steps.

Create `maps/my-map.map` from your own connected paper map. Load it and compare every border. Run `./run.sh test1` for additional feedback. A failure is information for revision.

## Day 2: find a four-coloring

Complete `findUncolored`, `canUseColor` and `colorFour` in `src/Solver.java`. The supplied `fourColor` wrapper clears colors before each full run. Clear visit marks before each new traversal inside the search. Color 0 means uncolored. Use indexed `for` loops for neighbors and candidate colors.

```bash
./run.sh test2
./run.sh four maps/practice.map
./run.sh four maps/switzerland.map
```

The supplied tests use prebuilt graphs independently of `MapDriver.build`. This lets you work on recursion if your loader needs more time. The interactive viewer still uses your own loader. Your teacher can supply a Day 1 recovery file while preserving your earlier work.

## Day 3: decide whether three colors suffice

Complete `colorThree`. The supplied `threeColor` wrapper clears the earlier four-color result first. A successful search leaves a valid coloring. An unsuccessful search returns false and clears attempted colors.

```bash
./run.sh test3
./run.sh three maps/practice.map
./run.sh three maps/four-required.map
./run.sh student-tests
```

Create two new connected map files. Explain why one permits three colors and the other requires four. Add both calls in `src/StudentTests.java`, such as `check("maps/my-yes.map", true);`. Use different examples from the supplied tests. Tests check valid colorings, not one exact choice of colors.

## Save each class's work

```bash
git status
git add src maps
git commit -m "Build the graph"
git push
```

Use a message that describes that day's work. Confirm the new commit appears on your private GitHub repository. Generated `out/` and `output/` files stay outside commits. No points, rubric or separate project deadline applies to these lessons.

## Environment

Java 17 or later and Python 3 are required. The supplied Codespaces configuration requests Java 21 and Python 3.12. Local compilation targets Java 17. A fresh local copy is tested; a student-account Codespaces run remains a classroom check.

See [map sources](maps/SOURCES.md) for the Switzerland fixture.
