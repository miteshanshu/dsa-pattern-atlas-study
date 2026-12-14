package atlas.graphs;

/** Prints the row's lesson: vertices, edges and the two kinds of graph. */
public final class GraphBasicsDemo {
    private GraphBasicsDemo() {
    }

    public static void main(String[] args) {
        Graph undirected = new Graph(false);
        undirected.addEdge("a", "b");
        undirected.addEdge("b", "c");
        undirected.addEdge("b", "d");
        System.out.println("undirected vertices: " + undirected.vertexCount());
        System.out.println("undirected edges: " + undirected.edgeCount());
        System.out.println("degree of b: " + undirected.degree("b"));

        Graph directed = new Graph(true);
        directed.addEdge("a", "b");
        directed.addEdge("a", "c");
        directed.addEdge("b", "c");
        System.out.println("directed out degree of a: " + directed.outDegree("a"));
        System.out.println("directed in degree of c: " + directed.inDegree("c"));

        System.out.println("q1791 first: " + Q1791.findCenter(new int[][] {{1, 2}, {2, 3}, {4, 2}}));
        System.out.println("q1791 second: " + Q1791.findCenter(new int[][] {{1, 2}, {5, 1}, {1, 3}, {1, 4}}));
        System.out.println("q997 first: " + Q997.findJudge(2, new int[][] {{1, 2}}));
        System.out.println("q997 second: " + Q997.findJudge(3, new int[][] {{1, 3}, {2, 3}}));
        System.out.println("q997 third: " + Q997.findJudge(3, new int[][] {{1, 3}, {2, 3}, {3, 1}}));
    }
}
