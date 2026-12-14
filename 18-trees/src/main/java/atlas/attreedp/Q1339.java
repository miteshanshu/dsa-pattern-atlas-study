package atlas.attreedp;

/** LeetCode 1339. Maximum Product of Splitted Binary Tree. */
public final class Q1339 {

    private static long whole;
    private static long best;

    private Q1339() {
    }

    public static int maxProduct(DpNode root) {
        whole = sum(root);
        best = 0;
        gather(root);
        return (int) (best % 1000000007L);
    }

    private static long sum(DpNode node) {
        if (node == null) {
            return 0;
        }
        return node.value + sum(node.left) + sum(node.right);
    }

    private static long gather(DpNode node) {
        if (node == null) {
            return 0;
        }
        long below = node.value + gather(node.left) + gather(node.right);
        long product = below * (whole - below);
        if (product > best) {
            best = product;
        }
        return below;
    }
}
