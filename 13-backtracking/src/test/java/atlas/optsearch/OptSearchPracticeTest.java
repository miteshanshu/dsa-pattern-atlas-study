package atlas.optsearch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class OptSearchPracticeTest {
    @Test
    void theTargetProblemMatchesItsOfficialCases() {
        TargetDiff1981 diff = new TargetDiff1981();
        assertEquals(0, diff.minimizeTheDifference(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, 13));
        assertEquals(94, diff.minimizeTheDifference(new int[][]{{1}, {2}, {3}}, 100));
        assertEquals(1, diff.minimizeTheDifference(new int[][]{{1, 2, 9, 8, 7}}, 6));
    }

    @Test
    void theTargetProblemAgreesWithEveryChoice() {
        Random random = new Random(4085);
        for (int round = 0; round < 120; round++) {
            int rows = 1 + random.nextInt(3);
            int[][] mat = new int[rows][];
            for (int r = 0; r < rows; r++) {
                int width = 1 + random.nextInt(3);
                mat[r] = new int[width];
                for (int c = 0; c < width; c++) {
                    mat[r][c] = 1 + random.nextInt(9);
                }
            }
            int target = 1 + random.nextInt(30);
            assertEquals(referenceDiff(mat, target), new TargetDiff1981().minimizeTheDifference(mat, target));
        }
    }

    @Test
    void theTargetProblemHandlesOneRow() {
        assertEquals(2, new TargetDiff1981().minimizeTheDifference(new int[][]{{5, 9}}, 7));
        assertEquals(0, new TargetDiff1981().minimizeTheDifference(new int[][]{{4}}, 4));
    }

    @Test
    void theColumnProblemMatchesItsOfficialCases() {
        RowsCovered2397 rows = new RowsCovered2397();
        assertEquals(3, rows.maximumRows(new int[][]{{0, 0, 0}, {1, 0, 1}, {0, 1, 1}, {0, 0, 1}}, 2));
        assertEquals(2, rows.maximumRows(new int[][]{{1}, {0}}, 1));
    }

    @Test
    void theColumnProblemAgreesWithEveryChoice() {
        Random random = new Random(4086);
        for (int round = 0; round < 120; round++) {
            int height = 1 + random.nextInt(4);
            int width = 1 + random.nextInt(4);
            int[][] matrix = new int[height][width];
            for (int r = 0; r < height; r++) {
                for (int c = 0; c < width; c++) {
                    matrix[r][c] = random.nextBoolean() ? 1 : 0;
                }
            }
            int choose = 1 + random.nextInt(width);
            assertEquals(referenceRows(matrix, choose), new RowsCovered2397().maximumRows(matrix, choose));
        }
    }

    @Test
    void theColumnProblemHandlesEveryColumn() {
        assertEquals(3, new RowsCovered2397().maximumRows(new int[][]{{1, 1}, {0, 1}, {1, 0}}, 2));
    }

    @Test
    void thePathProblemMatchesItsOfficialCases() {
        PathQuality2065 path = new PathQuality2065();
        assertEquals(75, path.maximalPathQuality(new int[]{0, 32, 10, 43}, new int[][]{{0, 1, 10}, {1, 2, 15}, {0, 3, 10}}, 49));
        assertEquals(25, path.maximalPathQuality(new int[]{5, 10, 15, 20}, new int[][]{{0, 1, 10}, {1, 2, 10}, {0, 3, 10}}, 30));
        assertEquals(7, path.maximalPathQuality(new int[]{1, 2, 3, 4}, new int[][]{{0, 1, 10}, {1, 2, 11}, {2, 3, 12}, {1, 3, 13}}, 50));
    }

    @Test
    void thePathProblemHandlesOneNodeAndAnEmptyGraph() {
        assertEquals(5, new PathQuality2065().maximalPathQuality(new int[]{5}, new int[0][], 10));
        assertEquals(0, new PathQuality2065().maximalPathQuality(new int[]{0}, new int[0][], 0));
    }

    @Test
    void thePathProblemAgreesWithAWalkThatDoesNotPrune() {
        Random random = new Random(4087);
        for (int round = 0; round < 100; round++) {
            int n = 2 + random.nextInt(4);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                values[i] = random.nextInt(10);
            }
            java.util.List<int[]> edges = new java.util.ArrayList<>();
            for (int u = 0; u < n; u++) {
                for (int v = u + 1; v < n; v++) {
                    if (random.nextInt(3) == 0) {
                        edges.add(new int[]{u, v, 1 + random.nextInt(6)});
                    }
                }
            }
            int[][] edgeArray = edges.toArray(new int[0][]);
            int budget = 1 + random.nextInt(20);
            assertEquals(referencePath(values, edgeArray, budget), new PathQuality2065().maximalPathQuality(values, edgeArray, budget));
        }
    }

    private static int referenceDiff(int[][] mat, int target) {
        int[] best = {Integer.MAX_VALUE};
        walkRows(mat, 0, 0, target, best);
        return best[0];
    }

    private static void walkRows(int[][] mat, int row, int sum, int target, int[] best) {
        if (row == mat.length) {
            best[0] = Math.min(best[0], Math.abs(sum - target));
            return;
        }
        for (int value : mat[row]) {
            walkRows(mat, row + 1, sum + value, target, best);
        }
    }

    private static int referenceRows(int[][] matrix, int choose) {
        int width = matrix[0].length;
        int best = 0;
        for (int mask = 0; mask < (1 << width); mask++) {
            if (Integer.bitCount(mask) != choose) {
                continue;
            }
            int covered = 0;
            for (int[] row : matrix) {
                boolean fits = true;
                for (int c = 0; c < width; c++) {
                    if (row[c] == 1 && (mask & (1 << c)) == 0) {
                        fits = false;
                        break;
                    }
                }
                if (fits) {
                    covered++;
                }
            }
            best = Math.max(best, covered);
        }
        return best;
    }

    private static int referencePath(int[] values, int[][] edges, int budget) {
        int n = values.length;
        java.util.List<int[]>[] graph = new java.util.List[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new java.util.ArrayList<>();
        }
        for (int[] edge : edges) {
            graph[edge[0]].add(new int[]{edge[1], edge[2]});
            graph[edge[1]].add(new int[]{edge[0], edge[2]});
        }
        int[] visits = new int[n];
        visits[0] = 1;
        return slowPath(graph, values, visits, 0, 0, values[0], budget, 0);
    }

    private static int slowPath(java.util.List<int[]>[] graph, int[] values, int[] visits, int node, int time, int quality, int budget, int best) {
        if (node == 0) {
            best = Math.max(best, quality);
        }
        for (int[] next : graph[node]) {
            if (time + next[1] > budget) {
                continue;
            }
            visits[next[0]]++;
            int add = visits[next[0]] == 1 ? values[next[0]] : 0;
            best = slowPath(graph, values, visits, next[0], time + next[1], quality + add, budget, best);
            visits[next[0]]--;
        }
        return best;
    }
}
