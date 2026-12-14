package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GridBfsTest {

    @Test
    void lessonGridAnswersFourCells() {
        assertEquals(4, GridBfs.shortestPath(new int[][] {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}}));
    }

    @Test
    void aSingleOpenCellIsOneCell() {
        assertEquals(1, GridBfs.shortestPath(new int[][] {{0}}));
        assertEquals(-1, GridBfs.shortestPath(new int[][] {{1}}));
    }

    @Test
    void aBlockedStartOrEndAnswersMinusOne() {
        assertEquals(-1, GridBfs.shortestPath(new int[][] {{1, 0}, {0, 0}}));
        assertEquals(-1, GridBfs.shortestPath(new int[][] {{0, 0}, {0, 1}}));
    }

    @Test
    void theDiagonalIsOneStepBecauseEightWaysAreAllowed() {
        assertEquals(2, GridBfs.shortestPath(new int[][] {{0, 1}, {1, 0}}));
        assertEquals(3, GridBfs.shortestPath(new int[][] {{0, 0, 1}, {1, 0, 1}, {1, 1, 0}}));
    }

    @Test
    void aWallWithNoGapAnswersMinusOne() {
        assertEquals(-1, GridBfs.shortestPath(new int[][] {{0, 1, 0}, {0, 1, 0}, {0, 1, 0}}));
    }

    @Test
    void distancesStartAtZeroAndLeaveUnreachedCellsAtMinusOne() {
        int[][] distance = GridBfs.distances(new int[][] {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}});
        assertArrayEquals(new int[] {0, 1, 2}, distance[0]);
        assertArrayEquals(new int[] {-1, -1, 2}, distance[1]);
        assertArrayEquals(new int[] {-1, -1, 3}, distance[2]);
    }

    @Test
    void distancesOnABlockedStartAreAllMinusOne() {
        assertArrayEquals(new int[][] {{-1, -1}, {-1, -1}},
                GridBfs.distances(new int[][] {{1, 0}, {0, 0}}));
    }

    @Test
    void refusesNullEmptyRaggedAndForeignValues() {
        assertThrows(IllegalArgumentException.class, () -> GridBfs.shortestPath(null));
        assertThrows(IllegalArgumentException.class, () -> GridBfs.shortestPath(new int[0][0]));
        assertThrows(IllegalArgumentException.class, () -> GridBfs.shortestPath(new int[][] {{0, 0}, {0}}));
        assertThrows(IllegalArgumentException.class, () -> GridBfs.shortestPath(new int[][] {{0, 2}}));
        assertThrows(IllegalArgumentException.class, () -> GridBfs.distances(new int[][] {{-1}}));
    }
}
