package atlas.atvrt;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 662, Maximum Width of Binary Tree: the widest level measured between its ends. */
public final class Q662 {

    private Q662() {
    }

    public static int widthOfBinaryTree(VrtNode root) {
        if (root == null) {
            return 0;
        }
        int best = 0;
        List<VrtNode> level = new ArrayList<>();
        List<Long> places = new ArrayList<>();
        level.add(root);
        places.add(0L);
        while (!level.isEmpty()) {
            best = Math.max(best, (int) (places.get(places.size() - 1) - places.get(0) + 1));
            List<VrtNode> next = new ArrayList<>();
            List<Long> nextPlaces = new ArrayList<>();
            for (int at = 0; at < level.size(); at++) {
                VrtNode node = level.get(at);
                long place = places.get(at) - places.get(0);
                if (node.left != null) {
                    next.add(node.left);
                    nextPlaces.add(2 * place);
                }
                if (node.right != null) {
                    next.add(node.right);
                    nextPlaces.add(2 * place + 1);
                }
            }
            level = next;
            places = nextPlaces;
        }
        return best;
    }
}
