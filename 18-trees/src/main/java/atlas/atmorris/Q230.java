package atlas.atmorris;

/** LeetCode 230. Kth Smallest Element in a BST. */
public final class Q230 {

    private Q230() {
    }

    public static int kthSmallest(MorNode root, int k) {
        MorNode current = root;
        int seen = 0;
        while (current != null) {
            if (current.left == null) {
                seen++;
                if (seen == k) {
                    return current.value;
                }
                current = current.right;
            } else {
                MorNode last = current.left;
                while (last.right != null && last.right != current) {
                    last = last.right;
                }
                if (last.right == null) {
                    last.right = current;
                    current = current.left;
                } else {
                    last.right = null;
                    seen++;
                    if (seen == k) {
                        return current.value;
                    }
                    current = current.right;
                }
            }
        }
        return -1;
    }
}
