import java.util.Scanner;

public class MapDriver {
    /** DAY 1: read each connection, obtain its nodes, and connect them. */
    public static Node build(MAP map) {
        // TODO: while (map.hasNext()) { ... }
        // map.next() gives one line such as "A <-> B".
        // Use a Scanner on that line. Read the two names and the arrow.
        // map.getOrCreateNode(name) gives the same object for a repeated name.
        // first.connect(second) adds both directions.
        return map.getStartNode();
    }

    /** Supplied command-line driver. Edit build above. */
    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.out.println("Usage: ./run.sh build|four|three maps/practice.map");
            return;
        }
        String mode = args[0];
        if (!mode.equals("build") && !mode.equals("four") && !mode.equals("three"))
            throw new IllegalArgumentException("Use build, four or three.");
        MAP map = new MAP(args[1]);
        Node start = build(map);
        String message = "Graph constructed by MapDriver.build";
        if (start == null) message = "No nodes yet. Complete MapDriver.build, then run again.";
        else if (!map.isConnected())
            message = "Graph is disconnected. Check missing connections before coloring.";
        else if (mode.equals("four")) {
            boolean result = Solver.fourColor(start);
            message = result ? "Four-color method returned true. Inspect every edge."
                             : "Four-color method returned false.";
        } else if (mode.equals("three")) {
            boolean result = Solver.threeColor(start);
            message = result ? "Three-color method returned true. Inspect every edge."
                             : "Three-color method returned false. Check your tests.";
        }
        GraphView.write(map, "output/graph.html", message);
        System.out.println(message);
        System.out.println("Wrote output/graph.html. Run ./run.sh view and open port 8000.");
    }
}
