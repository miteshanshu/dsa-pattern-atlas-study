package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MultiSourceBfsTest {

    @Test
    void lessonBoardRotsInFourMinutes() {
        int[][] grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        assertEquals(4, MultiSourceBfs.minutesToRot(grid));
        assertArrayEquals(new int[] {2, 2, 2}, grid[0]);
        assertArrayEquals(new int[] {2, 2, 0}, grid[1]);
        assertArrayEquals(new int[] {0, 2, 2}, grid[2]);
    }

    @Test
    void nothingToRotAnswersZero() {
        assertEquals(0, MultiSourceBfs.minutesToRot(new int[][] {{0, 2}}));
        assertEquals(0, MultiSourceBfs.minutesToRot(new int[][] {{2, 0}, {0, 0}}));
    }

    @Test
    void noSourceLeavesTheFreshCellsUnreachable() {
        assertEquals(-1, MultiSourceBfs.minutesToRot(new int[][] {{1, 1}, {1, 1}}));
        assertEquals(-1, MultiSourceBfs.minutesToRot(new int[][] {{1, 0, 1}}));
    }

    @Test
    void oneRowSpreadsOneStepPerMinute() {
        assertEquals(3, MultiSourceBfs.minutesToRot(new int[][] {{2, 1, 1, 1}}));
        assertEquals(1, MultiSourceBfs.minutesToRot(new int[][] {{1, 2, 1}}));
    }

    @Test
    void refusesNullEmptyRaggedAndForeignValues() {
        assertThrows(IllegalArgumentException.class, () -> MultiSourceBfs.minutesToRot(null));
        assertThrows(IllegalArgumentException.class, () -> MultiSourceBfs.minutesToRot(new int[0][0]));
        assertThrows(IllegalArgumentException.class,
                () -> MultiSourceBfs.minutesToRot(new int[][] {{2, 1}, {1}}));
        assertThrows(IllegalArgumentException.class,
                () -> MultiSourceBfs.minutesToRot(new int[][] {{2, 3}}));
        assertThrows(IllegalArgumentException.class,
                () -> MultiSourceBfs.minutesToRot(new int[][] {{2, -1}}));
    }

    @Test
    void zerosAreTheirOwnDistance() {
        assertArrayEquals(new int[][] {{0, 1, 0}}, MultiSourceBfs.nearestZeroDistance(new int[][] {{0, 1, 0}}));
        assertArrayEquals(new int[][] {{0, 0}, {0, 0}}, MultiSourceBfs.nearestZeroDistance(new int[][] {{0, 0}, {0, 0}}));
    }

    @Test
    void theFarCornerIsTwoStepsFromTheNearestZero() {
        int[][] distance = MultiSourceBfs.nearestZeroDistance(new int[][] {{0, 0, 0}, {0, 1, 0}, {1, 1, 1}});
        assertArrayEquals(new int[] {0, 0, 0}, distance[0]);
        assertArrayEquals(new int[] {0, 1, 0}, distance[1]);
        assertArrayEquals(new int[] {1, 2, 1}, distance[2]);
    }

    @Test
    void aGridWithoutAZeroLeavesEveryCellAtMinusOne() {
        assertArrayEquals(new int[][] {{-1, -1}, {-1, -1}},
                MultiSourceBfs.nearestZeroDistance(new int[][] {{1, 1}, {1, 1}}));
        assertThrows(IllegalArgumentException.class,
                () -> MultiSourceBfs.nearestZeroDistance(new int[][] {{2, 1}}));
    }
}
