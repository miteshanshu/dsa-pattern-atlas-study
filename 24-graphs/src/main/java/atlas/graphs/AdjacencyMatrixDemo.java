package atlas.graphs;

import java.util.Arrays;

/** Prints the row's lesson: the table, its symmetry and the two problems read from it. */
public final class AdjacencyMatrixDemo {
    private AdjacencyMatrixDemo() {
    }

    public static void main(String[] args) {
        AdjacencyMatrix matrix = new AdjacencyMatrix(4);
        matrix.addUndirectedEdge(0, 1);
        matrix.addUndirectedEdge(1, 2);
        matrix.addUndirectedEdge(2, 3);
        System.out.println("vertices: " + matrix.vertexCount());
        System.out.println("edges: " + matrix.edgeCount());
        System.out.println("edge 1 to 2: " + matrix.hasEdge(1, 2));
        System.out.println("edge 0 to 3: " + matrix.hasEdge(0, 3));
        System.out.println("degree of 1: " + matrix.outDegree(1));
        System.out.println("symmetric: " + matrix.isSymmetric());

        AdjacencyMatrix directed = new AdjacencyMatrix(3);
        directed.addEdge(0, 1);
        directed.addEdge(0, 2);
        System.out.println("directed out of 0: " + directed.outDegree(0));
        System.out.println("directed in of 2: " + directed.inDegree(2));
        System.out.println("directed symmetric: " + directed.isSymmetric());

        System.out.println("q1462 first: "
                + Q1462.checkIfPrerequisite(2, new int[][] {{1, 0}}, new int[][] {{0, 1}, {1, 0}}));
        System.out.println("q1462 second: "
                + Q1462.checkIfPrerequisite(2, new int[0][], new int[][] {{1, 0}, {0, 1}}));
        System.out.println("q1462 third: " + Q1462.checkIfPrerequisite(3,
                new int[][] {{1, 2}, {1, 0}, {2, 0}}, new int[][] {{1, 0}, {1, 2}}));
        System.out.println("q1557 first: " + Q1557.findSmallestSetOfVertices(6,
                new int[][] {{0, 1}, {0, 2}, {2, 5}, {3, 4}, {4, 2}}));
        System.out.println("q1557 second: " + Q1557.findSmallestSetOfVertices(5,
                new int[][] {{0, 1}, {2, 1}, {3, 1}, {1, 4}, {2, 4}}));
    }
}
