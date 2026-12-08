import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;

public class MapDriver {
    public static String[] readConnection(String line) {
        Scanner connection = new Scanner(line);
        // TODO 1: Read the first name, arrow, and second name with this Scanner.
        String firstName = null;
        String border = null;
        String secondName = null;
        connection.close();

        // Supplied checks and return.
        if (firstName == null || border == null || secondName == null)
            throw new IllegalStateException("Complete TODO 1 in MapDriver.readConnection.");
        if (!border.equals("<->"))
            throw new IllegalStateException("Read the three tokens in order: first name, <->, second name.");
        return new String[] {firstName, border, secondName};
    }

    public static Node find(Node current, String name) {
        // TODO 2: Return the named node, or null. Stop at null or a visited node.
        // Mark before checking the name. Search neighbors with an indexed loop.
        return null;
    }

    public static void clearVisited(Node current) {
        // TODO 3: Stop at null or an unmarked node. Clear this mark, then its neighbors' marks.
    }

    public static Node build(MAP map) {
        Node start = null;
        while (map.hasNext()) {
            String[] parts = readConnection(map.next());
            String firstName = parts[0];
            String secondName = parts[2];

            // TODO 4: Find each named node from start. Clear marks after each search.
            // Create a Node only when its search returns null. Connect first and second.
            Node first = null;
            Node second = null;
            // END TODO 4

            // Supplied check and starting reference.
            if (first == null || second == null)
                throw new IllegalStateException("Complete TODO 4 in MapDriver.build.");
            if (start == null) start = first;
        }
        return start;
    }

    /** Supplied driver. Complete only the numbered TODOs above and in Solver.java. */
    public static void main(String[] args) {
        try {
            Files.deleteIfExists(Path.of("output/graph.html"));
            if (args.length != 2 || (!args[0].equals("build") && !args[0].equals("four")))
                throw new IllegalArgumentException("Usage: ./run.sh build|four maps/practice.txt");
            MAP map = new MAP(args[1]);
            Node start = build(map);
            map.validateBuild(start);
            String message = "Graph built. Compare the file and display with your paper map.";
            if (args[0].equals("four")) {
                if (!Solver.fourColor(start))
                    throw new IllegalStateException("No four-coloring found. Check the graph and TODO 8.");
                map.validateColoring(4);
                message = "Four-coloring checked. Every region is colored and every border joins different colors.";
            }
            GraphView.write(map, "output/graph.html", message);
            System.out.println(message);
            System.out.println("Wrote output/graph.html. Run ./run.sh view and open port 8000.");
        } catch (StackOverflowError ex) {
            fail("A recursive method did not stop. Check base cases and visit marks.");
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }
    private static void fail(String message) {
        System.err.println("STOPPED: " + message);
        System.err.println("No graph was generated. Fix the problem, then run again.");
        System.exit(1);
    }
}
