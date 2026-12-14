package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdjacencyListTest {
    @Test
    void aNewListHasARowForEveryVertex() {
        AdjacencyList graph = new AdjacencyList(4);
        assertEquals(4, graph.vertexCount());
        assertEquals(0, graph.edgeCount());
        assertEquals(List.of(), graph.neighbours(0));
        assertFalse(graph.hasEdge(0, 1));
    }

    @Test
    void anUndirectedEdgeAppearsInBothRows() {
        AdjacencyList graph = new AdjacencyList(3);
        graph.addUndirectedEdge(0, 1);
        assertTrue(graph.hasEdge(0, 1));
        assertTrue(graph.hasEdge(1, 0));
        assertEquals(2, graph.edgeCount());
        assertEquals(List.of(1), graph.neighbours(0));
        assertEquals(List.of(0), graph.neighbours(1));
    }

    @Test
    void aDirectedEdgeAppearsOnlyInItsTail() {
        AdjacencyList graph = new AdjacencyList(3);
        graph.addEdge(0, 1);
        assertTrue(graph.hasEdge(0, 1));
        assertFalse(graph.hasEdge(1, 0));
        assertEquals(1, graph.outDegree(0));
        assertEquals(0, graph.inDegree(0));
        assertEquals(1, graph.inDegree(1));
    }

    @Test
    void aRepeatedEdgeIsStoredOnce() {
        AdjacencyList graph = new AdjacencyList(3);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(0, 1);
        assertEquals(2, graph.edgeCount());
        assertEquals(List.of(1), graph.neighbours(0));
    }

    @Test
    void neighboursAreACopy() {
        AdjacencyList graph = new AdjacencyList(3);
        graph.addEdge(0, 1);
        List<Integer> row = graph.neighbours(0);
        assertThrows(UnsupportedOperationException.class, () -> row.add(2));
        assertEquals(List.of(1), graph.neighbours(0));
    }

    @Test
    void rowsAreACopy() {
        AdjacencyList graph = new AdjacencyList(3);
        graph.addEdge(0, 1);
        List<List<Integer>> rows = graph.rows();
        assertEquals(List.of(1), rows.get(0));
        assertThrows(UnsupportedOperationException.class, () -> rows.get(0).add(2));
        assertEquals(List.of(1), graph.neighbours(0));
    }

    @Test
    void aSelfLoopAppearsOnceInItsOwnRow() {
        AdjacencyList graph = new AdjacencyList(2);
        graph.addEdge(1, 1);
        assertTrue(graph.hasEdge(1, 1));
        assertEquals(1, graph.outDegree(1));
        assertEquals(1, graph.inDegree(1));
    }

    @Test
    void refusesAVertexOutsideTheListAndANonPositiveSize() {
        AdjacencyList graph = new AdjacencyList(2);
        assertThrows(IllegalArgumentException.class, () -> graph.addEdge(0, 2));
        assertThrows(IllegalArgumentException.class, () -> graph.neighbours(-1));
        assertThrows(IllegalArgumentException.class, () -> new AdjacencyList(0));
    }
}
