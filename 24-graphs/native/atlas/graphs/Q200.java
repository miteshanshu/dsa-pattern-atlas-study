package atlas.graphs;

/**
 * 200. Number of Islands.
 *
 * <p>The grid arrives as rows of '1' and '0', and an island is a set of land cells joined by
 * shared sides. That is a component question on a grid, so the answer is the count of the
 * flood fill: read the cells in row order, and every land cell still standing starts an island
 * and sinks it, which marks every cell of that island and leaves the scan nothing to count twice.
 */
public final class Q200 {
    private Q200() {
    }

    public static int numIslands(char[][] grid) {
        return GridFloodFill.countInPlace(grid);
    }
}
