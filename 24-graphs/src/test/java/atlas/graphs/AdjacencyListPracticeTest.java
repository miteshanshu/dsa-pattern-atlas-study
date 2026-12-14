package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdjacencyListPracticeTest {
    @Test
    void pathExistsInsideOneComponent() {
        assertTrue(Q1971.validPath(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}, 0, 2));
    }

    @Test
    void pathAcrossSeparateComponentsIsFalse() {
        int[][] edges = {{0, 1}, {0, 2}, {3, 5}, {5, 4}, {4, 3}};
        assertFalse(Q1971.validPath(6, edges, 0, 5));
        assertTrue(Q1971.validPath(6, edges, 3, 5));
    }

    @Test
    void aSingleVertexReachesItself() {
        assertTrue(Q1971.validPath(1, new int[0][], 0, 0));
    }

    @Test
    void aCloneHasTheSameShapeButNewNodes() {
        Node one = new Node(1);
        Node two = new Node(2);
        one.neighbors.add(two);
        two.neighbors.add(one);
        Node copy = Q133.cloneGraph(one);
        assertEquals(1, copy.val);
        assertTrue(copy != one);
        assertEquals(1, copy.neighbors.size());
        assertEquals(2, copy.neighbors.get(0).val);
        assertTrue(copy.neighbors.get(0) != two);
        assertTrue(copy.neighbors.get(0).neighbors.get(0) == copy);
    }

    @Test
    void cloningASingleNodeReturnsOneNewNode() {
        Node copy = Q133.cloneGraph(new Node(7));
        assertEquals(7, copy.val);
        assertEquals(0, copy.neighbors.size());
    }

    @Test
    void cloningNothingReturnsNull() {
        assertNull(Q133.cloneGraph(null));
    }

    @Test
    void refusesMalformedInput() {
        assertThrows(IllegalArgumentException.class, () -> Q1971.validPath(3, null, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> Q1971.validPath(3, new int[][] {{0}}, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> Q1971.validPath(3, new int[][] {{0, 3}}, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> Q1971.validPath(0, new int[0][], 0, 0));
    }
}
