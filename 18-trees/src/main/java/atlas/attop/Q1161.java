package atlas.attop;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 1161, Maximum Level Sum of a Binary Tree: the smallest level with the largest sum. */
public final class Q1161 {

    private Q1161() {
    }

    public static int maxLevelSum(TopNode root) {
        if (root == null) {
            return 0;
        }
        int best = Integer.MIN_VALUE;
        int bestLevel = 1;
        int level = 1;
        List<TopNode> current = new ArrayList<>();
        current.add(root);
        while (!current.isEmpty()) {
            int sum = 0;
            List<TopNode> next = new ArrayList<>();
            for (TopNode node : current) {
                sum += node.value;
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            if (sum > best) {
                best = sum;
                bestLevel = level;
            }
            current = next;
            level++;
        }
        return bestLevel;
    }
}
