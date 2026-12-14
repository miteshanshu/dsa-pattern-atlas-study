package atlas.knight;

/** LeetCode 999: walk out from the rook in four directions and stop at the first piece met. */
public final class RookCaptures {
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    private RookCaptures() { }

    public static int numRookCaptures(char[][] board) {
        int rookRow = -1;
        int rookCol = -1;
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] == 'R') {
                    rookRow = r;
                    rookCol = c;
                }
            }
        }
        if (rookRow < 0) {
            throw new IllegalArgumentException("the board has no rook");
        }
        int captures = 0;
        for (int[] direction : DIRECTIONS) {
            int r = rookRow + direction[0];
            int c = rookCol + direction[1];
            while (r >= 0 && r < board.length && c >= 0 && c < board[0].length) {
                char square = board[r][c];
                if (square == 'p') {
                    captures++;
                    break;
                }
                if (square == 'B') {
                    break;
                }
                r += direction[0];
                c += direction[1];
            }
        }
        return captures;
    }
}
