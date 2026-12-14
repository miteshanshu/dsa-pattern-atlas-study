package atlas.atstack2;

import java.util.ArrayDeque;
import java.util.Deque;

/** 2331 Evaluate Boolean Binary Tree: children before parent, so a postfix order and one value stack. */
public final class Q2331 {
    private Q2331() {
    }

    public static boolean evaluateTree(BoolNode root) {
        Deque<BoolNode> order = new ArrayDeque<>();
        Deque<BoolNode> work = new ArrayDeque<>();
        work.push(root);
        while (!work.isEmpty()) {
            BoolNode node = work.pop();
            order.push(node);
            if (node.left != null) {
                work.push(node.left);
                work.push(node.right);
            }
        }
        Deque<Boolean> values = new ArrayDeque<>();
        while (!order.isEmpty()) {
            BoolNode node = order.pop();
            if (node.left == null) {
                values.push(node.val == 1);
            } else {
                boolean right = values.pop();
                boolean left = values.pop();
                values.push(node.val == 2 ? left || right : left && right);
            }
        }
        return values.pop();
    }
}
