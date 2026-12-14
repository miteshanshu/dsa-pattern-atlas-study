package atlas.wordgrid;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class WordSearchPracticeTest {
    @Test
    void imageSmootherOfficialCases() {
        assertArrayEquals(new int[][] {{0, 0, 0}, {0, 0, 0}, {0, 0, 0}},
                ImageSmoother.imageSmoother(new int[][] {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}}));
        assertArrayEquals(new int[][] {{137, 141, 137}, {141, 138, 141}, {137, 141, 137}},
                ImageSmoother.imageSmoother(new int[][] {{100, 200, 100}, {200, 50, 200}, {100, 200, 100}}));
        assertThrows(IllegalArgumentException.class, () -> ImageSmoother.imageSmoother(null));
    }

    @Test
    void imageSmootherAgreesWithACount() {
        Random random = new Random(4081);
        for (int round = 0; round < 100; round++) {
            int rows = 1 + random.nextInt(4);
            int columns = 1 + random.nextInt(4);
            int[][] img = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    img[row][column] = random.nextInt(256);
                }
            }
            assertArrayEquals(slowSmooth(img), ImageSmoother.imageSmoother(img), java.util.Arrays.deepToString(img));
        }
    }

    private static int[][] slowSmooth(int[][] img) {
        int[][] out = new int[img.length][img[0].length];
        for (int row = 0; row < img.length; row++) {
            for (int column = 0; column < img[row].length; column++) {
                int sum = 0;
                int count = 0;
                for (int other = 0; other < img.length; other++) {
                    for (int cell = 0; cell < img[other].length; cell++) {
                        if (Math.abs(other - row) <= 1 && Math.abs(cell - column) <= 1) {
                            sum += img[other][cell];
                            count++;
                        }
                    }
                }
                out[row][column] = sum / count;
            }
        }
        return out;
    }

    @Test
    void pacificAtlanticOfficialCases() {
        List<List<Integer>> big = PacificAtlantic.pacificAtlantic(
                new int[][] {{1, 2, 2, 3, 5}, {3, 2, 3, 4, 4}, {2, 4, 5, 3, 1}, {6, 7, 1, 4, 5}, {5, 1, 1, 2, 4}});
        assertEquals(List.of(List.of(0, 4), List.of(1, 3), List.of(1, 4), List.of(2, 2), List.of(3, 0), List.of(3, 1), List.of(4, 0)), big);
        assertEquals(List.of(List.of(0, 0)), PacificAtlantic.pacificAtlantic(new int[][] {{1}}));
        assertThrows(IllegalArgumentException.class, () -> PacificAtlantic.pacificAtlantic(null));
    }

    @Test
    void pacificAtlanticAgreesWithACellByCellFlow() {
        Random random = new Random(4082);
        for (int round = 0; round < 60; round++) {
            int rows = 1 + random.nextInt(3);
            int columns = 1 + random.nextInt(3);
            int[][] heights = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    heights[row][column] = random.nextInt(4);
                }
            }
            assertEquals(slowFlow(heights), PacificAtlantic.pacificAtlantic(heights), java.util.Arrays.deepToString(heights));
        }
    }

    private static List<List<Integer>> slowFlow(int[][] heights) {
        List<List<Integer>> out = new java.util.ArrayList<>();
        for (int row = 0; row < heights.length; row++) {
            for (int column = 0; column < heights[row].length; column++) {
                if (reaches(heights, row, column, true) && reaches(heights, row, column, false)) {
                    out.add(List.of(row, column));
                }
            }
        }
        return out;
    }

    private static boolean reaches(int[][] heights, int row, int column, boolean pacific) {
        boolean[][] seen = new boolean[heights.length][heights[0].length];
        java.util.Deque<int[]> open = new java.util.ArrayDeque<>();
        open.add(new int[] {row, column});
        seen[row][column] = true;
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!open.isEmpty()) {
            int[] cell = open.poll();
            if (pacific && (cell[0] == 0 || cell[1] == 0)) {
                return true;
            }
            if (!pacific && (cell[0] == heights.length - 1 || cell[1] == heights[0].length - 1)) {
                return true;
            }
            for (int[] step : steps) {
                int nextRow = cell[0] + step[0];
                int nextColumn = cell[1] + step[1];
                if (nextRow < 0 || nextRow >= heights.length || nextColumn < 0 || nextColumn >= heights[0].length) {
                    continue;
                }
                if (seen[nextRow][nextColumn] || heights[nextRow][nextColumn] > heights[cell[0]][cell[1]]) {
                    continue;
                }
                seen[nextRow][nextColumn] = true;
                open.add(new int[] {nextRow, nextColumn});
            }
        }
        return false;
    }

    @Test
    void obstacleEliminationOfficialCases() {
        assertEquals(6, ObstacleElimination.shortestPath(
                new int[][] {{0, 0, 0}, {1, 1, 0}, {0, 0, 0}, {0, 1, 1}, {0, 0, 0}}, 1));
        assertEquals(-1, ObstacleElimination.shortestPath(new int[][] {{0, 1, 1}, {1, 1, 1}, {1, 0, 0}}, 1));
        assertEquals(0, ObstacleElimination.shortestPath(new int[][] {{0}}, 1));
        assertThrows(IllegalArgumentException.class, () -> ObstacleElimination.shortestPath(null, 1));
    }

    @Test
    void obstacleEliminationAgreesWithAStateSearch() {
        Random random = new Random(4083);
        for (int round = 0; round < 40; round++) {
            int rows = 1 + random.nextInt(3);
            int columns = 1 + random.nextInt(3);
            int[][] grid = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    grid[row][column] = (row == 0 && column == 0) || (row == rows - 1 && column == columns - 1)
                            ? 0 : random.nextInt(2);
                }
            }
            int k = random.nextInt(3);
            assertEquals(slowStates(grid, k), ObstacleElimination.shortestPath(grid, k),
                    java.util.Arrays.deepToString(grid) + " k=" + k);
        }
    }

    private static int slowStates(int[][] grid, int k) {
        java.util.Map<String, Integer> best = new java.util.HashMap<>();
        java.util.ArrayDeque<int[]> open = new java.util.ArrayDeque<>();
        open.add(new int[] {0, 0, k, 0});
        best.put("0,0," + k, 0);
        int answer = -1;
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!open.isEmpty()) {
            int[] state = open.poll();
            if (state[0] == grid.length - 1 && state[1] == grid[0].length - 1) {
                answer = state[3];
                break;
            }
            for (int[] step : steps) {
                int row = state[0] + step[0];
                int column = state[1] + step[1];
                if (row < 0 || row >= grid.length || column < 0 || column >= grid[0].length) {
                    continue;
                }
                int left = state[2] - grid[row][column];
                if (left < 0) {
                    continue;
                }
                String key = row + "," + column + "," + left;
                Integer seen = best.get(key);
                if (seen != null && seen <= state[3] + 1) {
                    continue;
                }
                best.put(key, state[3] + 1);
                open.add(new int[] {row, column, left, state[3] + 1});
            }
        }
        return answer;
    }
}
