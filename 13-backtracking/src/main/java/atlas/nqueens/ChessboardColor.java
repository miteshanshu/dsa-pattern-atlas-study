package atlas.nqueens;

/**
 * Determine Color of a Chessboard Square (LeetCode 1812): a square is white when its file and its
 * rank add to an odd number, because the colours alternate along every row and every column.
 */
public final class ChessboardColor {
    private ChessboardColor() { }

    /** True when the named square is white. */
    public static boolean squareIsWhite(String coordinates) {
        if (coordinates == null || coordinates.length() != 2) {
            throw new IllegalArgumentException("coordinates must be a letter and a digit");
        }
        int file = coordinates.charAt(0) - 'a';
        int rank = coordinates.charAt(1) - '1';
        if (file < 0 || file > 7 || rank < 0 || rank > 7) {
            throw new IllegalArgumentException("coordinates must name a square of the board");
        }
        return (file + rank) % 2 == 1;
    }
}
