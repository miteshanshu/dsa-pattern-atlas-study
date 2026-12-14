package atlas.peak;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Peak2DTest {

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
    void findsAPeakInATwoByTwo() {
        int[][] grid = {{1, 2}, {3, 4}};
        assertTrue(isPeak(grid, Peak2D.findPeak(grid)));
    }

    @Test
    void findsTheOnlyCellOfASingleCellGrid() {
        assertArrayEquals(new int[] {0, 0}, Peak2D.findPeak(new int[][] {{7}}));
    }

    @Test
    void findsAPeakInASingleRow() {
        int[][] grid = {{5, 1, 2}};
        assertTrue(isPeak(grid, Peak2D.findPeak(grid)));
    }

    @Test
    void findsAPeakInASingleColumn() {
        int[][] grid = {{1}, {9}, {2}};
        assertTrue(isPeak(grid, Peak2D.findPeak(grid)));
    }

    @Test
    void refusesAnEmptyGrid() {
        assertThrows(IllegalArgumentException.class, () -> Peak2D.findPeak(new int[0][0]));
        assertThrows(IllegalArgumentException.class, () -> Peak2D.findPeak(new int[][] {{1}, {2, 3}}));
    }
}
