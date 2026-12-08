import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;

public class MapDriver {
    /** Today's work: complete TODO 1 and TODO 4 in build, then TODO 2 and TODO 3 below it. */
    public static Node build(MAP map) {
        Node start = null;
        while (map.hasNext()) {
            String line = map.next();
            Scanner connection = new Scanner(line);

            // TODO 1: Replace each null with a call that reads the next token.
            // Read the first name, the <-> symbol, then the second name.
            String firstName = null;
            String border = null;
            String secondName = null;
            connection.close();

            // Supplied check. Keep this code unchanged.
            if (firstName == null || border == null || secondName == null)
                throw new IllegalStateException("Build is incomplete: finish TODO 1 in src/MapDriver.java.");
            if (!border.equals("<->"))
                throw new IllegalStateException("Read all three tokens in order: first name, <->, second name.");

            // TODO 4: Give first and second their Node objects, then connect them.
            // Search the map from start with find. Call clearVisited(start) after each search.
            // Create a new Node only when find returns null.
            Node first = null;
            Node second = null;

            // END TODO 4

            // Supplied check and start node. Keep this code unchanged.
            if (first == null || second == null)
                throw new IllegalStateException("Build is incomplete: finish TODO 4 in src/MapDriver.java.");
            if (start == null) start = first;
        }
        // Supplied return. A map is represented by a reference to one node.
        return start;
    }

    /** TODO 2: Return the node named name that can be reached from current.
     * Return null when no reachable node has that name.
     * Mark each node visited when you reach it. Do not search from a visited node again.
     * current is null before the first line, when the map has no nodes yet.
     */
    public static Node find(Node current, String name) {
        return null;
    }

    /** TODO 3: Set visited to false on every node that find marked.
     * current can be null. Stop at a node that is already unmarked.
     */
    public static void clearVisited(Node current) {
    }

    /** Supplied driver. Edit only the TODO tasks above. */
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
        } catch (StackOverflowError ex) {
            System.err.println("BUILD STOPPED: find or clearVisited did not stop. Check its base cases and visit marks.");
            System.err.println("No graph was generated. Fix the problem, then run build again.");
            System.exit(1);
        } catch (NullPointerException ex) {
            System.err.println("BUILD STOPPED: " + ex.getMessage() + ".");
            System.err.println("Before the first line, start is null. A search can also return null.");
            System.err.println("No graph was generated. Fix the problem, then run build again.");
            System.exit(1);
        } catch (Exception ex) {
            System.err.println("BUILD STOPPED: " + ex.getMessage());
            System.err.println("No graph was generated. Fix the problem, then run build again.");
            System.exit(1);
        }
    }
}
