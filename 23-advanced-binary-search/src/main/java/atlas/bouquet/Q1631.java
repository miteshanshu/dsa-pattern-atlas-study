package atlas.bouquet;

import java.util.ArrayDeque;

/** 1631. Path With Minimum Effort. */
public final class Q1631 {

    private Q1631() {
    }

    public static int minimumEffortPath(int[][] heights) {
        if (heights == null || heights.length == 0 || heights[0].length == 0) {
            return 0;
        }
        int high = 0;
        for (int[] row : heights) {
            for (int value : row) {
                if (value > high) {
                    high = value;
                }
            }
        }
        int low = 0;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (reachable(heights, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    static boolean reachable(int[][] heights, int limit) {
        int rows = heights.length;
        int cols = heights[0].length;
        boolean[][] seen = new boolean[rows][cols];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0});
        seen[0][0] = true;
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            if (cell[0] == rows - 1 && cell[1] == cols - 1) {
                return true;
            }
            for (int[] step : steps) {
                int r = cell[0] + step[0];
                int c = cell[1] + step[1];
                if (r < 0 || r >= rows || c < 0 || c >= cols || seen[r][c]) {
                    continue;
                }
                if (Math.abs(heights[r][c] - heights[cell[0]][cell[1]]) > limit) {
                    continue;
                }
                seen[r][c] = true;
                queue.add(new int[] {r, c});
            }
        }
        return false;
    }
}
