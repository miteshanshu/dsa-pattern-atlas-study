package atlas.atpre;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 257, Binary Tree Paths: every root-to-leaf path written out with arrows. */
public final class Q257 {

    private Q257() {
    }

    /** One string per leaf, holding the values from the root down to it. */
    public static List<String> binaryTreePaths(PreNode root) {
        List<String> paths = new ArrayList<>();
        build(root, "", paths);
        return paths;
    }

    private static void build(PreNode node, String sofar, List<String> paths) {
        if (node == null) {
            return;
        }
        String here = sofar.isEmpty() ? Integer.toString(node.value) : sofar + "->" + node.value;
        if (node.left == null && node.right == null) {
            paths.add(here);
            return;
        }
        build(node.left, here, paths);
        build(node.right, here, paths);
    }
}
