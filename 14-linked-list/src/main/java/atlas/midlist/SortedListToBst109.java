package atlas.midlist;

public final class SortedListToBst109 {
    public static final class BstNode {
        public int value;
        public BstNode left;
        public BstNode right;

        public BstNode(int value) {
            this.value = value;
        }
    }

    private SortedListToBst109() {
    }

    public static BstNode build(MidNode head) {
        if (head == null) return null;
        MidNode slow = head;
        MidNode fast = head;
        MidNode before = null;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            before = slow;
            slow = slow.next;
        }
        BstNode root = new BstNode(slow.value);
        if (before != null) {
            before.next = null;
            root.left = build(head);
        }
        root.right = build(slow.next);
        return root;
    }

    public static int[] preorder(BstNode root) {
        java.util.List<Integer> out = new java.util.ArrayList<>();
        walk(root, out);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) values[i] = out.get(i);
        return values;
    }

    public static int height(BstNode root) {
        if (root == null) return 0;
        int left = height(root.left);
        int right = height(root.right);
        return 1 + Math.max(left, right);
    }

    private static void walk(BstNode node, java.util.List<Integer> out) {
        if (node == null) return;
        out.add(node.value);
        walk(node.left, out);
        walk(node.right, out);
    }
}
