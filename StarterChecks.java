import java.util.concurrent.*;

/** Extra checks for TODOs 2 and 3. Place this file beside run.sh. */
public class StarterChecks {
    private static void expect(boolean condition) {
        if (!condition) throw new AssertionError();
    }

    private static Node[] graph(int count, int[][] edges) {
        Node[] nodes = new Node[count];
        for (int i = 0; i < count; i++) nodes[i] = new Node("N" + i);
        for (int[] edge : edges) nodes[edge[0]].connect(nodes[edge[1]]);
        return nodes;
    }

    private static void nullStart() {
        expect(MapDriver.find(null, "N0") == null);
    }

    private static void startingNode() {
        Node node = new Node("North");
        expect(MapDriver.find(node, new String("North")) == node);
    }

    private static void neighbor() {
        Node[] n = graph(2, new int[][] {{0,1}});
        expect(MapDriver.find(n[0], "N1") == n[1]);
    }

    private static void laterBranch() {
        Node[] n = graph(6, new int[][] {{0,1},{1,3},{0,2},{2,4},{4,5}});
        expect(MapDriver.find(n[0], "N5") == n[5]);
    }

    private static void missingName() {
        Node[] n = graph(3, new int[][] {{0,1},{1,2},{2,0}});
        expect(MapDriver.find(n[0], "Missing") == null);
        for (Node node : n) expect(node.isVisited());
    }

    private static void visitMarks() {
        Node[] n = graph(2, new int[][] {{0,1}});
        expect(MapDriver.find(n[0], "N0") == n[0]);
        expect(n[0].isVisited());
        expect(MapDriver.find(n[0], "N0") == null);
        expect(MapDriver.find(n[0], "N1") == null);

        n = graph(3, new int[][] {{0,1},{1,2}});
        n[1].setVisited(true);
        expect(MapDriver.find(n[0], "N2") == null);
    }

    private static void preservesGraph() {
        Node[] n = graph(3, new int[][] {{0,1},{1,2},{2,0}});
        Node[][] before = new Node[n.length][];
        for (int i = 0; i < n.length; i++) {
            n[i].setColor(i + 1);
            before[i] = new Node[n[i].getNeighborCount()];
            for (int j = 0; j < before[i].length; j++) before[i][j] = n[i].getNeighbor(j);
        }
        expect(MapDriver.find(n[0], "N2") == n[2]);
        for (Node node : n) node.setVisited(false);
        expect(MapDriver.find(n[0], "Missing") == null);
        for (int i = 0; i < n.length; i++) {
            expect(n[i].getName().equals("N" + i));
            expect(n[i].getColor() == i + 1);
            expect(n[i].getNeighborCount() == before[i].length);
            for (int j = 0; j < before[i].length; j++) expect(n[i].getNeighbor(j) == before[i][j]);
        }
    }

    private static void markAll(Node[] nodes) {
        for (Node node : nodes) node.setVisited(true);
    }

    private static void expectUnmarked(Node[] nodes) {
        for (Node node : nodes) expect(!node.isVisited());
    }

    private static void clearNull() {
        MapDriver.clearVisited(null);
    }

    private static void clearWholeGraph() {
        Node[] solo = graph(1, new int[][] {});
        markAll(solo);
        MapDriver.clearVisited(solo[0]);
        expectUnmarked(solo);

        Node[] n = graph(6, new int[][] {{0,1},{1,2},{2,0},{0,3},{3,4},{3,5}});
        markAll(n);
        MapDriver.clearVisited(n[0]);
        expectUnmarked(n);
    }

    private static void clearPartialSearch() {
        Node[] n = graph(5, new int[][] {{0,1},{1,2},{0,3},{3,4}});
        n[0].setVisited(true);
        n[1].setVisited(true);
        n[2].setVisited(true);
        MapDriver.clearVisited(n[0]);
        expectUnmarked(n);
    }

    private static void clearRepeatedly() {
        Node[] n = graph(3, new int[][] {{0,1},{1,2},{2,0}});
        markAll(n);
        MapDriver.clearVisited(n[0]);
        expectUnmarked(n);
        MapDriver.clearVisited(n[0]);
        expectUnmarked(n);
        MapDriver.clearVisited(new Node("Unmarked"));
        markAll(n);
        MapDriver.clearVisited(n[2]);
        expectUnmarked(n);
    }

    private static void clearPreservesGraph() {
        Node[] n = graph(4, new int[][] {{0,1},{1,2},{2,0},{2,3}});
        Node[][] before = new Node[n.length][];
        for (int i = 0; i < n.length; i++) {
            n[i].setColor(i == 0 ? 0 : i + 1);
            before[i] = new Node[n[i].getNeighborCount()];
            for (int j = 0; j < before[i].length; j++) before[i][j] = n[i].getNeighbor(j);
        }
        markAll(n);
        MapDriver.clearVisited(n[0]);
        expectUnmarked(n);
        for (int i = 0; i < n.length; i++) {
            expect(n[i].getName().equals("N" + i));
            expect(n[i].getColor() == (i == 0 ? 0 : i + 1));
            expect(n[i].getNeighborCount() == before[i].length);
            for (int j = 0; j < before[i].length; j++) expect(n[i].getNeighbor(j) == before[i][j]);
        }
    }

    private static void searchAfterClearing() {
        Node[] n = graph(5, new int[][] {{0,1},{1,2},{2,0},{0,3},{3,4}});
        expect(MapDriver.find(n[0], "N1") == n[1]);
        MapDriver.clearVisited(n[0]);
        expectUnmarked(n);
        expect(MapDriver.find(n[0], "N4") == n[4]);
        MapDriver.clearVisited(n[0]);
        expectUnmarked(n);
        expect(MapDriver.find(n[0], "Missing") == null);
        for (Node node : n) expect(node.isVisited());
        MapDriver.clearVisited(n[0]);
        expectUnmarked(n);
    }

    private static int runChecks(String group, String[] names, Runnable[] checks) {
        int passed = 0;
        for (int i = 0; i < checks.length; i++) {
            ExecutorService worker = Executors.newSingleThreadExecutor(task -> {
                Thread thread = new Thread(task);
                thread.setDaemon(true);
                return thread;
            });
            Future<?> result = worker.submit(checks[i]);
            try {
                result.get(3, TimeUnit.SECONDS);
                System.out.println("PASS " + group + ": " + names[i]);
                passed++;
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                break;
            } catch (ExecutionException | TimeoutException ex) {
                // Report only passing checks. Continue after incorrect or unfinished work.
            } finally {
                result.cancel(true);
                worker.shutdownNow();
            }
        }
        System.out.println("Passing " + group + " checks: " + passed + " / " + checks.length + ".");
        return passed;
    }

    public static void main(String[] args) {
        String[] findNames = {
            "Null starting node",
            "Name match at the starting node",
            "Name match at a neighbor",
            "Name match several connections away in a later branch",
            "Missing name in a cycle",
            "Search visit marks",
            "Names, colors and connections stay unchanged"
        };
        Runnable[] findChecks = {
            StarterChecks::nullStart, StarterChecks::startingNode, StarterChecks::neighbor,
            StarterChecks::laterBranch, StarterChecks::missingName, StarterChecks::visitMarks,
            StarterChecks::preservesGraph
        };
        String[] clearNames = {
            "Null starting node",
            "Clear the whole marked graph, including cycles and branches",
            "Clear marks after a search visits only part of the graph",
            "Clear repeatedly and from different starting nodes",
            "Names, colors and connections stay unchanged",
            "Find works again after clearing successful and missing-name searches"
        };
        Runnable[] clearChecks = {
            StarterChecks::clearNull, StarterChecks::clearWholeGraph, StarterChecks::clearPartialSearch,
            StarterChecks::clearRepeatedly, StarterChecks::clearPreservesGraph, StarterChecks::searchAfterClearing
        };
        int passed = runChecks("find", findNames, findChecks)
                   + runChecks("clearVisited", clearNames, clearChecks);
        int total = findChecks.length + clearChecks.length;
        System.out.println("Passing checks: " + passed + " / " + total + ".");
        System.exit(passed == total ? 0 : 1);
    }
}
