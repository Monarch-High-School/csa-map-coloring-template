public class Solver {
    /** DAY 2: examine a node, then recursively search its neighbors.
     * Caller clears visited marks before starting each complete search. */
    public static Node findUncolored(Node node) {
        // TODO: stop at null or a visited node; mark before visiting neighbors.
        // Return an uncolored node, or null if this search finds none.
        return null;
    }

    /** DAY 2: return whether every neighbor has a different color. */
    public static boolean canUseColor(Node node, int color) {
        // TODO: inspect neighbors with an indexed for loop.
        return false;
    }

    /** Supplied entry point: start each run with no color assignments. */
    public static boolean fourColor(Node start) {
        NodeTools.clearColors(start);
        return colorFour(start);
    }

    /** DAY 2: recursive four-color backtracking search. */
    public static boolean colorFour(Node start) {
        // TODO: clear visit marks, then find an uncolored node from start.
        // If none remains, return true.
        // Try colors 1 through 4. Undo a failed choice with setColor(0).
        return false;
    }

    /** Supplied entry point: clear the earlier four-color result first. */
    public static boolean threeColor(Node start) {
        NodeTools.clearColors(start);
        return colorThree(start);
    }

    /** DAY 3: return true exactly when a three-coloring exists.
     * On false, undo all attempted color assignments. */
    public static boolean colorThree(Node start) {
        // TODO: adapt your search to try only colors 1 through 3.
        return false;
    }
}
