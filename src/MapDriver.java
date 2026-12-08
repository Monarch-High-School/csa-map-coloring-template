import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;

public class MapDriver {
    /** Today's work: complete the two TODO tasks inside this supplied loop. */
    public static Node build(MAP map) {
        while (map.hasNext()) {
            String line = map.next();
            Scanner connection = new Scanner(line);

            // TODO 1: Replace each null with a call that reads the next token.
            // Read the first name, the <-> symbol, then the second name.
            String firstName = null;
            String border = null;
            String secondName = null;
            connection.close();

            // Supplied check and node lookup. Keep this code unchanged.
            if (firstName == null || border == null || secondName == null)
                throw new IllegalStateException("Build is incomplete: finish TODO 1 in src/MapDriver.java.");
            if (!border.equals("<->"))
                throw new IllegalStateException("Read all three tokens in order: first name, <->, second name.");
            Node first = map.getOrCreateNode(firstName);
            Node second = map.getOrCreateNode(secondName);

            // TODO 2: Add one statement to connect first and second.
            // END TODO 2
        }
        // Supplied return. A map is represented by a reference to one node.
        return map.getStartNode();
    }

    /** Supplied driver. Edit only the two tasks in build above. */
    public static void main(String[] args) {
        try {
            Files.deleteIfExists(Path.of("output/graph.html"));
            if (args.length != 2 || !args[0].equals("build"))
                throw new IllegalArgumentException("Usage: ./run.sh build maps/practice.txt");
            MAP map = new MAP(args[1]);
            Node start = build(map);
            map.validateBuild(start);
            GraphView.write(map, "output/graph.html", "Graph construction checks passed. Compare this graph with your paper map.");
            System.out.println("Build checks passed. Wrote output/graph.html.");
            System.out.println("Run ./run.sh view and open port 8000. Reload after each successful build.");
        } catch (Exception ex) {
            System.err.println("BUILD STOPPED: " + ex.getMessage());
            System.err.println("No graph was generated. Fix the problem, then run build again.");
            System.exit(1);
        }
    }
}
