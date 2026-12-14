package atlas.atpath;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ShortestPathTest {

    private static Roads randomRoads(Random random, int nodes) {
        java.util.List<int[]> edges = new java.util.ArrayList<>();
        for (int a = 0; a < nodes; a++) {
            for (int b = a + 1; b < nodes; b++) {
                if (random.nextInt(3) == 0) {
                    edges.add(new int[] {a, b});
                }
            }
        }
        return new Roads(nodes, edges.toArray(new int[0][]));
    }

    private static int[] distancesOf(Walk walk, int nodes) {
        int[] distances = new int[nodes];
        for (int node = 0; node < nodes; node++) {
            distances[node] = walk.distanceTo(node);
        }
        return distances;
    }

    @Test
    void lessonDistancesAndCounters() {
        Roads roads = new Roads(8, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 4}, {0, 4}, {4, 5}, {5, 6}});
        PathStats stats = new PathStats();
        Walk walk = ShortestPath.from(roads, 0, stats);
        assertArrayEquals(new int[] {0, 1, 2, 2, 1, 2, 3, -1}, distancesOf(walk, 8));
        assertArrayEquals(new int[] {0, 1, 4, 2, 3, 5, 6}, walk.order());
        assertEquals("enqueued 7 dequeued 7 edges 14 layers 4 widest 3 reached 7", stats.toString());
        assertEquals(7, walk.reachedCount());
        assertEquals(List.of(0, 4, 5, 6), walk.pathTo(6));
        assertNull(walk.pathTo(7));
        assertArrayEquals(new int[] {0, 1, 2, 2, 1, 2, 3, -1}, PathOracle.distances(roads, 0));
    }

    @Test
    void aLoneNodeReachesOnlyItself() {
        Roads roads = new Roads(8, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 4}, {0, 4}, {4, 5}, {5, 6}});
        PathStats stats = new PathStats();
        Walk walk = ShortestPath.from(roads, 7, stats);
        assertArrayEquals(new int[] {7}, walk.order());
        assertEquals(0, walk.distanceTo(7));
        assertEquals(-1, walk.distanceTo(0));
        assertEquals("enqueued 1 dequeued 1 edges 0 layers 1 widest 1 reached 1", stats.toString());
        assertEquals(List.of(7), walk.pathTo(7));
        assertNull(walk.pathTo(0));
    }

    @Test
    void oneRoadIsOneStepEachWay() {
        Roads roads = new Roads(2, new int[][] {{0, 1}});
        assertEquals(1, ShortestPath.from(roads, 0, new PathStats()).distanceTo(1));
        assertEquals(1, ShortestPath.from(roads, 1, new PathStats()).distanceTo(0));
        assertEquals(List.of(1, 0), ShortestPath.from(roads, 1, new PathStats()).pathTo(0));
    }

    @Test
    void aCycleGivesTwoWaysAndTheShorterOneWins() {
        Roads ring = new Roads(4, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 0}});
        Walk walk = ShortestPath.from(ring, 0, new PathStats());
        assertEquals(1, walk.distanceTo(1));
        assertEquals(2, walk.distanceTo(2));
        assertEquals(1, walk.distanceTo(3));
        assertEquals(List.of(0, 1, 2), walk.pathTo(2));
    }

    @Test
    void aChainGivesOnePathAndOneNodePerLayer() {
        Roads chain = new Roads(5, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 4}});
        PathStats stats = new PathStats();
        Walk walk = ShortestPath.from(chain, 0, stats);
        assertArrayEquals(new int[] {0, 1, 2, 3, 4}, distancesOf(walk, 5));
        assertArrayEquals(new int[] {0, 1, 2, 3, 4}, walk.order());
        assertEquals(List.of(0, 1, 2, 3, 4), walk.pathTo(4));
        assertEquals("enqueued 5 dequeued 5 edges 8 layers 5 widest 1 reached 5", stats.toString());
    }

    @Test
    void randomGraphsAgreeWithTheOracle() {
        Random random = new Random(1616);
        for (int trial = 0; trial < 150; trial++) {
            int nodes = 1 + random.nextInt(9);
            Roads roads = randomRoads(random, nodes);
            int source = random.nextInt(nodes);
            PathStats stats = new PathStats();
            Walk walk = ShortestPath.from(roads, source, stats);
            assertArrayEquals(PathOracle.distances(roads, source), distancesOf(walk, nodes));
            assertEquals(stats.enqueued(), stats.dequeued());
            assertEquals(walk.reachedCount(), stats.reached());
            for (int node = 0; node < nodes; node++) {
                List<Integer> path = walk.pathTo(node);
                if (walk.reached(node)) {
                    assertEquals(walk.distanceTo(node) + 1, path.size());
                    assertEquals(source, path.get(0));
                    assertEquals(node, path.get(path.size() - 1));
                } else {
                    assertNull(path);
                }
            }
        }
    }

    @Test
    void theQueueGrowsAndRefusesAnEmptyPoll() {
        PathQueue queue = new PathQueue();
        assertThrows(IllegalStateException.class, () -> queue.poll());
        for (int value = 0; value < 9; value++) {
            queue.offer(value);
        }
        assertEquals(9, queue.peak());
        for (int value = 0; value < 9; value++) {
            assertEquals(value, queue.poll());
        }
        assertEquals(9, queue.polls());
    }

    @Test
    void badRoadsAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> new Roads(0, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> new Roads(3, null));
        assertThrows(IllegalArgumentException.class, () -> new Roads(3, new int[][] {{0}}));
        assertThrows(IllegalArgumentException.class, () -> new Roads(3, new int[][] {{0, 3}}));
        assertThrows(IllegalArgumentException.class, () -> new Roads(3, new int[][] {{-1, 2}}));
        assertThrows(IllegalArgumentException.class, () -> new Roads(3, new int[][] {{1, 1}}));
        Roads roads = new Roads(3, new int[][] {{0, 1}});
        assertThrows(IllegalArgumentException.class, () -> roads.degree(3));
        assertThrows(IllegalArgumentException.class, () -> roads.neighbour(0, 1));
        assertThrows(IllegalArgumentException.class, () -> ShortestPath.from(null, 0, new PathStats()));
        assertThrows(IllegalArgumentException.class, () -> ShortestPath.from(roads, 0, null));
        assertThrows(IllegalArgumentException.class, () -> ShortestPath.from(roads, 3, new PathStats()));
        assertThrows(IllegalArgumentException.class, () -> ShortestPath.from(roads, -1, new PathStats()));
        assertThrows(IllegalArgumentException.class, () -> PathOracle.distances(null, 0));
        assertThrows(IllegalArgumentException.class, () -> PathOracle.distances(roads, 5));
        Walk walk = ShortestPath.from(roads, 0, new PathStats());
        assertThrows(IllegalArgumentException.class, () -> walk.distanceTo(9));
    }
}
