import java.util.ArrayList;
import java.util.List;

/**
 * Number of Valid Move Combinations On Chessboard (LeetCode 2056), standalone: list every way each piece can
 * travel, then try one way per piece and reject a combination whose pieces share a square at any second.
 */
public final class MoveCombinationCount {
    private static final int[][] ROOK = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private static final int[][] BISHOP = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
    private static final int[][] QUEEN = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    private MoveCombinationCount() { }

    public static int countCombinations(String[] pieces, int[][] positions) {
        List<List<int[]>> ways = new ArrayList<>();
        for (int i = 0; i < pieces.length; i++) {
            ways.add(travels(pieces[i], positions[i]));
        }
        int[] chosen = new int[pieces.length];
        return count(ways, positions, 0, chosen);
    }

    private static List<int[]> travels(String piece, int[] start) {
        int[][] directions = piece.equals("rook") ? ROOK : piece.equals("bishop") ? BISHOP : QUEEN;
        List<int[]> out = new ArrayList<>();
        out.add(new int[] {0, 0, 0});
        for (int[] direction : directions) {
            int row = start[0];
            int col = start[1];
            int steps = 0;
            while (true) {
                row += direction[0];
                col += direction[1];
                if (row < 1 || row > 8 || col < 1 || col > 8) {
                    break;
                }
                steps++;
                out.add(new int[] {direction[0], direction[1], steps});
            }
        }
        return out;
    }

    private static int count(List<List<int[]>> ways, int[][] positions, int piece, int[] chosen) {
        if (piece == ways.size()) {
            return 1;
        }
        int total = 0;
        List<int[]> options = ways.get(piece);
        for (int option = 0; option < options.size(); option++) {
            chosen[piece] = option;
            boolean clear = true;
            for (int other = 0; other < piece; other++) {
                if (meets(positions[piece], options.get(option), positions[other], ways.get(other).get(chosen[other]))) {
                    clear = false;
                    break;
                }
            }
            if (clear) {
                total += count(ways, positions, piece + 1, chosen);
            }
        }
        return total;
    }

    private static boolean meets(int[] startA, int[] moveA, int[] startB, int[] moveB) {
        int longest = Math.max(moveA[2], moveB[2]);
        for (int second = 0; second <= longest; second++) {
            int travelledA = Math.min(second, moveA[2]);
            int travelledB = Math.min(second, moveB[2]);
            if (startA[0] + moveA[0] * travelledA == startB[0] + moveB[0] * travelledB
                    && startA[1] + moveA[1] * travelledA == startB[1] + moveB[1] * travelledB) {
                return true;
            }
        }
        return false;
    }
}
