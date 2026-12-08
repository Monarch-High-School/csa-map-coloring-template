/** Supplied cleanup. These methods also work after an early traversal return. */
public final class NodeTools {
    private NodeTools() { }
    public static void clearVisited(Node start) {
        Node[] nodes = collect(start);
        for (int i = 0; i < nodes.length; i++) nodes[i].setVisited(false);
    }
    public static void clearColors(Node start) {
        Node[] nodes = collect(start);
        for (int i = 0; i < nodes.length; i++) nodes[i].setColor(0);
    }
    // Collect by object identity. Do not depend on students' visited marks.
    static Node[] collect(Node start) {
        if (start == null) return new Node[0];
        Node[] nodes = new Node[16];
        nodes[0] = start;
        int count = 1;
        for (int cursor = 0; cursor < count; cursor++) {
            Node node = nodes[cursor];
            for (int j = 0; j < node.getNeighborCount(); j++) {
                Node neighbor = node.getNeighbor(j);
                boolean found = false;
                for (int k = 0; k < count; k++) if (nodes[k] == neighbor) found = true;
                if (!found) {
                    if (count == nodes.length) nodes = java.util.Arrays.copyOf(nodes, count * 2);
                    nodes[count++] = neighbor;
                }
            }
        }
        return java.util.Arrays.copyOf(nodes, count);
    }
}
