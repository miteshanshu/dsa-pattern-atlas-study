package atlas.prefix2d;

/** Standalone solution: the side of the largest square whose sum is at most threshold, from a 2D prefix table. */
public final class SquareUnderThreshold {
    public int maxSideLength(int[][] mat, int threshold) {
        int rows = mat.length, cols = mat[0].length;
        long[][] p = new long[rows + 1][cols + 1];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                p[r + 1][c + 1] = mat[r][c] + p[r][c + 1] + p[r + 1][c] - p[r][c];
            }
        }
        for (int side = Math.min(rows, cols); side >= 1; side--) {
            for (int r = 0; r + side <= rows; r++) {
                for (int c = 0; c + side <= cols; c++) {
                    long sum = p[r + side][c + side] - p[r][c + side] - p[r + side][c] + p[r][c];
                    if (sum <= threshold) return side;
                }
            }
        }
        return 0;
    }
}
