package atlas.graphs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * A graph of labelled vertices and the edges between them, directed or undirected.
 *
 * <p>The two parts of a graph are its vertices and its edges. An undirected edge joins two
 * vertices and can be walked either way, so it counts once towards the degree of each end. A
 * directed edge leaves one vertex and enters another, so every vertex carries two counts: the
 * edges leaving it and the edges entering it. A self-loop is an edge whose two ends are the same
 * vertex, and it contributes two ends to an undirected degree.
 */
public final class Graph {
    private final boolean directed;
    private final Map<String, Set<String>> neighbours = new LinkedHashMap<>();
    private final Map<String, Integer> inDegree = new LinkedHashMap<>();
    private final Map<String, Integer> outDegree = new LinkedHashMap<>();
    private final List<String[]> edges = new ArrayList<>();

    public Graph(boolean directed) {
        this.directed = directed;
    }

    public boolean isDirected() {
        return directed;
    }

    public void addVertex(String label) {
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("the vertex label is required");
        }
        neighbours.computeIfAbsent(label, key -> new LinkedHashSet<>());
        inDegree.putIfAbsent(label, 0);
        outDegree.putIfAbsent(label, 0);
    }

    public void addEdge(String from, String to) {
        addVertex(from);
        addVertex(to);
        if (hasEdge(from, to)) {
            return;
        }
        edges.add(new String[] {from, to});
        neighbours.get(from).add(to);
        outDegree.merge(from, 1, Integer::sum);
        inDegree.merge(to, 1, Integer::sum);
        if (!directed) {
            neighbours.get(to).add(from);
            outDegree.merge(to, 1, Integer::sum);
            inDegree.merge(from, 1, Integer::sum);
        }
    }

    public boolean hasEdge(String from, String to) {
        Set<String> out = neighbours.get(from);
        return out != null && out.contains(to);
    }

    public int vertexCount() {
        return neighbours.size();
    }

    public int edgeCount() {
        return edges.size();
    }

    public Set<String> vertices() {
        return Collections.unmodifiableSet(neighbours.keySet());
    }

    public Set<String> neighbours(String label) {
        Set<String> out = neighbours.get(label);
        if (out == null) {
            throw new IllegalArgumentException("unknown vertex " + label);
        }
        return Collections.unmodifiableSet(out);
    }

    public int outDegree(String label) {
        return count(outDegree, label);
    }

    public int inDegree(String label) {
        return count(inDegree, label);
    }

    public int degree(String label) {
        if (directed) {
            throw new IllegalStateException(
                    "a directed graph has an in degree and an out degree, not one degree");
        }
        return count(outDegree, label);
    }

    public List<String[]> edges() {
        List<String[]> copy = new ArrayList<>();
        for (String[] edge : edges) {
            copy.add(new String[] {edge[0], edge[1]});
        }
        return Collections.unmodifiableList(copy);
    }

    private static int count(Map<String, Integer> counts, String label) {
        Integer found = counts.get(label);
        if (found == null) {
            throw new IllegalArgumentException("unknown vertex " + label);
        }
        return found;
    }
}
