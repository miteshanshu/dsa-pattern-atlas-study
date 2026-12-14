package atlas.atmaxrect;

/**
 * 1139. Largest 1-Bordered Square.
 *
 * <p>A square is a border of four runs, so two passes give the run of ones to the right and downward from every cell,
 * and a side is possible at a corner when all four of its runs reach it.
 */
public final class Q1139 {
    private Q1139() {
    }

    public static int largest1BorderedSquare(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] right = new int[rows][cols + 1];
        int[][] down = new int[rows + 1][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = cols - 1; c >= 0; c--) {
                right[r][c] = grid[r][c] == 0 ? 0 : right[r][c + 1] + 1;
            }
        }
        for (int c = 0; c < cols; c++) {
            for (int r = rows - 1; r >= 0; r--) {
                down[r][c] = grid[r][c] == 0 ? 0 : down[r + 1][c] + 1;
            }
        }
        for (int side = Math.min(rows, cols); side > 0; side--) {
            for (int r = 0; r + side <= rows; r++) {
                for (int c = 0; c + side <= cols; c++) {
                    if (right[r][c] >= side && down[r][c] >= side
                            && right[r + side - 1][c] >= side && down[r][c + side - 1] >= side) {
                        return side * side;
                    }
                }
            }
        }
        return 0;
    }
}
