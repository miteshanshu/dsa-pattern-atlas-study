package atlas.graphs;

/** LeetCode 1091 Shortest Path in Binary Matrix: the cells on the shortest clear eight-way path. */
public final class Q1091 {
    private Q1091() {
    }

    /** Hands the grid to the eight-way walk, which answers -1 when no clear path exists. */
    public static int shortestPathBinaryMatrix(int[][] grid) {
        return GridBfs.shortestPath(grid);
    }
}
