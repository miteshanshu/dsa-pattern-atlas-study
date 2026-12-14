package atlas.knight;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 2056: every piece picks a direction and a number of squares, all pieces travel at once, and no two
 * may share a square at any second. Each piece's choices are listed, then one choice per piece is tried with
 * a collision check that walks the seconds.
 */
public final class MoveCombinations {
    private static final int[][] ROOK = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private static final int[][] BISHOP = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
    private static final int[][] QUEEN = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    private MoveCombinations() { }

    public static int countCombinations(String[] pieces, int[][] positions) {
        List<List<int[]>> choices = new ArrayList<>();
        for (int i = 0; i < pieces.length; i++) {
            choices.add(choicesFor(pieces[i], positions[i]));
        }
        int[] taken = new int[pieces.length];
        int[] chosen = new int[pieces.length];
        return place(choices, positions, 0, chosen, taken);
    }

    private static List<int[]> choicesFor(String piece, int[] start) {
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

    private static int place(List<List<int[]>> choices, int[][] positions, int piece, int[] chosen, int[] taken) {
        if (piece == choices.size()) {
            return 1;
        }
        int total = 0;
        List<int[]> options = choices.get(piece);
        for (int option = 0; option < options.size(); option++) {
            chosen[piece] = option;
            boolean clear = true;
            for (int other = 0; other < piece; other++) {
                if (collides(positions[piece], options.get(option), positions[other], choices.get(other).get(chosen[other]))) {
                    clear = false;
                    break;
                }
            }
            if (clear) {
                total += place(choices, positions, piece + 1, chosen, taken);
            }
        }
        return total;
    }

    private static boolean collides(int[] startA, int[] moveA, int[] startB, int[] moveB) {
        int longest = Math.max(moveA[2], moveB[2]);
        for (int second = 0; second <= longest; second++) {
            int[] a = at(startA, moveA, second);
            int[] b = at(startB, moveB, second);
            if (a[0] == b[0] && a[1] == b[1]) {
                return true;
            }
        }
        return false;
    }

    private static int[] at(int[] start, int[] move, int second) {
        int travelled = Math.min(second, move[2]);
        return new int[] {start[0] + move[0] * travelled, start[1] + move[1] * travelled};
    }
}
