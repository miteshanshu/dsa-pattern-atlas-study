import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Shortest Path in a Grid with Obstacles Elimination (LeetCode 1293), standalone: a queue over states
 * that carry the walls still available, keeping for each cell the most walls that reached it.
 */
public final class StateWalk {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private StateWalk() { }

    public static int shortest(int[][] grid, int k) {
        int rows = grid.length;
        int columns = grid[0].length;
        int[][] best = new int[rows][columns];
        for (int[] row : best) Arrays.fill(row, -1);
        Deque<int[]> open = new ArrayDeque<>();
        open.add(new int[] {0, 0, k, 0});
        best[0][0] = k;
        while (!open.isEmpty()) {
            int[] state = open.poll();
            if (state[0] == rows - 1 && state[1] == columns - 1) return state[3];
            for (int[] move : STEPS) {
                int row = state[0] + move[0];
                int column = state[1] + move[1];
                if (row < 0 || row >= rows || column < 0 || column >= columns) continue;
                int left = state[2] - grid[row][column];
                if (left < 0 || left <= best[row][column]) continue;
                best[row][column] = left;
                open.add(new int[] {row, column, left, state[3] + 1});
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(shortest(new int[][] {{0, 0, 0}, {1, 1, 0}, {0, 0, 0}, {0, 1, 1}, {0, 0, 0}}, 1));
    }
}
