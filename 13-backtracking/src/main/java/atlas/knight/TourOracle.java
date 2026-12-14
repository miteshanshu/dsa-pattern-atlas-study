package atlas.knight;

/** Plain backtracking with no move ordering: the reference the ordered walk is checked against. */
public final class TourOracle {
    private static final int[][] MOVES = {{2, 1}, {1, 2}, {-1, 2}, {-2, 1}, {-2, -1}, {-1, -2}, {1, -2}, {2, -1}};

    private TourOracle() { }

    public static boolean exists(int size, int startRow, int startCol) {
        boolean[][] seen = new boolean[size][size];
        seen[startRow][startCol] = true;
        return walk(size, seen, 1, startRow, startCol);
    }

    public static int countTours(int size, int startRow, int startCol, int limit) {
        boolean[][] seen = new boolean[size][size];
        seen[startRow][startCol] = true;
        int[] found = new int[1];
        count(size, seen, 1, startRow, startCol, limit, found);
        return found[0];
    }

    private static boolean walk(int size, boolean[][] seen, int visited, int row, int col) {
        if (visited == size * size) {
            return true;
        }
        for (int[] move : MOVES) {
            int r = row + move[0];
            int c = col + move[1];
            if (r < 0 || r >= size || c < 0 || c >= size || seen[r][c]) {
                continue;
            }
            seen[r][c] = true;
            if (walk(size, seen, visited + 1, r, c)) {
                return true;
            }
            seen[r][c] = false;
        }
        return false;
    }

    private static void count(int size, boolean[][] seen, int visited, int row, int col, int limit, int[] found) {
        if (visited == size * size) {
            found[0]++;
            return;
        }
        for (int[] move : MOVES) {
            if (found[0] >= limit) {
                return;
            }
            int r = row + move[0];
            int c = col + move[1];
            if (r < 0 || r >= size || c < 0 || c >= size || seen[r][c]) {
                continue;
            }
            seen[r][c] = true;
            count(size, seen, visited + 1, r, c, limit, found);
            seen[r][c] = false;
        }
    }
}
