import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/** Complete supplied file reader and temporary name lookup. Use without changes.
 * Complete the two tasks in MapDriver.build, not in this class.
 * This class provides lines and named objects; the student loop connects them.
 */
public class MAP {
    private String[] lines = new String[16];
    private int lineCount = 0;
    private int position = 0;
    private Node[] nodes = new Node[16];
    private int nodeCount = 0;

    public MAP(String filename) throws FileNotFoundException {
        try (Scanner file = new Scanner(new File(filename), "UTF-8")) {
            int lineNumber = 0;
            while (file.hasNextLine()) {
                String line = file.nextLine().trim();
                lineNumber++;
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = line.split("\\s+");
                if (parts.length != 3 || !parts[1].equals("<->")
                        || !parts[0].matches("[A-Za-z0-9_-]+")
                        || !parts[2].matches("[A-Za-z0-9_-]+")
                        || parts[0].equals(parts[2]))
                    throw new IllegalArgumentException(filename + ":" + lineNumber
                        + ": expected two different names: A <-> B");
                if (lineCount == lines.length)
                    lines = java.util.Arrays.copyOf(lines, lines.length * 2);
                lines[lineCount++] = line;
            }
        }
        if (lineCount == 0) throw new IllegalArgumentException(filename + ": no connections found.");
    }
    public boolean hasNext() { return position < lineCount; }
    public String next() {
        if (!hasNext()) throw new java.util.NoSuchElementException("No more connection lines.");
        return lines[position++];
    }
    public Node getOrCreateNode(String name) {
        for (int i = 0; i < nodeCount; i++)
            if (nodes[i].getName().equals(name)) return nodes[i];
        Node node = new Node(name);
        if (nodeCount == nodes.length)
            nodes = java.util.Arrays.copyOf(nodes, nodes.length * 2);
        nodes[nodeCount++] = node;
        return node;
    }
    public Node getStartNode() { return nodeCount == 0 ? null : nodes[0]; }
    // Support methods for the viewer and tests. Students need not use these.
    public int getNodeCount() { return nodeCount; }
    public Node getNode(int index) {
        if (index < 0 || index >= nodeCount) throw new IndexOutOfBoundsException(index);
        return nodes[index];
    }
    /** Supplied checks. These inspect the student-built objects; they do not add edges. */
    public void validateBuild(Node start) {
        if (start == null || start != getStartNode())
            throw new IllegalStateException("Build is incomplete: no starting node. Complete MapDriver.build.");
        if (hasNext()) throw new IllegalStateException("Build is incomplete: unread connection lines remain.");
        for (int i = 0; i < lineCount; i++) {
            String[] parts = lines[i].split("\\s+");
            Node a = findNode(parts[0]), b = findNode(parts[2]);
            if (a == null || b == null || !hasNeighbor(a, b) || !hasNeighbor(b, a))
                throw new IllegalStateException("Missing connection: " + lines[i]
                    + ". Complete the connection task in MapDriver.build.");
        }
        for (int i = 0; i < nodeCount; i++) {
            Node a = nodes[i];
            boolean namedInFile = false;
            for (int j = 0; j < lineCount; j++) {
                String[] parts = lines[j].split("\\s+");
                if (a.getName().equals(parts[0]) || a.getName().equals(parts[2])) namedInFile = true;
            }
            if (!namedInFile) throw new IllegalStateException("Extra node: " + a.getName());
            for (int j = 0; j < a.getNeighborCount(); j++) {
                Node b = a.getNeighbor(j);
                if (findNode(b.getName()) != b || !expectedEdge(a.getName(), b.getName()))
                    throw new IllegalStateException("Extra connection: " + a.getName() + " <-> " + b.getName());
            }
        }
        if (!isConnected())
            throw new IllegalStateException("The graph is disconnected. Check the borders in your input file.");
    }
    private Node findNode(String name) {
        for (int i = 0; i < nodeCount; i++) if (nodes[i].getName().equals(name)) return nodes[i];
        return null;
    }
    private static boolean hasNeighbor(Node a, Node b) {
        for (int i = 0; i < a.getNeighborCount(); i++) if (a.getNeighbor(i) == b) return true;
        return false;
    }
    private boolean expectedEdge(String a, String b) {
        for (int i = 0; i < lineCount; i++) {
            String[] parts = lines[i].split("\\s+");
            if ((a.equals(parts[0]) && b.equals(parts[2]))
                || (a.equals(parts[2]) && b.equals(parts[0]))) return true;
        }
        return false;
    }
    public boolean isConnected() {
        if (nodeCount == 0) return false;
        Node[] reached = new Node[nodeCount];
        int count = 1;
        reached[0] = nodes[0];
        for (int i = 0; i < count; i++) {
            Node a = reached[i];
            for (int j = 0; j < a.getNeighborCount(); j++) {
                Node b = a.getNeighbor(j);
                if (findNode(b.getName()) != b) return false;
                boolean seen = false;
                for (int k = 0; k < count; k++) if (reached[k] == b) seen = true;
                if (!seen) reached[count++] = b;
            }
        }
        return count == nodeCount;
    }
}
