/** Visible learning checks, not a grading system. */
public class GraphTests {
    private static int passed = 0;
    private static int failed = 0;
    private static void run(String name, Checked task) {
        try { task.run(); passed++; System.out.println("PASS " + name); }
        catch (Throwable ex) {
            failed++; System.out.println("FAIL " + name + ": " + ex.getMessage());
        }
    }
    // Support implementation only. Students do not need interfaces or lambdas.
    private interface Checked { void run() throws Exception; }
    public static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
    public static void requireValidColoring(Node start, int limit) {
        Node[] all = NodeTools.collect(start);
        require(all.length > 0, "Expected a nonempty graph.");
        for (int i = 0; i < all.length; i++) {
            Node n = all[i];
            require(n.getColor() >= 1 && n.getColor() <= limit,
                n.getName() + " has invalid color " + n.getColor());
            for (int j = 0; j < n.getNeighborCount(); j++)
                require(n.getColor() != n.getNeighbor(j).getColor(),
                    n.getName() + " and " + n.getNeighbor(j).getName() + " share a color.");
        }
    }
    public static void requireUncolored(Node start) {
        Node[] all = NodeTools.collect(start);
        for (int i = 0; i < all.length; i++)
            require(all[i].getColor() == 0, "Failed search left a color on " + all[i].getName());
    }
    private static void loader(String filename) throws Exception {
        Node expected = Fixtures.load(filename);
        Node[] wantedNodes = NodeTools.collect(expected);
        MAP actual = new MAP(filename);
        Node start = MapDriver.build(actual);
        require(start != null, "Loader returned null. Complete build.");
        require(actual.getNodeCount() == wantedNodes.length, "Wrong node count.");
        require(NodeTools.collect(start).length == actual.getNodeCount(), "Some nodes are unreachable.");
        for (int i = 0; i < wantedNodes.length; i++) {
            Node e = wantedNodes[i], a = null;
            for (int k = 0; k < actual.getNodeCount(); k++)
                if (actual.getNode(k).getName().equals(e.getName())) a = actual.getNode(k);
            require(a != null, "Missing node " + e.getName());
            require(a.getNeighborCount() == e.getNeighborCount(), "Wrong neighbor count at " + e.getName());
            for (int j = 0; j < e.getNeighborCount(); j++) {
                String wanted = e.getNeighbor(j).getName();
                boolean found = false;
                for (int k = 0; k < a.getNeighborCount(); k++)
                    if (a.getNeighbor(k).getName().equals(wanted)) found = true;
                require(found, "Missing edge " + a.getName() + " <-> " + wanted);
            }
        }
    }
    public static void main(String[] args) throws Exception {
        String day = args.length == 0 ? "1" : args[0];
        if (day.equals("1") || day.equals("all")) {
            run("practice map, exact neighbors", () -> loader("maps/practice.map"));
            run("arbitrary order and repeated borders", () -> loader("maps/order-and-repeats.map"));
            run("Switzerland, exact neighbors", () -> loader("maps/switzerland.map"));
        }
        if (day.equals("2") || day.equals("all")) {
            run("neighbor color check", () -> {
                Node a = new Node("A"), b = new Node("B"); a.connect(b); b.setColor(2);
                require(Solver.canUseColor(a, 1), "Color 1 is available.");
                require(!Solver.canUseColor(a, 2), "Neighbor already uses color 2.");
            });
            run("search through colored nodes and a cycle", () -> {
                Node s = Fixtures.load("maps/triangle.map");
                s.setColor(1); s.getNeighbor(0).setColor(2);
                NodeTools.clearVisited(s);
                Node found = Solver.findUncolored(s);
                require(found != null && found.getColor() == 0, "Find the remaining uncolored node.");
                found.setColor(3); NodeTools.clearVisited(s);
                require(Solver.findUncolored(s) == null, "All nodes are colored.");
            });
            String[] names = {"edge", "triangle", "practice", "four-required", "backtrack", "switzerland"};
            for (int i = 0; i < names.length; i++) {
                final String name = names[i];
                run("four colors: " + name, () -> {
                    Node s = Fixtures.load("maps/" + name + ".map");
                    require(Solver.fourColor(s), "A four-coloring exists.");
                    requireValidColoring(s, 4);
                    require(Solver.fourColor(s), "A second run must also work.");
                    requireValidColoring(s, 4);
                });
            }
        }
        if (day.equals("3") || day.equals("all")) {
            String[] names = {"edge", "triangle", "practice", "four-required", "switzerland"};
            boolean[] answers = {true, true, true, false, false};
            for (int i = 0; i < names.length; i++) {
                final String name = names[i]; final boolean expected = answers[i];
                run("three colors: " + name + " expects " + expected, () -> {
                    Node s = Fixtures.load("maps/" + name + ".map");
                    require(Solver.fourColor(s), "Start with a working four-coloring.");
                    require(Solver.threeColor(s) == expected, "Wrong three-color decision.");
                    if (expected) requireValidColoring(s, 3); else requireUncolored(s);
                    require(Solver.threeColor(s) == expected, "Repeat the decision on the same objects.");
                });
            }
        }
        System.out.println(passed + " passed; " + failed + " failed.");
        if (failed > 0) System.exit(1);
    }
}
