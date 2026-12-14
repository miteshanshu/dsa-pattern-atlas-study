package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class UndirectedCyclePracticeTest {

    @Test
    void q684FirstOfficialExample() {
        assertArrayEquals(new int[] {2, 3},
                Q684.findRedundantConnection(new int[][] {{1, 2}, {1, 3}, {2, 3}}));
    }

    @Test
    void q684SecondOfficialExample() {
        assertArrayEquals(new int[] {1, 4}, Q684.findRedundantConnection(
                new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}));
    }

    @Test
    void q684TwoVertexCycleAnswersTheSecondEdge() {
        assertArrayEquals(new int[] {1, 2}, Q684.findRedundantConnection(new int[][] {{1, 2}, {1, 2}}));
    }

    @Test
    void q684AStarWithOneExtraEdgeAnswersThatEdge() {
        assertArrayEquals(new int[] {2, 4}, Q684.findRedundantConnection(
                new int[][] {{1, 2}, {1, 3}, {1, 4}, {2, 4}}));
    }

    @Test
    void q1319FirstOfficialExample() {
        assertEquals(1, Q1319.makeConnected(4, new int[][] {{0, 1}, {0, 2}, {1, 2}}));
    }

    @Test
    void q1319SecondOfficialExample() {
        assertEquals(2, Q1319.makeConnected(6, new int[][] {{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}}));
    }

    @Test
    void q1319ThirdOfficialExampleAnswersMinusOne() {
        assertEquals(-1, Q1319.makeConnected(6, new int[][] {{0, 1}, {0, 2}, {0, 3}, {1, 2}}));
    }

    @Test
    void q1319OneComputerNeedsNoMoveAndBadConnectionsAreRefused() {
        assertEquals(0, Q1319.makeConnected(1, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> Q1319.makeConnected(0, new int[0][]));
        assertThrows(IllegalArgumentException.class,
                () -> Q1319.makeConnected(3, new int[][] {{0, 3}}));
    }
}
