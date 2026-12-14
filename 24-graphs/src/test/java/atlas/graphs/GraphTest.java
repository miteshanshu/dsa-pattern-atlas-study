package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GraphTest {
    @Test
    void aNewGraphHasNoVerticesOrEdges() {
        Graph graph = new Graph(false);
        assertEquals(0, graph.vertexCount());
        assertEquals(0, graph.edgeCount());
        assertFalse(graph.isDirected());
    }

    @Test
    void addingTheSameVertexTwiceKeepsOneVertex() {
        Graph graph = new Graph(false);
        graph.addVertex("a");
        graph.addVertex("a");
        assertEquals(1, graph.vertexCount());
        assertEquals(0, graph.edgeCount());
    }

    @Test
    void anUndirectedEdgeCountsAtBothEnds() {
        Graph graph = new Graph(false);
        graph.addEdge("a", "b");
        assertEquals(2, graph.vertexCount());
        assertEquals(1, graph.edgeCount());
        assertEquals(1, graph.degree("a"));
        assertEquals(1, graph.degree("b"));
        assertTrue(graph.hasEdge("a", "b"));
        assertTrue(graph.hasEdge("b", "a"));
        assertTrue(graph.neighbours("a").contains("b"));
    }

    @Test
    void aRepeatedEdgeIsTheSameEdge() {
        Graph graph = new Graph(false);
        graph.addEdge("a", "b");
        graph.addEdge("a", "b");
        graph.addEdge("b", "a");
        assertEquals(1, graph.edgeCount());
        assertEquals(1, graph.degree("a"));
    }

    @Test
    void aSelfLoopCountsTwiceTowardsAnUndirectedDegree() {
        Graph graph = new Graph(false);
        graph.addEdge("a", "a");
        assertEquals(1, graph.vertexCount());
        assertEquals(1, graph.edgeCount());
        assertEquals(2, graph.degree("a"));
    }

    @Test
    void aDirectedEdgeCountsOnceInEachDirection() {
        Graph graph = new Graph(true);
        graph.addEdge("a", "b");
        assertTrue(graph.isDirected());
        assertEquals(1, graph.outDegree("a"));
        assertEquals(0, graph.inDegree("a"));
        assertEquals(0, graph.outDegree("b"));
        assertEquals(1, graph.inDegree("b"));
        assertTrue(graph.hasEdge("a", "b"));
        assertFalse(graph.hasEdge("b", "a"));
    }

    @Test
    void aDirectedGraphRefusesOneDegree() {
        Graph graph = new Graph(true);
        graph.addEdge("a", "b");
        assertThrows(IllegalStateException.class, () -> graph.degree("a"));
        assertThrows(IllegalArgumentException.class, () -> graph.neighbours("missing"));
    }
}
