/**
 * Available Captures for Rook (LeetCode 999), standalone: find the rook, then walk out in four directions and
 * stop at the first piece met, counting a pawn and stopping on a bishop.
 */
public final class RookWalk {
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    private RookWalk() { }

    public static int numRookCaptures(char[][] board) {
        int rookRow = -1;
        int rookCol = -1;
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (board[r][c] == 'R') {
                    rookRow = r;
                    rookCol = c;
                }
            }
        }
        if (rookRow < 0) {
            return -1;
        }
        int captures = 0;
        for (int[] direction : DIRECTIONS) {
            int r = rookRow + direction[0];
            int c = rookCol + direction[1];
            while (r >= 0 && r < 8 && c >= 0 && c < 8) {
                if (board[r][c] == 'p') {
                    captures++;
                    break;
                }
                if (board[r][c] == 'B') {
                    break;
                }
                r += direction[0];
                c += direction[1];
            }
        }
        return captures;
    }
}
