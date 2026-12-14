package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Connected components: an outer loop over the vertices and one walk per unvisited vertex.
 *
 * <p>The outer loop is what makes this a component question rather than a walk question. Each
 * vertex that has not been reached starts a new component, and the walk from it marks every
 * vertex that belongs with it, so the number of walks is the number of components and the set of
 * marks one walk leaves is one component.
 *
 * <p>The same answer comes from a disjoint set, which joins the ends of every edge and counts the
 * groups that are left. The two routes agree because a component is the set of vertices joined by
 * paths, and both say exactly that.
 */
public final class ConnectedComponents {
    private ConnectedComponents() {
    }

    /** The number of components: one walk per vertex that no earlier walk reached. */
    public static int count(AdjacencyList graph) {
        return sizes(graph).size();
    }

    /** A component id per vertex, numbered in the order the outer loop finds the components. */
    public static int[] labels(AdjacencyList graph) {
        require(graph);
        int vertices = graph.vertexCount();
        int[] label = new int[vertices];
        java.util.Arrays.fill(label, -1);
        int next = 0;
        for (int vertex = 0; vertex < vertices; vertex++) {
            if (label[vertex] != -1) {
                continue;
            }
            sweep(graph, vertex, label, next);
            next++;
        }
        return label;
    }

    /** The size of each component, in the order the outer loop finds them. */
    public static List<Integer> sizes(AdjacencyList graph) {
        int[] label = labels(graph);
        int count = 0;
        for (int id : label) {
            if (id + 1 > count) {
                count = id + 1;
            }
        }
        int[] size = new int[count];
        for (int id : label) {
            size[id]++;
        }
        List<Integer> out = new ArrayList<>(count);
        for (int value : size) {
            out.add(value);
        }
        return out;
    }

    /** The largest component size, which is the answer to how big the biggest group is. */
    public static int largest(AdjacencyList graph) {
        int best = 0;
        for (int size : sizes(graph)) {
            if (size > best) {
                best = size;
            }
        }
        return best;
    }

    /** The same count by a disjoint set over the edges, which joins rather than walks. */
    public static int countByUnionFind(AdjacencyList graph) {
        require(graph);
        DisjointSet set = new DisjointSet(graph.vertexCount());
        for (int vertex = 0; vertex < graph.vertexCount(); vertex++) {
            for (int next : graph.neighbours(vertex)) {
                set.union(vertex, next);
            }
        }
        return set.groupCount();
    }

    private static void sweep(AdjacencyList graph, int source, int[] label, int id) {
        Deque<Integer> queue = new ArrayDeque<>();
        label[source] = id;
        queue.addLast(source);
        while (!queue.isEmpty()) {
            int vertex = queue.pollFirst();
            for (int next : graph.neighbours(vertex)) {
                if (label[next] == -1) {
                    label[next] = id;
                    queue.addLast(next);
                }
            }
        }
    }

    private static void require(AdjacencyList graph) {
        if (graph == null) {
            throw new IllegalArgumentException("the graph is required");
        }
    }
}
