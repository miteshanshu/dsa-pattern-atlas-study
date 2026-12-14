package atlas.graphs;

/** Prints the row's lesson and both practice problems. */
public final class GridBfsDemo {
    private GridBfsDemo() {
    }

    /** Runs the lesson and the official examples of 1091 and 909. */
    public static void main(String[] args) {
        int[][] lesson = {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}};
        System.out.println("rows: " + lesson.length);
        System.out.println("columns: " + lesson[0].length);
        System.out.println("cells: " + GridBfs.shortestPath(lesson));

        System.out.println("q1091 first: " + Q1091.shortestPathBinaryMatrix(new int[][] {{0, 1}, {1, 0}}));
        System.out.println("q1091 second: " + Q1091.shortestPathBinaryMatrix(new int[][] {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}}));
        System.out.println("q1091 third: " + Q1091.shortestPathBinaryMatrix(new int[][] {{1, 0, 0}, {1, 1, 0}, {1, 1, 0}}));

        int[][] first = {
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, 35, -1, -1, 13, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, 15, -1, -1, -1, -1}};
        int[][] second = {{-1, -1}, {-1, 3}};
        System.out.println("q909 first: " + Q909.snakesAndLadders(first));
        System.out.println("q909 second: " + Q909.snakesAndLadders(second));
    }
}
