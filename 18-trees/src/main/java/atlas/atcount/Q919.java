package atlas.atcount;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 919. Complete Binary Tree Inserter. */
public final class Q919 {

    private final CountNode root;
    private final List<CountNode> open = new ArrayList<>();

    public Q919(CountNode root) {
        this.root = root;
        List<CountNode> all = new ArrayList<>();
        all.add(root);
        for (int at = 0; at < all.size(); at++) {
            CountNode node = all.get(at);
            if (node == null) {
                continue;
            }
            if (node.left == null || node.right == null) {
                open.add(node);
            }
            all.add(node.left);
            all.add(node.right);
        }
    }

    public int insert(int value) {
        CountNode node = new CountNode(value);
        while (!open.isEmpty() && open.get(0).left != null && open.get(0).right != null) {
            open.remove(0);
        }
        CountNode parent = open.get(0);
        if (parent.left == null) {
            parent.left = node;
        } else {
            parent.right = node;
        }
        open.add(node);
        return parent.value;
    }

    public CountNode get_root() {
        return root;
    }
}
