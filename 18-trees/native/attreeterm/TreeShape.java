package atlas.attreeterm;

import java.util.ArrayList;
import java.util.List;

/**
 * The vocabulary of a binary tree read from one walk: the root, the parents, the children, the
 * leaves, the depth of a node and the height of a node or of the whole tree.
 */
public final class TreeShape {

    private final TreeNode root;
    private int nodes;
    private int leaves;
    private int height = -1;
    private int steps;

    public TreeShape(TreeNode root) {
        this.root = root;
    }

    public TreeNode root() {
        return root;
    }

    /** One walk that counts the nodes, the leaves and the height, one step per node. */
    public void measure() {
        nodes = 0;
        leaves = 0;
        height = -1;
        steps = 0;
        walk(root, 0);
    }

    private void walk(TreeNode node, int depth) {
        if (node == null) {
            return;
        }
        nodes++;
        steps++;
        if (depth > height) {
            height = depth;
        }
        if (node.left == null && node.right == null) {
            leaves++;
        }
        walk(node.left, depth + 1);
        walk(node.right, depth + 1);
    }

    public int nodes() {
        return nodes;
    }

    public int leaves() {
        return leaves;
    }

    /** The longest path from the root down to a leaf, in edges; -1 for an empty tree. */
    public int height() {
        return height;
    }

    public int steps() {
        return steps;
    }

    /** How many edges lie between the root and the node holding this value. */
    public int depthOf(int value) {
        int found = depth(root, value, 0);
        if (found < 0) {
            throw new IllegalArgumentException("no node with value " + value);
        }
        return found;
    }

    private int depth(TreeNode node, int value, int depth) {
        if (node == null) {
            return -1;
        }
        if (node.value == value) {
            return depth;
        }
        int left = depth(node.left, value, depth + 1);
        return left >= 0 ? left : depth(node.right, value, depth + 1);
    }

    /** The longest path from this node down to a leaf, in edges; a leaf has height zero. */
    public int heightOf(int value) {
        TreeNode node = find(root, value);
        if (node == null) {
            throw new IllegalArgumentException("no node with value " + value);
        }
        return heightOf(node);
    }

    private int heightOf(TreeNode node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(heightOf(node.left), heightOf(node.right));
    }

    /** The value above this one, or -1 when the value is the root. */
    public int parentOf(int value) {
        if (root != null && root.value == value) {
            return -1;
        }
        TreeNode above = parent(root, value);
        if (above == null) {
            throw new IllegalArgumentException("no node with value " + value);
        }
        return above.value;
    }

    private TreeNode parent(TreeNode node, int value) {
        if (node == null) {
            return null;
        }
        if ((node.left != null && node.left.value == value) || (node.right != null && node.right.value == value)) {
            return node;
        }
        TreeNode found = parent(node.left, value);
        return found != null ? found : parent(node.right, value);
    }

    /** The values below this one, the left child first. */
    public List<Integer> childrenOf(int value) {
        TreeNode node = find(root, value);
        if (node == null) {
            throw new IllegalArgumentException("no node with value " + value);
        }
        List<Integer> below = new ArrayList<>();
        if (node.left != null) {
            below.add(node.left.value);
        }
        if (node.right != null) {
            below.add(node.right.value);
        }
        return below;
    }

    /** The values with no children, in the order the walk meets them. */
    public List<Integer> leavesInWalkOrder() {
        List<Integer> found = new ArrayList<>();
        collectLeaves(root, found);
        return found;
    }

    private void collectLeaves(TreeNode node, List<Integer> found) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            found.add(node.value);
            return;
        }
        collectLeaves(node.left, found);
        collectLeaves(node.right, found);
    }

    private TreeNode find(TreeNode node, int value) {
        if (node == null) {
            return null;
        }
        if (node.value == value) {
            return node;
        }
        TreeNode found = find(node.left, value);
        return found != null ? found : find(node.right, value);
    }
}
