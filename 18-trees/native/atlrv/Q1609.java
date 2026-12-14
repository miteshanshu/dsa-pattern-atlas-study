package atlas.atlrv;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 1609. Even Odd Tree. */
public final class Q1609 {

    private Q1609() {
    }

    public static boolean isEvenOddTree(LrvNode root) {
        if (root == null) {
            return true;
        }
        List<LrvNode> level = new ArrayList<>();
        level.add(root);
        int depth = 0;
        while (!level.isEmpty()) {
            Integer previous = null;
            for (LrvNode node : level) {
                int value = node.value;
                if (depth % 2 == 0) {
                    if (value % 2 == 0) {
                        return false;
                    }
                    if (previous != null && value <= previous) {
                        return false;
                    }
                } else {
                    if (value % 2 != 0) {
                        return false;
                    }
                    if (previous != null && value >= previous) {
                        return false;
                    }
                }
                previous = value;
            }
            List<LrvNode> next = new ArrayList<>();
            for (LrvNode node : level) {
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            level = next;
            depth++;
        }
        return true;
    }
}
