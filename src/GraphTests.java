/** Supplied construction checks for today. These do not build the graph for you. */
public class GraphTests {
    private static int failed = 0;
    private static void check(String filename, int expectedNodes, int expectedEdges) {
        try {
            MAP map = new MAP(filename);
            Node start = MapDriver.build(map);
            map.validateBuild(start);
            if (map.getNodeCount() != expectedNodes) throw new IllegalStateException("Wrong node count.");
            int directions = 0;
            for (int i = 0; i < map.getNodeCount(); i++)
                directions += map.getNode(i).getNeighborCount();
            if (directions != 2 * expectedEdges) throw new IllegalStateException("Wrong connection count.");
            System.out.println("PASS " + filename + ": exact neighbors, both directions, connected graph.");
        } catch (StackOverflowError ex) {
            failed++;
            System.out.println("FAIL " + filename + ": find or clearVisited did not stop. Check its base cases and visit marks.");
        } catch (NullPointerException ex) {
            failed++;
            System.out.println("FAIL " + filename + ": " + ex.getMessage()
                + ". Before the first line, start is null. A search can also return null.");
        } catch (Exception ex) {
            failed++;
            System.out.println("FAIL " + filename + ": " + ex.getMessage());
        }
    }
    public static void main(String[] args) {
        check("maps/practice.txt", 5, 8);
        check("maps/order-and-repeats.txt", 4, 3);
        System.out.println((2 - failed) + " passed; " + failed + " failed.");
        if (failed > 0) System.exit(1);
    }
}
