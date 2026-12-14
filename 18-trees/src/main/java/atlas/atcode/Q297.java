package atlas.atcode;

import java.util.ArrayDeque;
import java.util.Deque;

/** LeetCode 297. Serialize and Deserialize Binary Tree. */
public final class Q297 {

    private Q297() {
    }

    public static String serialize(CodeNode root) {
        StringBuilder out = new StringBuilder();
        write(root, out);
        return out.toString();
    }

    private static void write(CodeNode node, StringBuilder out) {
        if (out.length() > 0) {
            out.append(',');
        }
        if (node == null) {
            out.append('#');
            return;
        }
        out.append(node.value);
        write(node.left, out);
        write(node.right, out);
    }

    public static CodeNode deserialize(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        Deque<String> parts = new ArrayDeque<>();
        for (String part : data.split(",")) {
            parts.add(part);
        }
        return read(parts);
    }

    private static CodeNode read(Deque<String> parts) {
        String part = parts.poll();
        if (part == null || part.equals("#")) {
            return null;
        }
        CodeNode node = new CodeNode(Integer.parseInt(part));
        node.left = read(parts);
        node.right = read(parts);
        return node;
    }
}
