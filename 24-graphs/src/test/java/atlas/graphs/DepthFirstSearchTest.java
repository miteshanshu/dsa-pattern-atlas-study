package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class DepthFirstSearchTest {
    private static AdjacencyList lesson() {
        AdjacencyList graph = new AdjacencyList(6);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(0, 2);
        graph.addUndirectedEdge(1, 3);
        graph.addUndirectedEdge(2, 3);
        graph.addUndirectedEdge(3, 4);
        return graph;
    }

    @Test
    void theWalkFollowsOneEdgeAsFarAsItGoes() {
        assertEquals(List.of(0, 1, 3, 2, 4), DepthFirstSearch.order(lesson(), 0));
    }

    @Test
    void anUnreachableVertexNeverEnters() {
        assertFalse(DepthFirstSearch.order(lesson(), 0).contains(5));
    }

    @Test
    void thePostorderLeavesALeafFirst() {
        assertEquals(List.of(2, 4, 3, 1, 0), DepthFirstSearch.postorder(lesson(), 0));
    }

    @Test
    void theStackHoldsTheSameOrderAsTheRecursion() {
        AdjacencyList directed = new AdjacencyList(5);
        directed.addEdge(0, 1);
        directed.addEdge(0, 2);
        directed.addEdge(1, 3);
        directed.addEdge(2, 3);
        directed.addEdge(3, 4);
        assertEquals(DepthFirstSearch.order(directed, 0),
                DepthFirstSearch.iterative(directed, 0));
    }

    @Test
    void theDeepestPathCountsItsEdges() {
        assertEquals(3, DepthFirstSearch.deepest(lesson(), 0));
    }

    @Test
    void aSourceWithNoEdgesIsAPathOfNoEdges() {
        AdjacencyList alone = new AdjacencyList(2);
        assertEquals(List.of(1), DepthFirstSearch.order(alone, 1));
        assertEquals(0, DepthFirstSearch.deepest(alone, 1));
    }

    @Test
    void everyVertexEntersOnceEvenOnACycle() {
        AdjacencyList cycle = new AdjacencyList(3);
        cycle.addUndirectedEdge(0, 1);
        cycle.addUndirectedEdge(1, 2);
        cycle.addUndirectedEdge(2, 0);
        assertEquals(3, DepthFirstSearch.order(cycle, 0).size());
    }

    @Test
    void aSourceOutsideTheGraphIsRefused() {
        assertThrows(IllegalArgumentException.class,
                () -> DepthFirstSearch.order(lesson(), 6));
        assertThrows(IllegalArgumentException.class,
                () -> DepthFirstSearch.deepest(lesson(), -1));
    }
}
