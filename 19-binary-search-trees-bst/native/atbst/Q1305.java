package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 1305. All Elements in Two Binary Search Trees. */
public final class Q1305 {

    private Q1305() {
    }

    public static List<Integer> getAllElements(BstNode first, BstNode second) {
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        read(first, a);
        read(second, b);
        List<Integer> out = new ArrayList<>(a.size() + b.size());
        int i = 0;
        int j = 0;
        while (i < a.size() && j < b.size()) {
            out.add(a.get(i) <= b.get(j) ? a.get(i++) : b.get(j++));
        }
        while (i < a.size()) {
            out.add(a.get(i++));
        }
        while (j < b.size()) {
            out.add(b.get(j++));
        }
        return out;
    }

    private static void read(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        read(node.left, out);
        out.add(node.value);
        read(node.right, out);
    }
}
