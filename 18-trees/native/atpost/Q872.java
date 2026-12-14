package atlas.atpost;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 872, Leaf-Similar Trees: two trees are alike when their leaves read the same. */
public final class Q872 {

    private Q872() {
    }

    public static boolean leafSimilar(PostNode first, PostNode second) {
        return leaves(first).equals(leaves(second));
    }

    private static List<Integer> leaves(PostNode root) {
        List<Integer> found = new ArrayList<>();
        collect(root, found);
        return found;
    }

    private static void collect(PostNode node, List<Integer> found) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            found.add(node.value);
            return;
        }
        collect(node.left, found);
        collect(node.right, found);
    }
}
