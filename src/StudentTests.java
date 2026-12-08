public class StudentTests {
    public static void main(String[] args) throws Exception {
        // DAY 3: make two new map files with known answers.
        // Add one check(..., true) and one check(..., false) below.
        // Explain the expected answer on paper before running your code.
        System.out.println("Add your two test calls in StudentTests.java, then run ./run.sh student-tests.");
    }

    /** Supplied. Loads your own file through your graph-construction code. */
    public static void check(String filename, boolean expected) throws Exception {
        Node start = MapDriver.build(new MAP(filename));
        boolean actual = Solver.threeColor(start);
        if (actual != expected)
            throw new AssertionError(filename + ": expected " + expected + ", got " + actual);
        if (actual) GraphTests.requireValidColoring(start, 3);
        else GraphTests.requireUncolored(start);
        System.out.println("PASS " + filename + " expected " + expected);
    }
}
