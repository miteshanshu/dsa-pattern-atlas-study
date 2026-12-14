package atlas.graphs;

/**
 * 1020. Number of Enclaves.
 *
 * <p>A land cell is enclosed when no walk over land takes it off the boundary, so the cells that
 * are not enclosed are exactly the ones the border can reach. The route is to walk in from every
 * land cell on the border, marking what it reaches, and then to count the land still standing.
 */
public final class Q1020 {
    private static final int LAND = 1;
    private static final int REACHED = 2;

    private Q1020() {
    }

    public static int numEnclaves(int[][] grid) {
        if (grid == null) {
            throw new IllegalArgumentException("the grid is required");
        }
        FloodFill.markReachableFromBorder(grid, LAND, REACHED);
        int enclosed = 0;
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == LAND) {
                    enclosed++;
                }
            }
        }
        return enclosed;
    }
}
