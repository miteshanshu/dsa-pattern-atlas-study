/**
 * Check Knight Tour Configuration (LeetCode 2596), standalone: read the move number of every cell, then walk
 * the moves in order and test each step against the knight's eight moves.
 */
public final class TourValidator {
    private TourValidator() { }

    public static boolean checkValidGrid(int[][] grid) {
        int size = grid.length;
        int[] rowOf = new int[size * size];
        int[] colOf = new int[size * size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int move = grid[r][c];
                if (move < 0 || move >= size * size || rowOf[move] != 0 || colOf[move] != 0) {
                    return false;
                }
                rowOf[move] = r + 1;
                colOf[move] = c + 1;
            }
        }
        if (rowOf[0] != 1 || colOf[0] != 1) {
            return false;
        }
        for (int move = 1; move < size * size; move++) {
            int dr = Math.abs(rowOf[move] - rowOf[move - 1]);
            int dc = Math.abs(colOf[move] - colOf[move - 1]);
            if (!((dr == 2 && dc == 1) || (dr == 1 && dc == 2))) {
                return false;
            }
        }
        return true;
    }
}
