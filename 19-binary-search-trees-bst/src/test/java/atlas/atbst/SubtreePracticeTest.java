package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings: the largest search subtree by sum, and the cameras on a tree. */
class SubtreePracticeTest {

    private static List<BstNode> nodes(BstNode root, List<BstNode> out) {
        if (root == null) {
            return out;
        }
        out.add(root);
        nodes(root.left, out);
        nodes(root.right, out);
        return out;
    }

    private static boolean covered(BstNode node, java.util.Set<BstNode> cameras) {
        if (cameras.contains(node)) {
            return true;
        }
        if (node.left != null && cameras.contains(node.left)) {
            return true;
        }
        if (node.right != null && cameras.contains(node.right)) {
            return true;
        }
        for (BstNode parent : parents) {
            if (parent.left == node || parent.right == node) {
                return cameras.contains(parent);
            }
        }
        return false;
    }

    private static List<BstNode> parents = new ArrayList<>();

    private static int bruteCameras(BstNode root) {
        List<BstNode> all = nodes(root, new ArrayList<>());
        parents = new ArrayList<>();
        for (BstNode node : all) {
            if (node.left != null) {
                parents.add(node);
            }
            if (node.right != null) {
                parents.add(node);
            }
        }
        int best = all.size();
        for (int mask = 0; mask < (1 << all.size()); mask++) {
            java.util.Set<BstNode> cameras = java.util.Collections.newSetFromMap(new java.util.IdentityHashMap<>());
            int count = 0;
            for (int i = 0; i < all.size(); i++) {
                if ((mask & (1 << i)) != 0) {
                    cameras.add(all.get(i));
                    count++;
                }
            }
            if (count >= best) {
                continue;
            }
            boolean allCovered = true;
            for (BstNode node : all) {
                if (!covered(node, cameras)) {
                    allCovered = false;
                    break;
                }
            }
            if (allCovered) {
                best = count;
            }
        }
        return best;
    }

    @Test
    void q1373AnswersTheOfficialExamples() {
        assertEquals(20, Q1373.maxSumBST(BstNode.fromQueue(
                new Integer[] {1, 4, 3, 2, 4, 2, 5, null, null, null, null, null, null, 4, 6})));
        assertEquals(2, Q1373.maxSumBST(BstNode.fromQueue(new Integer[] {4, 3, null, 1, 2})));
        assertEquals(0, Q1373.maxSumBST(BstNode.fromQueue(new Integer[] {-4, -2, -5})));
    }

    @Test
    void q1373AgreesWithTheEngineOnRandomShapes() {
        Random random = new Random(13731373L);
        for (int round = 0; round < 200; round++) {
            Integer[] slots = new Integer[1 + random.nextInt(11)];
            for (int i = 0; i < slots.length; i++) {
                slots[i] = random.nextInt(4) == 0 ? null : random.nextInt(25) - 5;
            }
            BstNode root;
            try {
                root = BstNode.fromSlots(slots);
            } catch (IllegalArgumentException skipped) {
                continue;
            }
            assertEquals(BstSubtree.of().find(root).bestSum(), Q1373.maxSumBST(root), "round " + round);
        }
    }

    @Test
    void q1373AnswersZeroForAnEmptyTree() {
        assertEquals(0, Q1373.maxSumBST(null));
    }

    @Test
    void q968AnswersTheOfficialExamples() {
        assertEquals(1, Q968.minCameraCover(BstNode.fromQueue(new Integer[] {0, 0, null, 0, 0})));
        assertEquals(2, Q968.minCameraCover(
                BstNode.fromQueue(new Integer[] {0, 0, null, 0, null, 0, null, null, 0})));
    }

    @Test
    void q968WatchesOneNodeAndAnEmptyTree() {
        assertEquals(1, Q968.minCameraCover(new BstNode(0)));
        assertEquals(0, Q968.minCameraCover(null));
    }

    private static BstNode chain(int size) {
        BstNode root = new BstNode(0);
        BstNode tail = root;
        for (int i = 1; i < size; i++) {
            tail.right = new BstNode(0);
            tail = tail.right;
        }
        return root;
    }

    @Test
    void q968NeedsOneCameraForEveryThreeNodesOfAChain() {
        assertEquals(1, Q968.minCameraCover(chain(3)));
        assertEquals(2, Q968.minCameraCover(chain(5)));
        assertEquals(3, Q968.minCameraCover(chain(7)));
        assertEquals(2, Q968.minCameraCover(BstNode.fromQueue(new Integer[] {0, 0, 0, 0, 0, 0, 0})));
    }

    @Test
    void q968AgreesWithTheBruteForceOnSmallTrees() {
        Random random = new Random(968968L);
        for (int round = 0; round < 40; round++) {
            Integer[] slots = new Integer[1 + random.nextInt(7)];
            for (int i = 0; i < slots.length; i++) {
                slots[i] = random.nextInt(3) == 0 ? null : 0;
            }
            BstNode root;
            try {
                root = BstNode.fromSlots(slots);
            } catch (IllegalArgumentException skipped) {
                continue;
            }
            if (root == null) {
                continue;
            }
            assertEquals(bruteCameras(root), Q968.minCameraCover(root), "round " + round);
        }
    }
}
