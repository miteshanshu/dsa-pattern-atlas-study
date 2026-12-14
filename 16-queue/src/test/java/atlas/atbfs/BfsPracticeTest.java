package atlas.atbfs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BfsPracticeTest {

    @Test
    void q2492OfficialExamples() {
        assertEquals(5, Q2492.minScore(4, new int[][] {{1, 2, 9}, {2, 3, 6}, {2, 4, 5}, {1, 4, 7}}));
        assertEquals(2, Q2492.minScore(4, new int[][] {{1, 2, 2}, {1, 3, 4}, {3, 4, 7}}));
    }

    @Test
    void q2492UsesTheWholeGroupNotJustTheDirectRoad() {
        assertEquals(1, Q2492.minScore(3, new int[][] {{1, 2, 10}, {2, 3, 1}}));
        assertEquals(7, Q2492.minScore(2, new int[][] {{1, 2, 7}}));
        assertEquals(3, Q2492.minScore(5, new int[][] {{1, 2, 4}, {2, 5, 3}, {3, 4, 1}}));
    }

    @Test
    void q2492RefusesBadRoads() {
        assertThrows(IllegalArgumentException.class, () -> Q2492.minScore(1, new int[][] {{1, 1, 2}}));
        assertThrows(IllegalArgumentException.class, () -> Q2492.minScore(3, new int[][] {{1, 4, 2}}));
        assertThrows(IllegalArgumentException.class, () -> Q2492.minScore(3, new int[][] {{1, 2}}));
        assertThrows(IllegalArgumentException.class, () -> Q2492.minScore(3, new int[][] {{1, 1, 2}}));
    }

    @Test
    void q1466OfficialExamples() {
        assertEquals(3, Q1466.minReorder(6, new int[][] {{0, 1}, {1, 3}, {2, 3}, {4, 0}, {4, 5}}));
        assertEquals(2, Q1466.minReorder(5, new int[][] {{1, 0}, {1, 2}, {3, 2}, {3, 4}}));
        assertEquals(0, Q1466.minReorder(3, new int[][] {{1, 0}, {2, 0}}));
    }

    @Test
    void q1466TurnsEveryRoadOfAnOutwardChain() {
        assertEquals(3, Q1466.minReorder(4, new int[][] {{0, 1}, {1, 2}, {2, 3}}));
        assertEquals(0, Q1466.minReorder(4, new int[][] {{1, 0}, {2, 1}, {3, 2}}));
        assertEquals(1, Q1466.minReorder(2, new int[][] {{0, 1}}));
    }

    @Test
    void q1466RefusesBadTrees() {
        assertThrows(IllegalArgumentException.class, () -> Q1466.minReorder(3, new int[][] {{0, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Q1466.minReorder(3, new int[][] {{0, 1}, {1, 3}}));
        assertThrows(IllegalArgumentException.class, () -> Q1466.minReorder(3, new int[][] {{0, 1}, {1, 1}}));
    }
}
