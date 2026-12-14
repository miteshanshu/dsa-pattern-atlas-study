package atlas.graphs;

/** LeetCode 994 Rotting Oranges: the minutes until no fresh orange is left, or -1. */
public final class Q994 {
    private Q994() {
    }

    /** Hands the grid to the multi-source walk, which writes it as the statement allows. */
    public static int orangesRotting(int[][] grid) {
        return MultiSourceBfs.minutesToRot(grid);
    }
}
