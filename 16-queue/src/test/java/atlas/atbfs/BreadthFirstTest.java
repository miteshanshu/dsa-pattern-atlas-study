package atlas.atbfs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class BreadthFirstTest {

    private static final int[][] LESSON = {{0, 1}, {0, 2}, {1, 3}, {2, 3}, {3, 4}, {5, 6}};

    private static Graph randomGraph(Random random, int nodes, int roads) {
        List<int[]> list = new ArrayList<>();
        Set<Long> seen = new HashSet<>();
        int attempts = 0;
        while (list.size() < roads && attempts++ < roads * 20) {
            int a = random.nextInt(nodes);
            int b = random.nextInt(nodes);
            if (a == b) {
                continue;
            }
            long key = Math.min(a, b) * 1000L + Math.max(a, b);
            if (!seen.add(key)) {
                continue;
            }
            list.add(new int[] {a, b});
        }
        return Graph.of(nodes, list.toArray(new int[0][]));
    }

    @Test
    void lessonWalkGivesLayerDistancesAndCounters() {
        Graph graph = Graph.of(7, LESSON);
        WalkStats stats = new WalkStats();
        Walk walk = BreadthFirst.from(graph, 0, stats);
        assertArrayEquals(new int[] {0, 1, 1, 2, 3, -1, -1}, walk.distance());
        assertArrayEquals(new int[] {0, 1, 2, 3, 4}, walk.order());
        assertEquals(5, walk.reached());
        assertEquals("enqueued 5 dequeued 5 edges 10 layers 4", stats.toString());
        assertEquals(4, stats.layers());
        assertEquals(10, stats.edgesScanned());
        assertFalse(walk.canReach(5));
        assertTrue(walk.canReach(4));
    }

    @Test
    void secondWalkLeavesTheRestUnreachable() {
        Graph graph = Graph.of(7, LESSON);
        WalkStats stats = new WalkStats();
        Walk walk = BreadthFirst.from(graph, 5, stats);
        assertArrayEquals(new int[] {-1, -1, -1, -1, -1, 0, 1}, walk.distance());
        assertArrayEquals(new int[] {5, 6}, walk.order());
        assertEquals("enqueued 2 dequeued 2 edges 2 layers 2", stats.toString());
    }

    @Test
    void oneNodeGraphReachesOnlyItself() {
        Graph graph = Graph.of(1, new int[0][]);
        Walk walk = BreadthFirst.from(graph, 0);
        assertArrayEquals(new int[] {0}, walk.distance());
        assertArrayEquals(new int[] {0}, walk.order());
        assertEquals(0, graph.roads());
    }

    @Test
    void aChainGrowsOneLayerAtATime() {
        Graph graph = Graph.of(6, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 5}});
        Walk walk = BreadthFirst.from(graph, 0);
        assertArrayEquals(new int[] {0, 1, 2, 3, 4, 5}, walk.distance());
        assertArrayEquals(new int[] {0, 1, 2, 3, 4, 5}, walk.order());
        assertEquals(6, walk.stats().layers());
        assertEquals(10, walk.stats().edgesScanned());
    }

    @Test
    void randomGraphsAgreeWithTheRelaxationOracle() {
        Random random = new Random(1613);
        int checked = 0;
        for (int trial = 0; trial < 150; trial++) {
            int nodes = 1 + random.nextInt(12);
            Graph graph = randomGraph(random, nodes, random.nextInt(nodes * 2));
            int source = random.nextInt(nodes);
            Walk walk = BreadthFirst.from(graph, source);
            assertArrayEquals(BreadthFirstOracle.distances(graph, source), walk.distance());
            int scanned = 0;
            for (int node : walk.order()) {
                scanned += graph.degree(node);
            }
            assertEquals(scanned, walk.stats().edgesScanned());
            assertEquals(walk.reached(), walk.stats().enqueued());
            assertEquals(walk.reached(), walk.stats().dequeued());
            checked++;
        }
        assertEquals(150, checked);
    }

    @Test
    void neighboursComeBackInRoadOrder() {
        Graph graph = Graph.of(4, new int[][] {{2, 0}, {0, 3}, {0, 1}});
        assertArrayEquals(new int[] {2, 3, 1}, graph.neighbours(0));
        assertEquals(3, graph.degree(0));
        assertArrayEquals(new int[] {0}, graph.neighbours(2));
    }

    @Test
    void badGraphsAndBadSourcesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> Graph.of(0, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> Graph.of(3, new int[][] {{1, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Graph.of(3, new int[][] {{0, 3}}));
        assertThrows(IllegalArgumentException.class, () -> Graph.of(3, new int[][] {{0}}));
        Graph graph = Graph.of(3, new int[][] {{0, 1}});
        assertThrows(IllegalArgumentException.class, () -> BreadthFirst.from(graph, 3));
        assertThrows(IllegalArgumentException.class, () -> BreadthFirst.from(graph, -1));
        assertThrows(IllegalArgumentException.class, () -> graph.neighbours(3));
    }

    @Test
    void theQueueRefusesOverflowAndEmptyPoll() {
        assertThrows(IllegalArgumentException.class, () -> new WalkQueue(0));
        WalkQueue queue = new WalkQueue(2);
        queue.offer(4);
        queue.offer(7);
        assertThrows(IllegalStateException.class, () -> queue.offer(9));
        assertEquals(4, queue.poll());
        assertEquals(7, queue.poll());
        assertThrows(IllegalStateException.class, () -> queue.poll());
        assertEquals(2, queue.offers());
        assertEquals(2, queue.polls());
        assertEquals(2, queue.peak());
        assertTrue(queue.isEmpty());
    }
}
