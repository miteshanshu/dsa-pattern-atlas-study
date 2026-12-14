package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BreadthFirstSearchTest {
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
    void theSourceLeavesFirstAndEveryVertexLeavesOnce() {
        List<Integer> order = BreadthFirstSearch.order(lesson(), 0);
        assertEquals(0, order.get(0));
        assertEquals(5, order.size());
        assertEquals(5, order.stream().distinct().count());
    }

    @Test
    void anUnreachableVertexNeverLeaves() {
        assertFalse(BreadthFirstSearch.order(lesson(), 0).contains(5));
    }

    @Test
    void theDistancesCountTheEdgesOnAShortestPath() {
        int[] distance = BreadthFirstSearch.distances(lesson(), 0);
        assertEquals(0, distance[0]);
        assertEquals(1, distance[1]);
        assertEquals(1, distance[2]);
        assertEquals(2, distance[3]);
        assertEquals(3, distance[4]);
    }

    @Test
    void anUnreachableVertexHasDistanceMinusOne() {
        assertEquals(-1, BreadthFirstSearch.distances(lesson(), 0)[5]);
    }

    @Test
    void theLevelsHoldOneDistanceEach() {
        List<List<Integer>> levels = BreadthFirstSearch.levels(lesson(), 0);
        assertEquals(List.of(List.of(0), List.of(1, 2), List.of(3), List.of(4)), levels);
    }

    @Test
    void aSourceWithNoEdgesStandsAlone() {
        AdjacencyList alone = new AdjacencyList(2);
        assertEquals(List.of(List.of(1)), BreadthFirstSearch.levels(alone, 1));
        assertEquals(0, BreadthFirstSearch.farthest(alone, 1));
    }

    @Test
    void theFarthestDistanceIsTheLastLevel() {
        assertEquals(3, BreadthFirstSearch.farthest(lesson(), 0));
    }

    @Test
    void aSourceOutsideTheGraphIsRefused() {
        assertThrows(IllegalArgumentException.class,
                () -> BreadthFirstSearch.order(lesson(), 6));
        assertThrows(IllegalArgumentException.class,
                () -> BreadthFirstSearch.distances(lesson(), -1));
    }
}
