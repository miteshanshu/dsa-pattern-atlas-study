package atlas.atdp;

/** LeetCode 979, Distribute Coins in Binary Tree: the fewest moves that leave one coin per node. */
public final class Q979 {

    private int moves;

    public int distributeCoins(DpNode root) {
        moves = 0;
        excess(root);
        return moves;
    }

    private int excess(DpNode node) {
        if (node == null) {
            return 0;
        }
        int left = excess(node.left);
        int right = excess(node.right);
        moves += Math.abs(left) + Math.abs(right);
        return node.value + left + right - 1;
    }
}
