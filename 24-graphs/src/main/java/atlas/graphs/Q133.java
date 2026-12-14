package atlas.graphs;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/** 133. Clone Graph. */
public final class Q133 {
    private Q133() {
    }

    /** Copies the nodes and then copies the lists, so no copy points at an original. */
    public static Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        Map<Integer, Node> copies = new HashMap<>();
        Deque<Node> pending = new ArrayDeque<>();
        copies.put(node.val, new Node(node.val));
        pending.push(node);
        while (!pending.isEmpty()) {
            Node current = pending.pop();
            Node copy = copies.get(current.val);
            if (current.neighbors == null) {
                throw new IllegalArgumentException("a node needs a list");
            }
            for (Node next : current.neighbors) {
                if (next == null) {
                    throw new IllegalArgumentException("a neighbour is required");
                }
                if (!copies.containsKey(next.val)) {
                    copies.put(next.val, new Node(next.val));
                    pending.push(next);
                }
                copy.neighbors.add(copies.get(next.val));
            }
        }
        return copies.get(node.val);
    }
}
