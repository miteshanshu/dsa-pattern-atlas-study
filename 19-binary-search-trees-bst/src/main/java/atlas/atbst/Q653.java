package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 653. Two Sum IV - Input is a BST. */
public final class Q653 {

    private Q653() {
    }

    /**
     * Whether two values of the tree add up to the target, decided on the order the tree promises.
     *
     * <p>The walk in order gives the values sorted, and a sorted list answers the question with two
     * pointers: the smallest and the largest are added, and the sum decides which pointer moves,
     * because a sum that is too small can only grow by moving the low pointer up.</p>
     */
    public static boolean findTarget(BstNode root, int k) {
        List<Integer> order = new ArrayList<>();
        collect(root, order);
        int low = 0;
        int high = order.size() - 1;
        while (low < high) {
            int sum = order.get(low) + order.get(high);
            if (sum == k) {
                return true;
            }
            if (sum < k) {
                low++;
            } else {
                high--;
            }
        }
        return false;
    }

    private static void collect(BstNode node, List<Integer> order) {
        if (node == null) {
            return;
        }
        collect(node.left, order);
        order.add(node.value);
        collect(node.right, order);
    }
}
