package atlas.atbld;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Building a tree from two of its traversals, with the position map that makes it one pass. */
public final class BldTree {

    private final Map<Integer, Integer> where = new HashMap<>();
    private int nodes;
    private int lookups;

    public int nodes() {
        return nodes;
    }

    public int lookups() {
        return lookups;
    }

    public int mapped() {
        return where.size();
    }

    /** The tree whose preorder and inorder are given, or null when both are empty. */
    public BldNode fromPreorderAndInorder(int[] preorder, int[] inorder) {
        nodes = 0;
        lookups = 0;
        where.clear();
        for (int at = 0; at < inorder.length; at++) {
            where.put(inorder[at], at);
        }
        return pre(preorder, 0, preorder.length - 1, 0, inorder.length - 1);
    }

    private BldNode pre(int[] preorder, int preStart, int preEnd, int inStart, int inEnd) {
        if (preStart > preEnd || inStart > inEnd) {
            return null;
        }
        int root = preorder[preStart];
        lookups++;
        int split = where.get(root);
        BldNode node = new BldNode(root);
        nodes++;
        int leftSize = split - inStart;
        node.left = pre(preorder, preStart + 1, preStart + leftSize, inStart, split - 1);
        node.right = pre(preorder, preStart + leftSize + 1, preEnd, split + 1, inEnd);
        return node;
    }

    /** The tree whose inorder and postorder are given, or null when both are empty. */
    public BldNode fromInorderAndPostorder(int[] inorder, int[] postorder) {
        nodes = 0;
        lookups = 0;
        where.clear();
        for (int at = 0; at < inorder.length; at++) {
            where.put(inorder[at], at);
        }
        return post(inorder, 0, inorder.length - 1, postorder, postorder.length - 1);
    }

    private BldNode post(int[] inorder, int inStart, int inEnd, int[] postorder, int postEnd) {
        if (inStart > inEnd || postEnd < 0) {
            return null;
        }
        int root = postorder[postEnd];
        lookups++;
        int split = where.get(root);
        BldNode node = new BldNode(root);
        nodes++;
        int rightSize = inEnd - split;
        node.right = post(inorder, split + 1, inEnd, postorder, postEnd - 1);
        node.left = post(inorder, inStart, split - 1, postorder, postEnd - rightSize - 1);
        return node;
    }

    /** The preorder of a tree, for checking a build. */
    public static int[] preorderOf(BldNode node) {
        List<Integer> out = new ArrayList<>();
        preWalk(node, out);
        return toArray(out);
    }

    private static void preWalk(BldNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        out.add(node.value);
        preWalk(node.left, out);
        preWalk(node.right, out);
    }

    /** The inorder of a tree, for checking a build. */
    public static int[] inorderOf(BldNode node) {
        List<Integer> out = new ArrayList<>();
        inWalk(node, out);
        return toArray(out);
    }

    private static void inWalk(BldNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        inWalk(node.left, out);
        out.add(node.value);
        inWalk(node.right, out);
    }

    /** The postorder of a tree, for checking a build. */
    public static int[] postorderOf(BldNode node) {
        List<Integer> out = new ArrayList<>();
        postWalk(node, out);
        return toArray(out);
    }

    private static void postWalk(BldNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        postWalk(node.left, out);
        postWalk(node.right, out);
        out.add(node.value);
    }

    /** The shape written out with its empty places, so two builds can be compared. */
    public static String shape(BldNode node) {
        if (node == null) {
            return "#";
        }
        return "(" + node.value + shape(node.left) + shape(node.right) + ")";
    }

    /** The tree written as the slot form, so it can be printed. */
    public static Integer[] slots(BldNode root) {
        List<BldNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            BldNode node = queue.get(at);
            int index = where.get(at);
            at++;
            while (values.size() <= index) {
                values.add(null);
            }
            values.set(index, node.value);
            if (node.left != null) {
                queue.add(node.left);
                where.add(2 * index + 1);
            }
            if (node.right != null) {
                queue.add(node.right);
                where.add(2 * index + 2);
            }
        }
        return values.toArray(new Integer[0]);
    }

    /** The tree written back from the queue form, which is how the problems state an answer. */
    public static BldNode fromQueue(Integer[] queue) {
        if (queue.length == 0 || queue[0] == null) {
            return null;
        }
        BldNode root = new BldNode(queue[0]);
        Deque<BldNode> open = new ArrayDeque<>();
        open.add(root);
        int at = 1;
        while (!open.isEmpty() && at < queue.length) {
            BldNode node = open.poll();
            Integer leftValue = queue[at++];
            if (leftValue != null) {
                node.left = new BldNode(leftValue);
                open.add(node.left);
            }
            if (at < queue.length) {
                Integer rightValue = queue[at++];
                if (rightValue != null) {
                    node.right = new BldNode(rightValue);
                    open.add(node.right);
                }
            }
        }
        return root;
    }

    private static int[] toArray(List<Integer> values) {
        int[] out = new int[values.size()];
        for (int at = 0; at < out.length; at++) {
            out[at] = values.get(at);
        }
        return out;
    }
}
