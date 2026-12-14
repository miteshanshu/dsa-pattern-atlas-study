package atlas.atzerone;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ZeroOneBfsTest {

    private static WeightedRoads lesson() {
        return new WeightedRoads(6, new int[][] {
            {0, 1, 0}, {1, 2, 0}, {0, 2, 1}, {2, 3, 1}, {3, 4, 0}, {1, 4, 1}, {4, 5, 1},
        });
    }

    private static int[] costsOf(Route route, int nodes) {
        int[] costs = new int[nodes];
        for (int node = 0; node < nodes; node++) {
            costs[node] = route.costTo(node);
        }
        return costs;
    }

    @Test
    @DisplayName("the lesson graph costs the same as a plain relaxation sweep")
    void lessonMatchesRelaxation() {
        WeightedRoads roads = lesson();
        Route route = ZeroOneBfs.from(roads, 0, new ZeroOneStats());
        assertArrayEquals(new int[] {0, 0, 0, 1, 1, 2}, costsOf(route, 6));
        assertArrayEquals(Relaxation.costs(roads, 0), costsOf(route, 6));
    }

    @Test
    @DisplayName("a free chain of roads costs nothing all the way along")
    void freeChainCostsNothing() {
        WeightedRoads chain = new WeightedRoads(5, new int[][] {{0, 1, 0}, {1, 2, 0}, {2, 3, 0}, {3, 4, 0}});
        Route route = ZeroOneBfs.from(chain, 0, new ZeroOneStats());
        assertArrayEquals(new int[] {0, 0, 0, 0, 0}, costsOf(route, 5));
        assertArrayEquals(new int[] {0, 1, 2, 3, 4}, route.order());
    }

    @Test
    @DisplayName("the order holds every reachable node once and starts at the source")
    void orderIsAPermutationFromTheSource() {
        Route route = ZeroOneBfs.from(lesson(), 2, new ZeroOneStats());
        int[] order = route.order();
        assertEquals(6, order.length);
        assertEquals(2, order[0]);
        int[] sorted = order.clone();
        Arrays.sort(sorted);
        assertArrayEquals(new int[] {0, 1, 2, 3, 4, 5}, sorted);
    }

    @Test
    @DisplayName("a node behind no road stays out of reach")
    void unreachableNodeStaysUnknown() {
        WeightedRoads split = new WeightedRoads(3, new int[][] {{0, 1, 1}});
        Route route = ZeroOneBfs.from(split, 0, new ZeroOneStats());
        assertEquals(0, route.costTo(0));
        assertEquals(1, route.costTo(1));
        assertEquals(Integer.MAX_VALUE, route.costTo(2));
        assertArrayEquals(new int[] {0, 1}, route.order());
    }

    @Test
    @DisplayName("a lone node is settled at no cost")
    void loneNodeIsFree() {
        Route route = ZeroOneBfs.from(new WeightedRoads(1, new int[0][]), 0, new ZeroOneStats());
        assertEquals(1, route.settledCount());
        assertEquals(0, route.costTo(0));
    }

    @Test
    @DisplayName("every push is either a pop or a node still waiting, and a stale pop is counted")
    void countersBalance() {
        ZeroOneStats stats = new ZeroOneStats();
        Route route = ZeroOneBfs.from(lesson(), 0, stats);
        assertEquals(3, stats.frontPushes());
        assertEquals(4, stats.backPushes());
        assertEquals(7, stats.pops());
        assertEquals(1, stats.stale());
        assertEquals(6, stats.settled());
        assertEquals(stats.settled() + stats.stale(), stats.pops());
        assertEquals(stats.pops(), stats.frontPushes() + stats.backPushes());
        assertEquals(14, stats.freeEdges() + stats.paidEdges());
        assertEquals(6, route.settledCount());
    }

    @Test
    @DisplayName("the deque grows past its first size and keeps the front and back order")
    void dequeGrowsAndKeepsOrder() {
        ZeroOneDeque deque = new ZeroOneDeque();
        for (int value = 0; value < 20; value++) {
            deque.pushBack(value);
        }
        deque.pushFront(-1);
        assertEquals(21, deque.size());
        assertEquals(21, deque.peak());
        assertEquals(-1, deque.popFront());
        assertEquals(0, deque.popFront());
        assertEquals(19, deque.size());
        assertEquals(1, deque.frontPushes());
        assertEquals(20, deque.backPushes());
    }

    @Test
    @DisplayName("an empty deque refuses a pop")
    void emptyDequeRefuses() {
        ZeroOneDeque deque = new ZeroOneDeque();
        assertTrue(deque.isEmpty());
        assertThrows(IllegalStateException.class, deque::popFront);
    }

    @Test
    @DisplayName("a road with two equal ends, a cost of two or an end out of range is refused")
    void roadsRefuseBadInput() {
        assertThrows(IllegalArgumentException.class, () -> new WeightedRoads(2, new int[][] {{1, 1, 0}}));
        assertThrows(IllegalArgumentException.class, () -> new WeightedRoads(2, new int[][] {{0, 1, 2}}));
        assertThrows(IllegalArgumentException.class, () -> new WeightedRoads(2, new int[][] {{0, 3, 1}}));
        assertThrows(IllegalArgumentException.class, () -> new WeightedRoads(0, new int[0][]));
    }

    @Test
    @DisplayName("a source outside the graph is refused")
    void sourceOutOfRangeIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> ZeroOneBfs.from(lesson(), 6, new ZeroOneStats()));
        assertThrows(IllegalArgumentException.class, () -> ZeroOneBfs.from(lesson(), -1, new ZeroOneStats()));
    }
}
