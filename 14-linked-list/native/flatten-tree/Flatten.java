public final class Flatten {
    public static final class Node {
        public int value;
        public Node left;
        public Node right;

        public Node(int value) {
            this.value = value;
        }
    }

    public static void flatten(Node root) {
        flattenTree(root);
    }

    private static Node flattenTree(Node node) {
        if (node == null) return null;
        Node leftTail = flattenTree(node.left);
        Node rightTail = flattenTree(node.right);
        if (node.left != null) {
            leftTail.right = node.right;
            node.right = node.left;
            node.left = null;
        }
        if (rightTail != null) return rightTail;
        if (leftTail != null) return leftTail;
        return node;
    }
}
