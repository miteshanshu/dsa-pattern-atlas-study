package atlas.graphs;

import java.util.ArrayList;
import java.util.List;

/**
 * A graph held as a table: one row and one column per vertex, and a cell that says whether the
 * edge exists.
 *
 * <p>The table costs one cell for every pair of vertices, whether or not the pair is joined, and
 * it answers whether an edge exists in constant time. A directed edge fills one cell; an
 * undirected edge fills two, one in each direction, so the table of an undirected graph is
 * symmetric across its diagonal.
 */
public final class AdjacencyMatrix {
    private final int vertices;
    private final boolean[][] cells;
    private int edges;

    public AdjacencyMatrix(int vertices) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("the vertex count is required");
        }
        this.vertices = vertices;
        this.cells = new boolean[vertices][vertices];
    }

    public int vertexCount() {
        return vertices;
    }

    public int edgeCount() {
        return edges;
    }

    public boolean hasEdge(int from, int to) {
        check(from);
        check(to);
        return cells[from][to];
    }

    public void addEdge(int from, int to) {
        check(from);
        check(to);
        if (!cells[from][to]) {
            cells[from][to] = true;
            edges++;
        }
    }

    public void addUndirectedEdge(int from, int to) {
        check(from);
        check(to);
        boolean first = !cells[from][to];
        boolean second = !cells[to][from];
        cells[from][to] = true;
        cells[to][from] = true;
        edges += (first ? 1 : 0) + (second ? 1 : 0);
    }

    public List<Integer> neighbours(int vertex) {
        check(vertex);
        List<Integer> found = new ArrayList<>();
        for (int other = 0; other < vertices; other++) {
            if (cells[vertex][other]) {
                found.add(other);
            }
        }
        return found;
    }

    public int outDegree(int vertex) {
        return neighbours(vertex).size();
    }

    public int inDegree(int vertex) {
        check(vertex);
        int count = 0;
        for (int other = 0; other < vertices; other++) {
            if (cells[other][vertex]) {
                count++;
            }
        }
        return count;
    }

    public boolean isSymmetric() {
        for (int row = 0; row < vertices; row++) {
            for (int column = 0; column < vertices; column++) {
                if (cells[row][column] != cells[column][row]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean[][] rows() {
        boolean[][] copy = new boolean[vertices][vertices];
        for (int row = 0; row < vertices; row++) {
            System.arraycopy(cells[row], 0, copy[row], 0, vertices);
        }
        return copy;
    }

    private void check(int vertex) {
        if (vertex < 0 || vertex >= vertices) {
            throw new IllegalArgumentException("vertex " + vertex + " is outside the graph");
        }
    }
}
