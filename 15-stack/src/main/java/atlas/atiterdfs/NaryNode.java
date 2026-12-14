package atlas.atiterdfs;

import java.util.ArrayList;
import java.util.List;

/** An n-ary tree node, plus the level-order builder the official examples are written in. */
public final class NaryNode {
    public final int val;
    public final List<NaryNode> children = new ArrayList<>();

    public NaryNode(int val) {
        this.val = val;
    }

    /**
     * Builds an n-ary tree from LeetCode's level-order form, where every null ends a node's children
     * and the children themselves follow in the same form.
     */
    public static NaryNode of(Integer... level) {
        if (level.length == 0 || level[0] == null) {
            return null;
        }
        NaryNode root = new NaryNode(level[0]);
        List<NaryNode> queue = new ArrayList<>();
        queue.add(root);
        int head = 0;
        int i = 1;
        while (i < level.length && head < queue.size()) {
            NaryNode parent = queue.get(head++);
            if (i < level.length && level[i] == null) {
                i++;
            }
            while (i < level.length && level[i] != null) {
                NaryNode child = new NaryNode(level[i]);
                parent.children.add(child);
                queue.add(child);
                i++;
            }
        }
        return root;
    }

    public static int size(NaryNode root) {
        if (root == null) {
            return 0;
        }
        int total = 1;
        for (NaryNode child : root.children) {
            total += size(child);
        }
        return total;
    }
}
