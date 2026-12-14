package atlas.graphs;

import java.util.Arrays;

/** Prints the row's lesson and both practice problems. */
public final class BreadthFirstSearchDemo {
    private BreadthFirstSearchDemo() {
    }

    public static void main(String[] args) {
        AdjacencyList graph = new AdjacencyList(6);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(0, 2);
        graph.addUndirectedEdge(1, 3);
        graph.addUndirectedEdge(2, 3);
        graph.addUndirectedEdge(3, 4);
        System.out.println("vertices: " + graph.vertexCount());
        System.out.println("order from 0: " + BreadthFirstSearch.order(graph, 0));
        System.out.println("distances: "
                + Arrays.toString(BreadthFirstSearch.distances(graph, 0)));
        System.out.println("levels: " + BreadthFirstSearch.levels(graph, 0));
        System.out.println("farthest: " + BreadthFirstSearch.farthest(graph, 0));
        System.out.println("q2039 first: "
                + Q2039.networkBecomesIdle(new int[][] {{0, 1}, {1, 2}}, new int[] {0, 2, 1}));
        System.out.println("q2039 second: " + Q2039.networkBecomesIdle(
                new int[][] {{0, 1}, {0, 2}, {1, 2}}, new int[] {0, 10, 10}));
        System.out.println("q2685 first: " + Q2685.countCompleteComponents(
                6, new int[][] {{0, 1}, {0, 2}, {1, 2}, {3, 4}}));
        System.out.println("q2685 second: " + Q2685.countCompleteComponents(
                6, new int[][] {{0, 1}, {0, 2}, {1, 2}, {3, 4}, {3, 5}}));
    }
}
