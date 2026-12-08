/** Supplied prebuilt fixtures. These do not implement the student file loader. */
public final class Fixtures {
    private Fixtures() { }
    public static Node load(String filename) {
        String name = java.nio.file.Path.of(filename).getFileName().toString();
        if (name.equals("edge.map")) return make(new String[]{"A","B"}, new int[][]{{0,1}});
        if (name.equals("triangle.map")) return make(new String[]{"A","B","C"}, new int[][]{{0,1},{1,2},{2,0}});
        if (name.equals("practice.map")) return make(new String[]{"A","B","C","D","E"}, new int[][]{{0,1},{1,2},{2,3},{3,0},{4,0},{4,1},{4,2},{4,3}});
        if (name.equals("order-and-repeats.map")) return make(new String[]{"A","B","C","D"}, new int[][]{{0,1},{1,2},{2,3}});
        if (name.equals("four-required.map")) return make(new String[]{"A","B","C","D"}, new int[][]{{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}});
        if (name.equals("backtrack.map")) return make(new String[]{"A","B","C","D","E","F"}, new int[][]{{0,1},{0,2},{1,3},{2,3},{1,4},{2,4},{3,5},{4,5}});
        if (name.equals("switzerland.map")) {
            String[] names = new String[26];
            for (int i = 0; i < names.length; i++) names[i] = "" + (i + 1);
            return make(names, SWISS);
        }
        throw new IllegalArgumentException("Use MapDriver.build(new MAP(filename)) for your own files.");
    }
    private static Node make(String[] names, int[][] edges) {
        Node[] nodes = new Node[names.length];
        for (int i = 0; i < names.length; i++) nodes[i] = new Node(names[i]);
        for (int i = 0; i < edges.length; i++) nodes[edges[i][0]].connect(nodes[edges[i][1]]);
        return nodes[0];
    }
    private static final int[][] SWISS = {{0,4},{0,8},{0,13},{0,16},{0,18},{0,19},{1,2},{1,3},{1,5},{1,6},{1,9},{1,10},{1,18},{1,21},{1,22},{1,23},{1,25},{2,4},{2,5},{2,6},{2,8},{2,18},{3,4},{3,5},{3,6},{3,7},{3,17},{3,20},{3,22},{4,6},{4,7},{4,8},{4,16},{5,6},{7,16},{7,17},{8,18},{9,21},{9,23},{10,12},{10,18},{10,25},{11,12},{12,18},{12,25},{13,19},{14,15},{14,16},{15,16},{16,17},{16,19},{17,20},{20,22},{21,22},{21,23},{21,24},{23,25}};
}
