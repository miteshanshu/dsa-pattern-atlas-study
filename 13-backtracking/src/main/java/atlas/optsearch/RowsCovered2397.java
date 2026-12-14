package atlas.optsearch;

/**
 * Problem 2397: choose a fixed number of columns so that as many rows as possible have a one only in chosen columns.
 * Each row is held as a mask of its ones. The walk decides one column at a time, cuts a branch when the columns left
 * cannot fill the choice, and counts the covered rows at every full choice.
 */
public final class RowsCovered2397 {
    private int[] masks;
    private int width;
    private int choose;
    private int best;

    public int maximumRows(int[][] matrix, int numSelect) {
        masks = new int[matrix.length];
        width = matrix[0].length;
        choose = numSelect;
        for (int r = 0; r < matrix.length; r++) {
            int mask = 0;
            for (int c = 0; c < width; c++) {
                if (matrix[r][c] == 1) {
                    mask |= 1 << c;
                }
            }
            masks[r] = mask;
        }
        best = 0;
        walk(0, 0, 0);
        return best;
    }

    private void walk(int column, int chosen, int picked) {
        if (picked == choose) {
            int covered = 0;
            for (int mask : masks) {
                if ((mask & ~chosen) == 0) {
                    covered++;
                }
            }
            best = Math.max(best, covered);
            return;
        }
        if (column == width || picked + (width - column) < choose) {
            return;
        }
        walk(column + 1, chosen | (1 << column), picked + 1);
        walk(column + 1, chosen, picked);
    }
}
