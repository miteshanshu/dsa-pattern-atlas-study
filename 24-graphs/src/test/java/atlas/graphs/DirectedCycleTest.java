package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DirectedCycleTest {

    @Test
    void aChainHasNoCycleByEitherForm() {
        int[][] chain = {{0, 1}, {1, 2}};
        assertFalse(DirectedCycle.hasCycle(3, chain));
        assertFalse(DirectedCycle.hasCycleByPeel(3, chain));
        assertArrayEquals(new int[] {0, 1, 2}, DirectedCycle.topologicalOrder(3, chain));
    }

    @Test
    void aClosedTriangleIsACycleByEitherForm() {
        int[][] closed = {{0, 1}, {1, 2}, {2, 0}};
        assertTrue(DirectedCycle.hasCycle(3, closed));
        assertTrue(DirectedCycle.hasCycleByPeel(3, closed));
        assertEquals(0, DirectedCycle.topologicalOrder(3, closed).length);
    }

    @Test
    void anUndirectedEdgeIsNotACycleHere() {
        assertFalse(DirectedCycle.hasCycle(2, new int[][] {{0, 1}}));
        assertFalse(DirectedCycle.hasCycleByPeel(2, new int[][] {{0, 1}}));
    }

    @Test
    void twoOppositeEdgesAreACycle() {
        assertTrue(DirectedCycle.hasCycle(2, new int[][] {{0, 1}, {1, 0}}));
        assertTrue(DirectedCycle.hasCycleByPeel(2, new int[][] {{0, 1}, {1, 0}}));
    }

    @Test
    void aSelfLoopIsACycle() {
        assertTrue(DirectedCycle.hasCycle(2, new int[][] {{1, 1}}));
        assertTrue(DirectedCycle.hasCycleByPeel(2, new int[][] {{1, 1}}));
    }

    @Test
    void aGraphWithNoEdgesIsOrderedAndHasNoCycle() {
        assertArrayEquals(new int[] {0, 1, 2}, DirectedCycle.topologicalOrder(3, new int[0][]));
        assertFalse(DirectedCycle.hasCycle(3, new int[0][]));
        assertEquals(0, DirectedCycle.topologicalOrder(0, new int[0][]).length);
    }

    @Test
    void aDiamondIsOrderedWithEveryEdgeRespected() {
        int[][] diamond = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};
        int[] order = DirectedCycle.topologicalOrder(4, diamond);
        assertEquals(4, order.length);
        int[] place = new int[4];
        for (int at = 0; at < order.length; at++) {
            place[order[at]] = at;
        }
        for (int[] edge : diamond) {
            assertTrue(place[edge[0]] < place[edge[1]], "edge respected");
        }
        assertFalse(DirectedCycle.hasCycle(4, diamond));
    }

    @Test
    void refusesBadEdgesAndANegativeCount() {
        assertThrows(IllegalArgumentException.class, () -> DirectedCycle.hasCycle(2, null));
        assertThrows(IllegalArgumentException.class, () -> DirectedCycle.hasCycle(2, new int[][] {{0, 2}}));
        assertThrows(IllegalArgumentException.class, () -> DirectedCycle.hasCycle(-1, new int[0][]));
        assertThrows(IllegalArgumentException.class,
                () -> DirectedCycle.topologicalOrder(2, new int[][] {{0}}));
    }
}
