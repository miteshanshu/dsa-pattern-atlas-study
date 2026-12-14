package atlas.atmulti;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MultiPracticeTest {

    @Test
    void q1162OfficialExamples() {
        assertEquals(2, Q1162.maxDistance(new int[][] {{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}));
        assertEquals(4, Q1162.maxDistance(new int[][] {{1, 0, 0}, {0, 0, 0}, {0, 0, 0}}));
    }

    @Test
    void q1162AllLandAndAllWaterAnswerMinusOne() {
        assertEquals(-1, Q1162.maxDistance(new int[][] {{1, 1}, {1, 1}}));
        assertEquals(-1, Q1162.maxDistance(new int[][] {{0, 0}, {0, 0}}));
    }

    @Test
    void q1162SingleCellAndOneWaterCell() {
        assertEquals(-1, Q1162.maxDistance(new int[][] {{0}}));
        assertEquals(1, Q1162.maxDistance(new int[][] {{1, 0}}));
        assertEquals(2, Q1162.maxDistance(new int[][] {{1, 0, 0}}));
    }

    @Test
    void q934OfficialExamples() {
        assertEquals(1, Q934.shortestBridge(new int[][] {{0, 1}, {1, 0}}));
        assertEquals(2, Q934.shortestBridge(new int[][] {{0, 1, 0}, {0, 0, 0}, {0, 0, 1}}));
        assertEquals(1, Q934.shortestBridge(new int[][] {
            {1, 1, 1, 1, 1},
            {1, 0, 0, 0, 1},
            {1, 0, 1, 0, 1},
            {1, 0, 0, 0, 1},
            {1, 1, 1, 1, 1},
        }));
    }

    @Test
    void q934NeighbouringIslandsAnswerOne() {
        assertEquals(1, Q934.shortestBridge(new int[][] {{1, 1, 0}, {0, 0, 0}, {0, 1, 1}}));
        assertEquals(1, Q934.shortestBridge(new int[][] {{1, 0}, {0, 1}}));
        assertEquals(3, Q934.shortestBridge(new int[][] {{1, 0, 0, 0, 1}}));
    }

    @Test
    void q934BadGridsAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> Q934.shortestBridge(null));
        assertThrows(IllegalArgumentException.class, () -> Q934.shortestBridge(new int[][] {{0, 0}, {0, 0}}));
        assertThrows(IllegalArgumentException.class, () -> Q934.shortestBridge(new int[][] {{1, 1}, {1, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Q934.shortestBridge(new int[][] {{1, 0, 1}, {0, 0}}));
        assertThrows(IllegalArgumentException.class, () -> Q934.shortestBridge(new int[][] {{1, 2}, {0, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Q1162.maxDistance(null));
        assertThrows(IllegalArgumentException.class, () -> Q1162.maxDistance(new int[][] {{1, 3}}));
    }
}
