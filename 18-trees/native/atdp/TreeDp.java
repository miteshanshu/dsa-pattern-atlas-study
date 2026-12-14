package atlas.atdp;

/**
 * Tree dynamic programming: every node returns a small table for its subtree, and the parent combines
 * the tables instead of asking the subtree anything again.
 */
public final class TreeDp {

    private int visits;
    private int states;

    public int visits() {
        return visits;
    }

    public int states() {
        return states;
    }

    /** The largest haul when no two joined houses may both be robbed. */
    public int rob(DpNode root) {
        visits = 0;
        states = 0;
        int[] answer = haul(root);
        return Math.max(answer[0], answer[1]);
    }

    private int[] haul(DpNode node) {
        if (node == null) {
            return new int[] {0, 0};
        }
        visits++;
        states++;
        int[] left = haul(node.left);
        int[] right = haul(node.right);
        int take = node.value + left[1] + right[1];
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[] {take, skip};
    }

    /** The fewest moves that leave one coin on every node, when the coins add up to the node count. */
    public int coins(DpNode root) {
        visits = 0;
        states = 0;
        moves = 0;
        excess(root);
        return moves;
    }

    private int moves;

    private int excess(DpNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        states++;
        int left = excess(node.left);
        int right = excess(node.right);
        moves += Math.abs(left) + Math.abs(right);
        return node.value + left + right - 1;
    }
}
