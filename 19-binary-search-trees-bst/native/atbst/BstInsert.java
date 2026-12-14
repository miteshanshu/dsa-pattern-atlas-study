package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/**
 * Insertion by descent, in the two forms the row compares, and the order that decides the shape.
 *
 * <p>An insert follows the same comparisons as a search and hangs the new node on the empty
 * reference where the search stopped, so the cost is the depth the descent reaches. The order
 * the values arrive in decides that depth: a sorted arrival makes a chain, and a mixed arrival
 * keeps the tree shallow.</p>
 */
public final class BstInsert {

    private final List<Integer> path = new ArrayList<>();
    private int steps;

    /** Inserts with a loop and returns the root, which only changes when the tree was empty. */
    public BstNode insert(BstNode root, int value) {
        BstNode fresh = new BstNode(value);
        if (root == null) {
            return fresh;
        }
        BstNode node = root;
        while (true) {
            steps++;
            path.add(node.value);
            if (value == node.value) {
                return root;
            }
            if (value < node.value) {
                if (node.left == null) {
                    node.left = fresh;
                    return root;
                }
                node = node.left;
            } else {
                if (node.right == null) {
                    node.right = fresh;
                    return root;
                }
                node = node.right;
            }
        }
    }

    /** The same insert written as a recursion, one call per comparison. */
    public BstNode insertRecursive(BstNode node, int value) {
        if (node == null) {
            return new BstNode(value);
        }
        steps++;
        path.add(node.value);
        if (value < node.value) {
            node.left = insertRecursive(node.left, value);
        } else if (value > node.value) {
            node.right = insertRecursive(node.right, value);
        }
        return node;
    }

    /** Builds a tree from the values in the order given, which is how a stream fills one. */
    public BstNode build(int[] values) {
        BstNode root = null;
        for (int value : values) {
            root = insert(root, value);
        }
        return root;
    }

    /** The values compared on the way to the empty reference where the value would hang. */
    public int[] pathTo(BstNode root, int value) {
        reset();
        BstNode node = root;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (value == node.value) {
                return path.stream().mapToInt(Integer::intValue).toArray();
            }
            node = value < node.value ? node.left : node.right;
        }
        return path.stream().mapToInt(Integer::intValue).toArray();
    }

    /** The values compared while a whole stream was inserted. */
    public int stepsFor(int[] values) {
        reset();
        build(values);
        return steps;
    }

    public int steps() {
        return steps;
    }

    public void reset() {
        steps = 0;
        path.clear();
    }
}
