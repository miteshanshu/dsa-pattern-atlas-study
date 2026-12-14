package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TopoSortTest {
    @Test
    void kahnOrdersAChain() {
        int[][] chain = {{0, 1}, {1, 2}, {0, 2}};
        assertArrayEquals(new int[] {0, 1, 2}, TopoSort.kahnOrder(3, chain));
    }

    @Test
    void kahnPlacesADiamondInAFittingOrder() {
        int[][] diamond = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};
        int[] order = TopoSort.kahnOrder(4, diamond);
        assertTrue(TopoSort.isOrder(4, diamond, order));
        assertArrayEquals(new int[] {0, 1, 2, 3}, order);
    }

    @Test
    void kahnAnswersNothingOnACycle() {
        assertArrayEquals(new int[0], TopoSort.kahnOrder(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}));
        assertArrayEquals(new int[0], TopoSort.kahnOrder(1, new int[][] {{0, 0}}));
    }

    @Test
    void kahnAnswersEveryVertexWhenThereAreNoEdges() {
        assertArrayEquals(new int[] {0, 1, 2}, TopoSort.kahnOrder(3, new int[0][]));
        assertArrayEquals(new int[0], TopoSort.kahnOrder(0, new int[0][]));
    }

    @Test
    void postorderReversesTheFinishingOrder() {
        int[][] diamond = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};
        int[] order = TopoSort.postorderOrder(4, diamond);
        assertTrue(TopoSort.isOrder(4, diamond, order));
        assertArrayEquals(new int[] {0, 2, 1, 3}, order);
    }

    @Test
    void postorderAnswersNothingOnACycle() {
        assertArrayEquals(new int[0], TopoSort.postorderOrder(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}));
    }

    @Test
    void isOrderRejectsAMissingVertexAndABackwardEdge() {
        int[][] chain = {{0, 1}, {1, 2}};
        assertTrue(TopoSort.isOrder(3, chain, new int[] {0, 1, 2}));
        assertFalse(TopoSort.isOrder(3, chain, new int[] {0, 1, 1}));
        assertFalse(TopoSort.isOrder(3, chain, new int[] {2, 1, 0}));
        assertFalse(TopoSort.isOrder(3, chain, new int[] {0, 1}));
        assertFalse(TopoSort.isOrder(3, chain, null));
    }

    @Test
    void refusesUnusableInput() {
        assertThrows(IllegalArgumentException.class, () -> TopoSort.kahnOrder(-1, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> TopoSort.kahnOrder(3, null));
        assertThrows(IllegalArgumentException.class, () -> TopoSort.kahnOrder(3, new int[][] {{0, 3}}));
        assertThrows(IllegalArgumentException.class, () -> TopoSort.postorderOrder(3, new int[][] {{-1, 0}}));
        assertThrows(IllegalArgumentException.class, () -> TopoSort.postorderOrder(3, new int[][] {{0}}));
    }
}
