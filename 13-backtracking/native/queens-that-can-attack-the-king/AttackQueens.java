import java.util.ArrayList;
import java.util.List;

/** Queens That Can Attack the King (LeetCode 1222), standalone: the nearest queen in each direction. */
public final class AttackQueens {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    public static List<int[]> attacking(int[][] queens, int[] king) {
        boolean[][] taken = new boolean[8][8];
        for (int[] queen : queens) taken[queen[0]][queen[1]] = true;
        List<int[]> out = new ArrayList<>();
        for (int[] step : STEPS) {
            int row = king[0] + step[0];
            int column = king[1] + step[1];
            while (row >= 0 && row < 8 && column >= 0 && column < 8) {
                if (taken[row][column]) { out.add(new int[] {row, column}); break; }
                row += step[0];
                column += step[1];
            }
        }
        return out;
    }

    public static void main(String[] args) {
        List<int[]> found = attacking(new int[][] {{0, 1}, {1, 0}, {4, 0}, {0, 4}, {3, 3}, {2, 4}}, new int[] {0, 0});
        System.out.println("king 0,0 -> " + found.size());
    }
}
