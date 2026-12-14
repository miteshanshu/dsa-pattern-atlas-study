package atlas.attreedp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DpTest {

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

    static long sum(DpNode node) {
        if (node == null) {
            return 0;
        }
        return node.value + sum(node.left) + sum(node.right);
    }

    @Test
    void theSixNodeTreeNeedsTwoCameras() {
        TreeDp engine = new TreeDp();
        assertEquals(2, engine.minCameras(TreeDp.fromSlots(new Integer[] {1, 2, 3, 4, 5, 6})));
        assertEquals(6, engine.visits());
    }

    @Test
    void theFiveNodeTreeNeedsTwo() {
        TreeDp engine = new TreeDp();
        assertEquals(2, engine.minCameras(TreeDp.fromSlots(new Integer[] {1, 2, 3, 4, 5})));
        assertEquals(5, engine.visits());
    }

    @Test
    void aSingleNodeNeedsOne() {
        TreeDp engine = new TreeDp();
        assertEquals(1, engine.minCameras(new DpNode(1)));
        assertEquals(1, engine.visits());
    }

    @Test
    void anEmptyTreeNeedsNone() {
        TreeDp engine = new TreeDp();
        assertEquals(0, engine.minCameras(null));
    }

    @Test
    void theSubtreeSumsComeUpInPostorder() {
        TreeDp engine = new TreeDp();
        assertArrayEquals(new long[] {4, 5, 11, 6, 9, 21}, engine.subtreeSums(TreeDp.fromSlots(new Integer[] {1, 2, 3, 4, 5, 6})));
    }

    @Test
    void theBestSplitOfTheSixNodeTree() {
        TreeDp engine = new TreeDp();
        assertEquals(110, engine.maxProduct(TreeDp.fromSlots(new Integer[] {1, 2, 3, 4, 5, 6})));
        assertEquals(6, engine.splits());
        assertEquals(21, engine.total());
    }

    @Test
    void theCountersResetBetweenWalks() {
        TreeDp engine = new TreeDp();
        engine.minCameras(TreeDp.fromSlots(new Integer[] {1, 2, 3, 4, 5, 6}));
        engine.minCameras(new DpNode(1));
        assertEquals(1, engine.visits());
        assertEquals(1, engine.cameras());
    }

    @Test
    void theCamerasAgreeWithABruteForceOnRandomTrees() {
        Random random = new Random(1828);
        for (int round = 0; round < 120; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(9));
            DpNode tree = TreeDp.fromSlots(slots);
            if (tree == null || nodes(tree).size() > 9) {
                continue;
            }
            TreeDp engine = new TreeDp();
            assertEquals(bruteCameras(tree), engine.minCameras(tree));
        }
    }

    @Test
    void theProductAgreesWithAPlainReading() {
        Random random = new Random(1828);
        for (int round = 0; round < 150; round++) {
            Integer[] slots = randomSlots(random, 2 + random.nextInt(12));
            DpNode tree = TreeDp.fromSlots(slots);
            if (tree == null || nodes(tree).size() < 2) {
                continue;
            }
            TreeDp engine = new TreeDp();
            assertEquals(bruteProduct(tree), engine.maxProduct(tree));
        }
    }
}
