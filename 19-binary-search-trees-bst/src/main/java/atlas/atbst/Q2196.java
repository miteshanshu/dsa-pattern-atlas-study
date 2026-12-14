package atlas.atbst;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** LeetCode 2196. Create Binary Tree From Descriptions. */
public final class Q2196 {

    private Q2196() {
    }

    public static BstNode createBinaryTree(int[][] descriptions) {
        Map<Integer, BstNode> nodes = new HashMap<>();
        Set<Integer> children = new HashSet<>();
        for (int[] row : descriptions) {
            BstNode parent = nodes.computeIfAbsent(row[0], BstNode::new);
            BstNode child = nodes.computeIfAbsent(row[1], BstNode::new);
            children.add(row[1]);
            if (row[2] == 1) {
                parent.left = child;
            } else {
                parent.right = child;
            }
        }
        for (int[] row : descriptions) {
            if (!children.contains(row[0])) {
                return nodes.get(row[0]);
            }
        }
        return null;
    }
}
