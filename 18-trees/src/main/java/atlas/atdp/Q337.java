package atlas.atdp;

/** LeetCode 337, House Robber III: the largest haul with no two joined houses taken. */
public final class Q337 {

    private Q337() {
    }

    public static int rob(DpNode root) {
        int[] answer = haul(root);
        return Math.max(answer[0], answer[1]);
    }

    private static int[] haul(DpNode node) {
        if (node == null) {
            return new int[] {0, 0};
        }
        int[] left = haul(node.left);
        int[] right = haul(node.right);
        int take = node.value + left[1] + right[1];
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[] {take, skip};
    }
}
