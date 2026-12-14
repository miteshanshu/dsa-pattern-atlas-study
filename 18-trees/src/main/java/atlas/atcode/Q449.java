package atlas.atcode;

/** LeetCode 449. Serialize and Deserialize BST. */
public final class Q449 {

    private static int[] values;
    private static int at;

    private Q449() {
    }

    /** The preorder of a search tree, which is enough to rebuild it because the values are ordered. */
    public static String serialize(CodeNode root) {
        StringBuilder out = new StringBuilder();
        write(root, out);
        return out.toString();
    }

    private static void write(CodeNode node, StringBuilder out) {
        if (node == null) {
            return;
        }
        if (out.length() > 0) {
            out.append(',');
        }
        out.append(node.value);
        write(node.left, out);
        write(node.right, out);
    }

    /** Rebuilds the tree from the preorder alone, using the search order as the bounds. */
    public static CodeNode deserialize(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        String[] parts = data.split(",");
        values = new int[parts.length];
        for (int index = 0; index < parts.length; index++) {
            values[index] = Integer.parseInt(parts[index]);
        }
        at = 0;
        return build(Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static CodeNode build(int low, int high) {
        if (at >= values.length || values[at] < low || values[at] > high) {
            return null;
        }
        int value = values[at++];
        CodeNode node = new CodeNode(value);
        node.left = build(low, value);
        node.right = build(value, high);
        return node;
    }
}
