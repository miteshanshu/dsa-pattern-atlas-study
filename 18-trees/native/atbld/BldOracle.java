package atlas.atbld;

/** The same builds read without a position map, so no answer comes from the row's own helper. */
public final class BldOracle {

    private BldOracle() {
    }

    /** The shape of the tree whose preorder and inorder are given, found by scanning the inorder each time. */
    public static String fromPreorderAndInorder(int[] preorder, int[] inorder) {
        return pre(preorder, 0, preorder.length - 1, inorder, 0, inorder.length - 1);
    }

    private static String pre(int[] preorder, int preStart, int preEnd, int[] inorder, int inStart, int inEnd) {
        if (preStart > preEnd || inStart > inEnd) {
            return "#";
        }
        int root = preorder[preStart];
        int split = -1;
        for (int at = inStart; at <= inEnd; at++) {
            if (inorder[at] == root) {
                split = at;
            }
        }
        if (split < 0) {
            return "!";
        }
        int leftSize = split - inStart;
        return "(" + root
                + pre(preorder, preStart + 1, preStart + leftSize, inorder, inStart, split - 1)
                + pre(preorder, preStart + leftSize + 1, preEnd, inorder, split + 1, inEnd) + ")";
    }

    /** The shape of the tree whose inorder and postorder are given, found by scanning the inorder each time. */
    public static String fromInorderAndPostorder(int[] inorder, int[] postorder) {
        return post(inorder, 0, inorder.length - 1, postorder, postorder.length - 1);
    }

    private static String post(int[] inorder, int inStart, int inEnd, int[] postorder, int postEnd) {
        if (inStart > inEnd || postEnd < 0) {
            return "#";
        }
        int root = postorder[postEnd];
        int split = -1;
        for (int at = inStart; at <= inEnd; at++) {
            if (inorder[at] == root) {
                split = at;
            }
        }
        if (split < 0) {
            return "!";
        }
        int rightSize = inEnd - split;
        return "(" + root
                + post(inorder, inStart, split - 1, postorder, postEnd - rightSize - 1)
                + post(inorder, split + 1, inEnd, postorder, postEnd - 1) + ")";
    }

    /** The preorder of a tree read from the slot form. */
    public static int[] preorderOf(Integer[] slots) {
        StringBuilder out = new StringBuilder();
        preWalk(slots, 0, out);
        return read(out);
    }

    private static void preWalk(Integer[] slots, int index, StringBuilder out) {
        if (index >= slots.length || slots[index] == null) {
            return;
        }
        out.append(slots[index]).append(' ');
        preWalk(slots, 2 * index + 1, out);
        preWalk(slots, 2 * index + 2, out);
    }

    /** The inorder of a tree read from the slot form. */
    public static int[] inorderOf(Integer[] slots) {
        StringBuilder out = new StringBuilder();
        inWalk(slots, 0, out);
        return read(out);
    }

    private static void inWalk(Integer[] slots, int index, StringBuilder out) {
        if (index >= slots.length || slots[index] == null) {
            return;
        }
        inWalk(slots, 2 * index + 1, out);
        out.append(slots[index]).append(' ');
        inWalk(slots, 2 * index + 2, out);
    }

    /** The postorder of a tree read from the slot form. */
    public static int[] postorderOf(Integer[] slots) {
        StringBuilder out = new StringBuilder();
        postWalk(slots, 0, out);
        return read(out);
    }

    private static void postWalk(Integer[] slots, int index, StringBuilder out) {
        if (index >= slots.length || slots[index] == null) {
            return;
        }
        postWalk(slots, 2 * index + 1, out);
        postWalk(slots, 2 * index + 2, out);
        out.append(slots[index]).append(' ');
    }

    private static int[] read(StringBuilder text) {
        String trimmed = text.toString().trim();
        if (trimmed.isEmpty()) {
            return new int[0];
        }
        String[] parts = trimmed.split(" ");
        int[] out = new int[parts.length];
        for (int at = 0; at < parts.length; at++) {
            out[at] = Integer.parseInt(parts[at]);
        }
        return out;
    }

    /** The shape of a tree read from the slot form. */
    public static String shape(Integer[] slots) {
        return shapeAt(slots, 0);
    }

    private static String shapeAt(Integer[] slots, int index) {
        if (index >= slots.length || slots[index] == null) {
            return "#";
        }
        return "(" + slots[index] + shapeAt(slots, 2 * index + 1) + shapeAt(slots, 2 * index + 2) + ")";
    }
}
