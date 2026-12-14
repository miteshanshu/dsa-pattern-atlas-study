package atlas.graphs;

/**
 * 130. Surrounded Regions.
 *
 * <p>A region of O cells is captured when no cell of it lies on the edge of the board, so the
 * regions that survive are exactly the ones the border can reach. The route is to walk out from
 * the border first, marking every O it reaches with a third letter, then to read the board once
 * more: an O that is still O was enclosed and becomes X, and a marked cell is put back to O.
 */
public final class Q130 {
    private static final char OPEN = 'O';
    private static final char WALL = 'X';
    private static final char KEPT = '#';

    private Q130() {
    }

    public static void solve(char[][] board) {
        if (board == null) {
            throw new IllegalArgumentException("the board is required");
        }
        FloodFill.markReachableFromBorder(board, OPEN, KEPT);
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                if (board[row][column] == OPEN) {
                    board[row][column] = WALL;
                } else if (board[row][column] == KEPT) {
                    board[row][column] = OPEN;
                }
            }
        }
    }
}
