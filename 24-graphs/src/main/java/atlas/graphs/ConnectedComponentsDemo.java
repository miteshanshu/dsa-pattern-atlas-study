package atlas.graphs;

import java.util.List;

/** Prints the row's lesson and both practice problems. */
public final class ConnectedComponentsDemo {
    private ConnectedComponentsDemo() {
    }

    public static void main(String[] args) {
        AdjacencyList graph = new AdjacencyList(8);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(1, 2);
        graph.addUndirectedEdge(3, 4);
        graph.addUndirectedEdge(5, 6);
        graph.addUndirectedEdge(6, 7);
        graph.addUndirectedEdge(5, 7);
        System.out.println("vertices: " + graph.vertexCount());
        System.out.println("labels: " + java.util.Arrays.toString(ConnectedComponents.labels(graph)));
        System.out.println("sizes: " + ConnectedComponents.sizes(graph));
        System.out.println("count: " + ConnectedComponents.count(graph));
        System.out.println("largest: " + ConnectedComponents.largest(graph));
        System.out.println("union find count: " + ConnectedComponents.countByUnionFind(graph));
        System.out.println("q547 first: " + Q547.findCircleNum(
                new int[][] {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}));
        System.out.println("q547 second: " + Q547.findCircleNum(
                new int[][] {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}));
        System.out.println("q721 first: " + Q721.accountsMerge(List.of(
                List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"),
                List.of("John", "johnsmith@mail.com", "john00@mail.com"),
                List.of("Mary", "mary@mail.com"),
                List.of("John", "johnnybravo@mail.com"))));
        System.out.println("q721 second: " + Q721.accountsMerge(List.of(
                List.of("Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co"),
                List.of("Kevin", "Kevin3@m.co", "Kevin5@m.co", "Kevin0@m.co"),
                List.of("Ethan", "Ethan5@m.co", "Ethan4@m.co", "Ethan0@m.co"))));
    }
}
