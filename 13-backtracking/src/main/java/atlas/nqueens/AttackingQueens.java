package atlas.nqueens;

import java.util.ArrayList;
import java.util.List;

/**
 * Queens That Can Attack the King (LeetCode 1222): a queen attacks the king when they share a row,
 * a column or a diagonal, and no other queen stands between them. Walking out from the king in the
 * eight directions and stopping at the first queen of each direction finds exactly those queens.
 */
public final class AttackingQueens {
    private static final int[][] STEPS = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    private AttackingQueens() { }

    /** The queens that attack the king, found by walking the eight directions from the king. */
    public static List<int[]> queensAttacktheKing(int[][] queens, int[] king) {
        if (queens == null || king == null || king.length != 2) {
            throw new IllegalArgumentException("queens and king must be given");
        }
        boolean[][] taken = new boolean[8][8];
        for (int[] queen : queens) {
            if (queen.length != 2 || !onBoard(queen[0], queen[1])) {
                throw new IllegalArgumentException("every queen must be on the board");
            }
            taken[queen[0]][queen[1]] = true;
        }
        if (!onBoard(king[0], king[1])) {
            throw new IllegalArgumentException("the king must be on the board");
        }
        List<int[]> out = new ArrayList<>();
        for (int[] step : STEPS) {
            int row = king[0] + step[0];
            int column = king[1] + step[1];
            while (onBoard(row, column)) {
                if (taken[row][column]) {
                    out.add(new int[] {row, column});
                    break;
                }
                row += step[0];
                column += step[1];
            }
        }
        return out;
    }

    private static boolean onBoard(int row, int column) {
        return row >= 0 && row < 8 && column >= 0 && column < 8;
    }
}
