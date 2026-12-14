package atlas.peak;

/** Find a peak in a grid by halving the columns: the row of a column's maximum decides the direction. */
public final class Peak2D {

    private Peak2D() {
    }

    /** The position of a peak as {row, column}. Cells outside the grid count as smaller than any cell. */
    public static int[] findPeak(int[][] grid) {
        check(grid);
        int cols = grid[0].length;
        int low = 0;
        int high = cols - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int row = rowOfMaximum(grid, mid);
            int value = grid[row][mid];
            int left = mid > 0 ? grid[row][mid - 1] : Integer.MIN_VALUE;
            int right = mid + 1 < cols ? grid[row][mid + 1] : Integer.MIN_VALUE;
            if (left > value) {
                high = mid - 1;
            } else if (right > value) {
                low = mid + 1;
            } else {
                return new int[] {row, mid};
            }
        }
        throw new IllegalStateException("no peak found in the column range");
    }

    private static int rowOfMaximum(int[][] grid, int column) {
        int best = 0;
        for (int row = 1; row < grid.length; row++) {
            if (grid[row][column] > grid[best][column]) {
                best = row;
            }
        }
        return best;
    }

    private static void check(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            throw new IllegalArgumentException("the grid must have at least one cell");
        }
        int cols = grid[0].length;
        for (int[] row : grid) {
            if (row == null || row.length != cols) {
                throw new IllegalArgumentException("every row must be non-null and the same length");
            }
        }
    }
}
