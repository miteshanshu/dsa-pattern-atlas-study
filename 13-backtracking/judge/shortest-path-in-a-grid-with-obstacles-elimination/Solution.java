import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int shortestPath(int[][] grid, int k) {
        int rows = grid.length;
        int columns = grid[0].length;
        int[][] best = new int[rows][columns];
        for (int[] row : best) {
            java.util.Arrays.fill(row, -1);
        }
        Deque<int[]> open = new ArrayDeque<>();
        open.add(new int[] {0, 0, k, 0});
        best[0][0] = k;
        while (!open.isEmpty()) {
            int[] state = open.poll();
            if (state[0] == rows - 1 && state[1] == columns - 1) {
                return state[3];
            }
            for (int[] move : STEPS) {
                int row = state[0] + move[0];
                int column = state[1] + move[1];
                if (row < 0 || row >= rows || column < 0 || column >= columns) {
                    continue;
                }
                int left = state[2] - grid[row][column];
                if (left < 0 || left <= best[row][column]) {
                    continue;
                }
                best[row][column] = left;
                open.add(new int[] {row, column, left, state[3] + 1});
            }
        }
        return -1;
    }
}
