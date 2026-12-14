package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UndirectedCycleTest {

    @Test
    void aPathHasNoCycleByEitherWalk() {
        int[][] path = {{0, 1}, {1, 2}, {2, 3}};
        assertFalse(UndirectedCycle.hasCycle(4, path));
        assertFalse(UndirectedCycle.hasCycleByParent(4, path));
    }

    @Test
    void closingThePathMakesACycleByEitherWalk() {
        int[][] closed = {{0, 1}, {1, 2}, {2, 3}, {3, 0}};
        assertTrue(UndirectedCycle.hasCycle(4, closed));
        assertTrue(UndirectedCycle.hasCycleByParent(4, closed));
    }

    @Test
    void aTriangleIsACycleAndTwoEdgesAreNot() {
        assertTrue(UndirectedCycle.hasCycle(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}));
        assertFalse(UndirectedCycle.hasCycle(3, new int[][] {{0, 1}, {1, 2}}));
    }

    @Test
    void aParallelEdgeIsACycle() {
        assertTrue(UndirectedCycle.hasCycle(2, new int[][] {{0, 1}, {0, 1}}));
    }

    @Test
    void aDisconnectedGraphIsCheckedComponentByComponent() {
        int[][] twoParts = {{0, 1}, {2, 3}, {3, 4}, {4, 2}};
        assertTrue(UndirectedCycle.hasCycle(5, twoParts));
        int[][] twoTrees = {{0, 1}, {2, 3}, {3, 4}};
        assertFalse(UndirectedCycle.hasCycle(5, twoTrees));
    }

    @Test
    void aGraphWithNoEdgesHasNoCycle() {
        assertFalse(UndirectedCycle.hasCycle(4, new int[0][]));
        assertFalse(UndirectedCycle.hasCycle(0, new int[0][]));
    }

    @Test
    void redundantEdgeAnswersTheEdgeThatClosesTheCycle() {
        assertArrayEquals(new int[] {2, 3}, UndirectedCycle.redundantEdge(new int[][] {{1, 2}, {1, 3}, {2, 3}}));
        assertArrayEquals(new int[] {1, 4}, UndirectedCycle.redundantEdge(
                new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}));
    }

    @Test
    void refusesBadEdgesAndAnEdgeListWithoutACycle() {
        assertThrows(IllegalArgumentException.class, () -> UndirectedCycle.hasCycle(2, null));
        assertThrows(IllegalArgumentException.class, () -> UndirectedCycle.hasCycle(2, new int[][] {{0, 2}}));
        assertThrows(IllegalArgumentException.class, () -> UndirectedCycle.hasCycle(-1, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> UndirectedCycle.redundantEdge(new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> UndirectedCycle.redundantEdge(new int[][] {{1, 2}}));
    }
}
