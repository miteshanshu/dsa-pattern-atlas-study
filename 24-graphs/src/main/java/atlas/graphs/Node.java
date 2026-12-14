package atlas.graphs;

import java.util.ArrayList;
import java.util.List;

/** One vertex of a graph given as lists, in the shape the judge hands over. */
public final class Node {
    public int val;
    public List<Node> neighbors;

    public Node() {
        this(0);
    }

    public Node(int val) {
        this.val = val;
        this.neighbors = new ArrayList<>();
    }

    public Node(int val, List<Node> neighbors) {
        this.val = val;
        this.neighbors = neighbors == null ? new ArrayList<>() : neighbors;
    }
}
