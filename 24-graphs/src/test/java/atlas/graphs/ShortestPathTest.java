package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ShortestPathTest {
    private static final int[][] LINE = {{0, 1}, {1, 2}, {2, 3}};
    private static final int[][] SPLIT = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};

    @Test
    void aLineGivesIncreasingDistances() {
        assertArrayEquals(new int[] {0, 1, 2, 3}, ShortestPath.distances(4, LINE, 0));
    }

    @Test
    void aSplitReachesTheEndInTwoSteps() {
        assertArrayEquals(new int[] {0, 1, 1, 2}, ShortestPath.distances(4, SPLIT, 0));
    }

    @Test
    void distancesAreCountedFromTheSourceItIsGiven() {
        assertArrayEquals(new int[] {2, 1, 1, 0}, ShortestPath.distances(4, SPLIT, 3));
    }

    @Test
    void layersGroupVerticesByDistance() {
        assertEquals(List.of(List.of(0), List.of(1, 2), List.of(3)),
                ShortestPath.layers(4, SPLIT, 0));
    }

    @Test
    void anUnreachableVertexIsMinusOne() {
        int[] distance = ShortestPath.distances(3, new int[][] {{0, 1}}, 0);
        assertArrayEquals(new int[] {0, 1, -1}, distance);
    }

    @Test
    void thePathIsTheLineItself() {
        assertEquals(List.of(0, 1, 2, 3), ShortestPath.path(4, LINE, 0, 3));
    }

    @Test
    void aVertexIsItsOwnPathAndNoPathIsEmpty() {
        assertEquals(List.of(1), ShortestPath.path(3, new int[0][], 1, 1));
        assertTrue(ShortestPath.path(3, new int[][] {{0, 1}}, 0, 2).isEmpty());
    }

    @Test
    void refusedInputs() {
        assertThrows(IllegalArgumentException.class,
                () -> ShortestPath.distances(-1, LINE, 0));
        assertThrows(IllegalArgumentException.class,
                () -> ShortestPath.distances(4, null, 0));
        assertThrows(IllegalArgumentException.class,
                () -> ShortestPath.distances(4, new int[][] {{0}}, 0));
        assertThrows(IllegalArgumentException.class,
                () -> ShortestPath.distances(4, new int[][] {{0, 4}}, 0));
        assertThrows(IllegalArgumentException.class,
                () -> ShortestPath.distances(4, LINE, 4));
        assertThrows(IllegalArgumentException.class,
                () -> ShortestPath.path(4, LINE, 0, -1));
    }
}
