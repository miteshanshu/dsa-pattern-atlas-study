package atlas.atbtm;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 1302. Deepest Leaves Sum. */
public final class Q1302 {

    private Q1302() {
    }

    public static int deepestLeavesSum(BtmNode root) {
        if (root == null) {
            return 0;
        }
        List<BtmNode> level = new ArrayList<>();
        level.add(root);
        int sum = 0;
        while (!level.isEmpty()) {
            int total = 0;
            List<BtmNode> next = new ArrayList<>();
            for (BtmNode node : level) {
                total += node.value;
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            sum = total;
            level = next;
        }
        return sum;
    }
}
