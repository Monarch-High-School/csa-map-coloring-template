import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/** Complete supplied file reader and temporary name lookup. Use without changes.
 * Write the graph-construction loop in MapDriver.build, not in this class.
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
    public boolean isConnected() {
        return nodeCount > 0 && NodeTools.collect(getStartNode()).length == nodeCount;
    }
}
