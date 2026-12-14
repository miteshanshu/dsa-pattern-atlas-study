package atlas.ksm;

import java.util.ArrayDeque;
import java.util.List;

/** Maximum safeness factor: distance to the nearest thief, then a search on the factor with a walk. */
public final class Q2812 {

    private Q2812() {
    }

    public static int maximumSafenessFactor(List<List<Integer>> grid) {
        int n = grid.size();
        int[][] distance = distances(grid, n);
        int low = 0;
        int high = Math.min(distance[0][0], distance[n - 1][n - 1]);
        while (low < high) {
            int mid = low + (high - low + 1) / 2;
            if (reaches(distance, n, mid)) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }

    /** The manhattan distance from every cell to the nearest thief. */
    static int[][] distances(List<List<Integer>> grid, int n) {
        int[][] distance = new int[n][n];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid.get(r).get(c) == 1) {
                    distance[r][c] = 0;
                    queue.add(new int[] {r, c});
                } else {
                    distance[r][c] = -1;
                }
            }
        }
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] step : steps) {
                int r = cell[0] + step[0];
                int c = cell[1] + step[1];
                if (r >= 0 && r < n && c >= 0 && c < n && distance[r][c] == -1) {
                    distance[r][c] = distance[cell[0]][cell[1]] + 1;
                    queue.add(new int[] {r, c});
                }
            }
        }
        return distance;
    }

    /** Whether the far corner is reachable through cells whose distance is at least the factor. */
    static boolean reaches(int[][] distance, int n, int factor) {
        if (distance[0][0] < factor || distance[n - 1][n - 1] < factor) {
            return false;
        }
        boolean[][] seen = new boolean[n][n];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0});
        seen[0][0] = true;
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            if (cell[0] == n - 1 && cell[1] == n - 1) {
                return true;
            }
            for (int[] step : steps) {
                int r = cell[0] + step[0];
                int c = cell[1] + step[1];
                if (r >= 0 && r < n && c >= 0 && c < n && !seen[r][c] && distance[r][c] >= factor) {
                    seen[r][c] = true;
                    queue.add(new int[] {r, c});
                }
            }
        }
        return false;
    }
}
