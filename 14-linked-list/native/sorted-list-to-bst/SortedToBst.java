public final class SortedToBst {
    public static final class Node {
        public int value;
        public Node left;
        public Node right;

        public Node(int value) {
            this.value = value;
        }
    }

    private SortedToBst() {
    }

    public static Node build(MidFind.Node head) {
        if (head == null) return null;
        MidFind.Node slow = head;
        MidFind.Node fast = head;
        MidFind.Node before = null;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            before = slow;
            slow = slow.next;
        }
        Node root = new Node(slow.value);
        if (before != null) {
            before.next = null;
            root.left = build(head);
        }
        root.right = build(slow.next);
        return root;
    }

    public static int height(Node root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public static void inorder(Node node, java.util.List<Integer> out) {
        if (node == null) return;
        inorder(node.left, out);
        out.add(node.value);
        inorder(node.right, out);
    }
}
