package atlas.attreedp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DpPracticeTest {

    static Integer[] randomSlots(Random random, int size) {
        Integer[] slots = new Integer[size];
        int next = 1;
        slots[0] = next++;
        for (int i = 1; i < size; i++) {
            int parent = (i - 1) / 2;
            if (slots[parent] == null || random.nextInt(3) == 0) {
                slots[i] = null;
            } else {
                slots[i] = next++;
            }
        }
        return slots;
    }

    static List<DpNode> nodes(DpNode root) {
        List<DpNode> out = new ArrayList<>();
        walk(root, out);
        return out;
    }

    static void walk(DpNode node, List<DpNode> out) {
        if (node == null) {
            return;
        }
        out.add(node);
        walk(node.left, out);
        walk(node.right, out);
    }

    static long sum(DpNode node) {
        if (node == null) {
            return 0;
        }
        return node.value + sum(node.left) + sum(node.right);
    }

    static int bruteCameras(DpNode root) {
        List<DpNode> all = nodes(root);
        int best = Integer.MAX_VALUE;
        for (int mask = 0; mask < (1 << all.size()); mask++) {
            boolean ok = true;
            for (int at = 0; at < all.size() && ok; at++) {
                DpNode node = all.get(at);
                boolean watched = (mask & (1 << at)) != 0;
                for (int other = 0; other < all.size() && !watched; other++) {
                    if ((mask & (1 << other)) == 0) {
                        continue;
                    }
                    DpNode camera = all.get(other);
                    if (camera == node || camera.left == node || camera.right == node || node.left == camera
                            || node.right == camera) {
                        watched = true;
                    }
                }
                ok = watched;
            }
            if (ok) {
                best = Math.min(best, Integer.bitCount(mask));
            }
        }
        return best;
    }

    static long bruteProduct(DpNode root) {
        long whole = sum(root);
        long best = 0;
        for (DpNode node : nodes(root)) {
            if (node == root) {
                continue;
            }
            long below = sum(node);
            best = Math.max(best, below * (whole - below));
        }
        return best;
    }

    @Test
    void problem968FirstExample() {
        assertEquals(1, Q968.minCameraCover(TreeDp.fromQueue(new Integer[] {0, 0, null, 0, 0})));
    }

    @Test
    void problem968SecondExample() {
        assertEquals(2, Q968.minCameraCover(TreeDp.fromQueue(new Integer[] {0, 0, null, 0, null, 0, null, null, 0})));
    }

    @Test
    void problem968OnAChainOfThree() {
        assertEquals(1, Q968.minCameraCover(TreeDp.fromQueue(new Integer[] {0, 0, null, 0})));
    }

    @Test
    void problem1339FirstExample() {
        assertEquals(110, Q1339.maxProduct(TreeDp.fromSlots(new Integer[] {1, 2, 3, 4, 5, 6})));
    }

    @Test
    void problem1339SecondExample() {
        assertEquals(90, Q1339.maxProduct(TreeDp.fromQueue(new Integer[] {1, null, 2, 3, 4, null, null, 5, 6})));
    }

    @Test
    void problem1339OnTwoNodes() {
        assertEquals(6, Q1339.maxProduct(TreeDp.fromQueue(new Integer[] {2, 3})));
    }

    @Test
    void bothProblemsAgreeWithABruteForceOnRandomTrees() {
        Random random = new Random(1828);
        for (int round = 0; round < 200; round++) {
            Integer[] slots = randomSlots(random, 2 + random.nextInt(9));
            DpNode tree = TreeDp.fromSlots(slots);
            if (tree == null) {
                continue;
            }
            List<DpNode> all = nodes(tree);
            if (all.size() > 9) {
                continue;
            }
            assertEquals(bruteCameras(tree), Q968.minCameraCover(tree));
            assertEquals(bruteProduct(tree), Q1339.maxProduct(tree));
        }
    }
}
