package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BipartiteTest {

    @Test
    void theLessonGraphIsBipartite() {
        int[][] graph = {{1, 3}, {0, 2}, {1, 3}, {0, 2}};
        assertTrue(Bipartite.isBipartite(graph));
        assertArrayEquals(new int[] {1, 2, 1, 2}, Bipartite.colours(graph));
    }

    @Test
    void anOddCycleIsNotBipartite() {
        int[][] graph = {{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}};
        assertFalse(Bipartite.isBipartite(graph));
        assertEquals(0, Bipartite.colours(graph).length);
    }

    @Test
    void aTriangleIsTheSmallestOddCycle() {
        assertFalse(Bipartite.isBipartite(new int[][] {{1, 2}, {0, 2}, {0, 1}}));
        assertTrue(Bipartite.isBipartite(new int[][] {{1}, {0}}));
    }

    @Test
    void aGraphWithNoEdgesIsBipartite() {
        assertTrue(Bipartite.isBipartite(new int[][] {{}, {}, {}}));
        assertArrayEquals(new int[] {1, 1, 1}, Bipartite.colours(new int[][] {{}, {}, {}}));
        assertTrue(Bipartite.isBipartite(new int[][] {}));
    }

    @Test
    void everyComponentIsColouredSeparately() {
        assertTrue(Bipartite.isBipartite(new int[][] {{1}, {0}, {3}, {2}}));
        assertFalse(Bipartite.isBipartite(new int[][] {{1}, {0}, {3, 4}, {2, 4}, {2, 3}}));
    }

    @Test
    void aTreeIsAlwaysBipartite() {
        assertTrue(Bipartite.isBipartite(new int[][] {{1, 2}, {0, 3}, {0}, {1}}));
    }

    @Test
    void aSelfLoopIsNeverBipartite() {
        assertFalse(Bipartite.isBipartite(new int[][] {{0}}));
    }

    @Test
    void refusesNullAndAnEdgeOutsideTheGraph() {
        assertThrows(IllegalArgumentException.class, () -> Bipartite.isBipartite(null));
        assertThrows(IllegalArgumentException.class, () -> Bipartite.isBipartite(new int[][] {{1}, {2}}));
        assertThrows(IllegalArgumentException.class, () -> Bipartite.colours(null));
    }
}
