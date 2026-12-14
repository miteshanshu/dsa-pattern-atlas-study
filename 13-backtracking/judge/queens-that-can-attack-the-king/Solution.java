import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        boolean[][] taken = new boolean[8][8];
        for (int[] queen : queens) {
            taken[queen[0]][queen[1]] = true;
        }
        List<List<Integer>> out = new ArrayList<>();
        for (int[] step : STEPS) {
            int row = king[0] + step[0];
            int column = king[1] + step[1];
            while (row >= 0 && row < 8 && column >= 0 && column < 8) {
                if (taken[row][column]) {
                    List<Integer> square = new ArrayList<>(2);
                    square.add(row);
                    square.add(column);
                    out.add(square);
                    break;
                }
                row += step[0];
                column += step[1];
            }
        }
        return out;
    }
}
