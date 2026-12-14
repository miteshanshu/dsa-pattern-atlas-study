package atlas.gridpaths;

/** Builds grids from rows of digits and builds the long thin grids used to test depth. */
public final class GridBuild {
    private GridBuild() { }

    /** Each text is one row of digits, so "0110" is the row 0, 1, 1, 0. */
    public static int[][] of(String... rows) {
        int[][] g = new int[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            g[i] = new int[rows[i].length()];
            for (int j = 0; j < g[i].length; j++) g[i][j] = rows[i].charAt(j) - '0';
        }
        return g;
    }

    /** A grid of land only. */
    public static int[][] full(int rows, int cols) {
        int[][] g = new int[rows][cols];
        for (int[] row : g) java.util.Arrays.fill(row, 1);
        return g;
    }

    /** A grid whose values increase by one along a snake: the first row left to right, the second row right to left, and so on. The longest increasing path is all the cells. */
    public static int[][] snake(int rows, int cols) {
        int[][] g = new int[rows][cols];
        int v = 0;
        for (int i = 0; i < rows; i++) {
            if (i % 2 == 0) for (int j = 0; j < cols; j++) g[i][j] = v++;
            else for (int j = cols - 1; j >= 0; j--) g[i][j] = v++;
        }
        return g;
    }

    /** The grid as rows of digits, for messages. */
    public static String show(int[][] g) {
        StringBuilder sb = new StringBuilder();
        for (int[] row : g) {
            for (int v : row) sb.append(v);
            sb.append('/');
        }
        return sb.toString();
    }
}
