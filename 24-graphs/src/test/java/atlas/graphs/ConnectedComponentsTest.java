package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConnectedComponentsTest {
    private static AdjacencyList lesson() {
        AdjacencyList graph = new AdjacencyList(8);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(1, 2);
        graph.addUndirectedEdge(3, 4);
        graph.addUndirectedEdge(5, 6);
        graph.addUndirectedEdge(6, 7);
        graph.addUndirectedEdge(5, 7);
        return graph;
    }

    @Test
    void eachComponentIsNumberedInTheOrderTheOuterLoopFindsIt() {
        assertArrayEquals(new int[] {0, 0, 0, 1, 1, 2, 2, 2}, ConnectedComponents.labels(lesson()));
    }

    @Test
    void theSizesAreListedInTheSameOrder() {
        assertEquals(List.of(3, 2, 3), ConnectedComponents.sizes(lesson()));
    }

    @Test
    void theCountIsTheNumberOfWalksTheOuterLoopMakes() {
        assertEquals(3, ConnectedComponents.count(lesson()));
        assertEquals(3, ConnectedComponents.largest(lesson()));
    }

    @Test
    void aDisjointSetReachesTheSameCountByJoiningRatherThanWalking() {
        assertEquals(ConnectedComponents.count(lesson()), ConnectedComponents.countByUnionFind(lesson()));
    }

    @Test
    void verticesWithNoEdgesAreEachAComponentOfOne() {
        AdjacencyList alone = new AdjacencyList(4);
        assertEquals(List.of(1, 1, 1, 1), ConnectedComponents.sizes(alone));
        assertEquals(4, ConnectedComponents.countByUnionFind(alone));
    }

    @Test
    void oneChainIsOneComponentWhoseSizeIsItsVertexCount() {
        AdjacencyList chain = new AdjacencyList(5);
        chain.addUndirectedEdge(0, 1);
        chain.addUndirectedEdge(1, 2);
        chain.addUndirectedEdge(2, 3);
        chain.addUndirectedEdge(3, 4);
        assertEquals(List.of(5), ConnectedComponents.sizes(chain));
        assertEquals(5, ConnectedComponents.largest(chain));
    }

    @Test
    void aNullGraphIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> ConnectedComponents.count(null));
    }

    @Test
    void aRepeatedUnionChangesNothingAndTheSizesFollowTheRoot() {
        DisjointSet set = new DisjointSet(4);
        assertTrue(set.union(0, 1));
        assertFalse(set.union(1, 0));
        assertTrue(set.connected(0, 1));
        assertFalse(set.connected(0, 2));
        set.union(2, 3);
        set.union(1, 2);
        assertEquals(1, set.groupCount());
        assertEquals(4, set.sizeOf(3));
        assertThrows(IllegalArgumentException.class, () -> set.find(4));
    }
}
