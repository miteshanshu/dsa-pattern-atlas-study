package atlas.atcode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** Writing a tree out as text and reading it back, by a depth-first walk and by a level walk. */
public final class Codec {

    private int tokens;
    private int visits;

    public int tokens() {
        return tokens;
    }

    public int visits() {
        return visits;
    }

    /** The tree written in preorder, with a marker for every empty child. */
    public String serializeDfs(CodeNode root) {
        tokens = 0;
        visits = 0;
        StringBuilder out = new StringBuilder();
        write(root, out);
        return out.toString();
    }

    private void write(CodeNode node, StringBuilder out) {
        if (out.length() > 0) {
            out.append(',');
        }
        if (node == null) {
            out.append('#');
            tokens++;
            return;
        }
        visits++;
        out.append(node.value);
        tokens++;
        write(node.left, out);
        write(node.right, out);
    }

    /** The tree read back from the preorder form, taking one token per step. */
    public CodeNode deserializeDfs(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        Deque<String> parts = new ArrayDeque<>();
        for (String part : text.split(",")) {
            parts.add(part);
        }
        return read(parts);
    }

    private CodeNode read(Deque<String> parts) {
        String part = parts.poll();
        if (part == null || part.equals("#")) {
            return null;
        }
        CodeNode node = new CodeNode(Integer.parseInt(part));
        node.left = read(parts);
        node.right = read(parts);
        return node;
    }

    /** The tree written level by level, with a marker for each missing child and the tail trimmed. */
    public String serializeBfs(CodeNode root) {
        tokens = 0;
        visits = 0;
        if (root == null) {
            return "#";
        }
        List<String> out = new ArrayList<>();
        List<CodeNode> open = new ArrayList<>();
        open.add(root);
        for (int at = 0; at < open.size(); at++) {
            CodeNode node = open.get(at);
            if (node == null) {
                out.add("#");
                tokens++;
                continue;
            }
            visits++;
            out.add(String.valueOf(node.value));
            tokens++;
            open.add(node.left);
            open.add(node.right);
        }
        int end = out.size();
        while (end > 1 && out.get(end - 1).equals("#")) {
            end--;
        }
        StringBuilder text = new StringBuilder();
        for (int at = 0; at < end; at++) {
            if (at > 0) {
                text.append(',');
            }
            text.append(out.get(at));
        }
        return text.toString();
    }

    /** The tree read back from the level form. */
    public CodeNode deserializeBfs(String text) {
        if (text == null || text.isEmpty() || text.equals("#")) {
            return null;
        }
        String[] parts = text.split(",");
        CodeNode root = new CodeNode(Integer.parseInt(parts[0]));
        Deque<CodeNode> open = new ArrayDeque<>();
        open.add(root);
        int at = 1;
        while (!open.isEmpty() && at < parts.length) {
            CodeNode node = open.poll();
            if (at < parts.length && !parts[at].equals("#")) {
                node.left = new CodeNode(Integer.parseInt(parts[at]));
                open.add(node.left);
            }
            at++;
            if (at < parts.length && !parts[at].equals("#")) {
                node.right = new CodeNode(Integer.parseInt(parts[at]));
                open.add(node.right);
            }
            at++;
        }
        return root;
    }

    /** The shape of a tree, so two trees can be compared. */
    public static String shape(CodeNode node) {
        if (node == null) {
            return "#";
        }
        return "(" + node.value + shape(node.left) + shape(node.right) + ")";
    }

    /** The slot form written back as references. */
    public static CodeNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        CodeNode[] built = new CodeNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            CodeNode node = new CodeNode(slots[index]);
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length) {
                node.left = built[left];
            }
            if (right < slots.length) {
                node.right = built[right];
            }
            built[index] = node;
        }
        return built[0];
    }

    /** A search tree built by inserting the values in order, which is how the second problem states one. */
    public static CodeNode searchTree(int[] values) {
        CodeNode root = null;
        for (int value : values) {
            root = insert(root, value);
        }
        return root;
    }

    private static CodeNode insert(CodeNode node, int value) {
        if (node == null) {
            return new CodeNode(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }
        return node;
    }
}
