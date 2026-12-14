package atlas.graphs;

import java.util.Arrays;
import java.util.List;

/** Prints the row's lesson and both practice problems. */
public final class AdjacencyListDemo {
    private AdjacencyListDemo() {
    }

    public static void main(String[] args) {
        AdjacencyList graph = new AdjacencyList(4);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(1, 2);
        graph.addUndirectedEdge(2, 3);
        System.out.println("vertices: " + graph.vertexCount());
        System.out.println("entries: " + graph.edgeCount());
        System.out.println("neighbours of 1: " + graph.neighbours(1));
        System.out.println("edge 0 to 3: " + graph.hasEdge(0, 3));
        System.out.println("out degree of 1: " + graph.outDegree(1));
        System.out.println("in degree of 1: " + graph.inDegree(1));
        System.out.println("q1971 first: "
                + Q1971.validPath(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}, 0, 2));
        System.out.println("q1971 second: "
                + Q1971.validPath(6, new int[][] {{0, 1}, {0, 2}, {3, 5}, {5, 4}, {4, 3}}, 0, 5));
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        one.neighbors.add(two);
        one.neighbors.add(four);
        two.neighbors.add(one);
        two.neighbors.add(three);
        three.neighbors.add(two);
        three.neighbors.add(four);
        four.neighbors.add(one);
        four.neighbors.add(three);
        Node copy = Q133.cloneGraph(one);
        System.out.println("q133 same value: " + (copy.val == one.val));
        System.out.println("q133 new node: " + (copy != one));
        System.out.println("q133 neighbours: " + copy.neighbors.size());
        List<List<Integer>> rows = graph.rows();
        System.out.println("row 2 of the copy: " + rows.get(2));
        System.out.println("rows of the copy: " + Arrays.toString(rows.toArray()));
    }
}
