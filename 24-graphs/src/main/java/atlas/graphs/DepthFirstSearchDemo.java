package atlas.graphs;

import java.util.Arrays;

/** Prints the row's lesson and both practice problems. */
public final class DepthFirstSearchDemo {
    private DepthFirstSearchDemo() {
    }

    public static void main(String[] args) {
        AdjacencyList graph = new AdjacencyList(6);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(0, 2);
        graph.addUndirectedEdge(1, 3);
        graph.addUndirectedEdge(2, 3);
        graph.addUndirectedEdge(3, 4);
        System.out.println("vertices: " + graph.vertexCount());
        System.out.println("order from 0: " + DepthFirstSearch.order(graph, 0));
        System.out.println("postorder: " + DepthFirstSearch.postorder(graph, 0));
        System.out.println("iterative: " + DepthFirstSearch.iterative(graph, 0));
        System.out.println("deepest: " + DepthFirstSearch.deepest(graph, 0));
        System.out.println("q797 first: " + Q797.allPathsSourceTarget(
                new int[][] {{1, 2}, {3}, {3}, {}}));
        System.out.println("q797 second: " + Q797.allPathsSourceTarget(
                new int[][] {{4, 3, 1}, {3, 2, 4}, {3}, {4}, {}}));
        System.out.println("q802 first: " + Q802.eventualSafeNodes(
                new int[][] {{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}}));
        System.out.println("q802 second: " + Q802.eventualSafeNodes(
                new int[][] {{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}}));
    }
}
