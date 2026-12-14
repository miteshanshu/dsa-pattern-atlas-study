package atlas.atbnd;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 199, Binary Tree Right Side View: the first value met at each depth from the right. */
public final class Q199 {

    private Q199() {
    }

    public static List<Integer> rightSideView(BndNode root) {
        List<Integer> found = new ArrayList<>();
        if (root != null) {
            walk(root, 0, found);
        }
        return found;
    }

    private static void walk(BndNode node, int depth, List<Integer> found) {
        if (node == null) {
            return;
        }
        if (depth == found.size()) {
            found.add(node.value);
        }
        walk(node.right, depth + 1, found);
        walk(node.left, depth + 1, found);
    }
}
