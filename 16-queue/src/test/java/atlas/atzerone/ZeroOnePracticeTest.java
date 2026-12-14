package atlas.atzerone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ZeroOnePracticeTest {

    @Test
    @DisplayName("1368 first sample needs three sign changes")
    void gridSignsFirstSample() {
        int[][] grid = {{1, 1, 1, 1}, {2, 2, 2, 2}, {1, 1, 1, 1}, {2, 2, 2, 2}};
        assertEquals(3, Q1368.minCost(grid));
    }

    @Test
    @DisplayName("1368 second sample already follows its arrows")
    void gridSignsSecondSample() {
        int[][] grid = {{1, 1, 3}, {3, 2, 2}, {1, 1, 4}};
        assertEquals(0, Q1368.minCost(grid));
    }

    @Test
    @DisplayName("1368 third sample needs one change")
    void gridSignsThirdSample() {
        int[][] grid = {{1, 2}, {4, 3}};
        assertEquals(1, Q1368.minCost(grid));
    }

    @Test
    @DisplayName("1368 with a single cell costs nothing")
    void gridSignsSingleCell() {
        assertEquals(0, Q1368.minCost(new int[][] {{1}}));
        assertEquals(1, Q1368.minCost(new int[][] {{1, 1}, {3, 1}}));
    }

    @Test
    @DisplayName("1368 refuses a sign that points nowhere")
    void gridSignsRefuseBadSign() {
        assertThrows(IllegalArgumentException.class, () -> Q1368.minCost(new int[][] {{0, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Q1368.minCost(new int[][] {{5, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Q1368.minCost(new int[][] {{1, 1}, {1}}));
        assertThrows(IllegalArgumentException.class, () -> Q1368.minCost(new int[0][]));
    }

    @Test
    @DisplayName("2290 first sample removes two obstacles")
    void obstacleFirstSample() {
        int[][] grid = {{0, 1, 1}, {1, 1, 0}, {1, 1, 0}};
        assertEquals(2, Q2290.minimumObstacles(grid));
    }

    @Test
    @DisplayName("2290 second sample walks clear the whole way")
    void obstacleSecondSample() {
        int[][] grid = {{0, 1, 0, 0, 0}, {0, 1, 0, 1, 0}, {0, 0, 0, 1, 0}};
        assertEquals(0, Q2290.minimumObstacles(grid));
    }

    @Test
    @DisplayName("2290 on a single empty cell and on a two by two wall")
    void obstacleSmallBoards() {
        assertEquals(0, Q2290.minimumObstacles(new int[][] {{0}}));
        assertEquals(1, Q2290.minimumObstacles(new int[][] {{0, 1}, {1, 0}}));
    }

    @Test
    @DisplayName("2290 refuses a corner that is an obstacle")
    void obstacleRefusesBlockedCorner() {
        assertThrows(IllegalArgumentException.class, () -> Q2290.minimumObstacles(new int[][] {{1, 0}, {0, 0}}));
        assertThrows(IllegalArgumentException.class, () -> Q2290.minimumObstacles(new int[][] {{0, 0}, {0, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Q2290.minimumObstacles(new int[][] {{0, 2}}));
    }
}
