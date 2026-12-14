package atlas.peak;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Peak2DPracticeTest {

    private static boolean isPeak(int[][] grid, int[] position) {
        int row = position[0];
        int col = position[1];
        int value = grid[row][col];
        int[][] steps = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int[] step : steps) {
            int r = row + step[0];
            int c = col + step[1];
            if (r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && grid[r][c] >= value) {
                return false;
            }
        }
        return true;
    }

    @Test
    void q1901FirstExample() {
        int[][] grid = {{1, 4}, {3, 2}};
        assertTrue(isPeak(grid, Q1901.findPeakGrid(grid)));
    }

    @Test
    void q1901SecondExample() {
        int[][] grid = {{10, 20, 15}, {21, 30, 14}, {7, 16, 32}};
        assertTrue(isPeak(grid, Q1901.findPeakGrid(grid)));
    }

    @Test
    void q1901SingleCellGrid() {
        int[][] grid = {{4}};
        assertTrue(isPeak(grid, Q1901.findPeakGrid(grid)));
    }

    @Test
    void q74FirstExample() {
        assertTrue(Q74.searchMatrix(new int[][] {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}}, 3));
    }

    @Test
    void q74SecondExample() {
        assertFalse(Q74.searchMatrix(new int[][] {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}}, 13));
    }

    @Test
    void q74SingleRow() {
        assertTrue(Q74.searchMatrix(new int[][] {{1, 3, 5}}, 5));
        assertFalse(Q74.searchMatrix(new int[][] {{1, 3, 5}}, 0));
    }

    @Test
    void q74AcrossTheRowBoundary() {
        assertTrue(Q74.searchMatrix(new int[][] {{1}, {4}, {9}}, 4));
        assertFalse(Q74.searchMatrix(new int[][] {{1}, {4}, {9}}, 5));
    }
}
