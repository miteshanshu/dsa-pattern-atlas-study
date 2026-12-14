package atlas.graphs;

import java.util.ArrayList;
import java.util.List;

/**
 * A graph held as one list of neighbours per vertex.
 *
 * <p>Every vertex owns a list, and the list holds only the vertices it is joined to, so the
 * space is the number of edges rather than the square of the vertex count. A walk of the
 * neighbours reads one list and costs its length; whether an edge exists costs a scan of one
 * list, because the list is the only place that answer lives.
 *
 * <p>A directed edge appears in the list of its tail and nowhere else, so a vertex carries an
 * out degree and an in degree. An undirected edge appears in both lists, one entry each way.
 */
public final class AdjacencyList {
    private final List<List<Integer>> rows;
    private final int[] entering;
    private int entries;

    public AdjacencyList(int vertices) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("the vertex count is required");
        }
        this.rows = new ArrayList<>(vertices);
        for (int vertex = 0; vertex < vertices; vertex++) {
            this.rows.add(new ArrayList<>());
        }
        this.entering = new int[vertices];
    }

    public int vertexCount() {
        return rows.size();
    }

    /** The number of stored entries: one per directed edge, two per undirected one. */
    public int edgeCount() {
        return entries;
    }

    public boolean hasEdge(int from, int to) {
        check(from);
        check(to);
        return rows.get(from).contains(to);
    }

    public void addEdge(int from, int to) {
        check(from);
        check(to);
        if (!rows.get(from).contains(to)) {
            rows.get(from).add(to);
            entering[to]++;
            entries++;
        }
    }

    public void addUndirectedEdge(int from, int to) {
        addEdge(from, to);
        addEdge(to, from);
    }

    /** A copy of the neighbours of one vertex, in the order they were added. */
    public List<Integer> neighbours(int vertex) {
        check(vertex);
        return List.copyOf(rows.get(vertex));
    }

    public int outDegree(int vertex) {
        check(vertex);
        return rows.get(vertex).size();
    }

    public int inDegree(int vertex) {
        check(vertex);
        return entering[vertex];
    }

    /** A copy of every row, so a caller cannot change the graph by accident. */
    public List<List<Integer>> rows() {
        List<List<Integer>> copy = new ArrayList<>(rows.size());
        for (List<Integer> row : rows) {
            copy.add(List.copyOf(row));
        }
        return copy;
    }

    private void check(int vertex) {
        if (vertex < 0 || vertex >= rows.size()) {
            throw new IllegalArgumentException("the vertex is outside the list");
        }
    }
}
