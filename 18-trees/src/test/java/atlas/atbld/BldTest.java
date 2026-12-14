package atlas.atbld;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BldTest {

    static final int[] PREORDER = {3, 9, 20, 15, 7};
    static final int[] INORDER = {9, 3, 15, 20, 7};
    static final int[] POSTORDER = {9, 15, 7, 20, 3};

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

    @Test
    void theLessonBuildsFromPreorderAndInorder() {
        BldTree builder = new BldTree();
        BldNode root = builder.fromPreorderAndInorder(PREORDER, INORDER);
        assertEquals("(3(9##)(20(15##)(7##)))", BldTree.shape(root));
        assertEquals(5, builder.nodes());
        assertEquals(5, builder.lookups());
        assertEquals(5, builder.mapped());
    }

    @Test
    void theSameTreeComesFromInorderAndPostorder() {
        BldTree builder = new BldTree();
        BldNode root = builder.fromInorderAndPostorder(INORDER, POSTORDER);
        assertEquals("(3(9##)(20(15##)(7##)))", BldTree.shape(root));
        assertEquals(5, builder.nodes());
        assertEquals(5, builder.lookups());
    }

    @Test
    void theTraversalsComeBackUnchanged() {
        BldTree builder = new BldTree();
        BldNode root = builder.fromPreorderAndInorder(PREORDER, INORDER);
        assertArrayEquals(PREORDER, BldTree.preorderOf(root));
        assertArrayEquals(INORDER, BldTree.inorderOf(root));
        assertArrayEquals(POSTORDER, BldTree.postorderOf(root));
    }

    @Test
    void anEmptyPairGivesAnEmptyTree() {
        BldTree builder = new BldTree();
        assertNull(builder.fromPreorderAndInorder(new int[0], new int[0]));
        assertEquals(0, builder.nodes());
        assertNull(builder.fromInorderAndPostorder(new int[0], new int[0]));
        assertEquals(0, builder.nodes());
    }

    @Test
    void aSingleNodeBuilds() {
        BldTree builder = new BldTree();
        BldNode root = builder.fromPreorderAndInorder(new int[] {-1}, new int[] {-1});
        assertEquals("(-1##)", BldTree.shape(root));
        assertEquals(1, builder.nodes());
    }

    @Test
    void aLeftChainBuilds() {
        BldTree builder = new BldTree();
        BldNode root = builder.fromPreorderAndInorder(new int[] {1, 2, 3}, new int[] {3, 2, 1});
        assertEquals("(1(2(3##)#)#)", BldTree.shape(root));
        assertArrayEquals(new int[] {3, 2, 1}, BldTree.inorderOf(root));
    }

    @Test
    void theMapHoldsEveryValueOnceAndTheCountersReset() {
        BldTree builder = new BldTree();
        builder.fromPreorderAndInorder(PREORDER, INORDER);
        assertEquals(5, builder.mapped());
        builder.fromPreorderAndInorder(new int[] {1}, new int[] {1});
        assertEquals(1, builder.nodes());
        assertEquals(1, builder.lookups());
        assertEquals(1, builder.mapped());
    }

    @Test
    void theBuildAgreesWithTheMapFreeReadingOnRandomTrees() {
        Random random = new Random(1823);
        for (int round = 0; round < 150; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(14));
            int[] preorder = BldOracle.preorderOf(slots);
            int[] inorder = BldOracle.inorderOf(slots);
            int[] postorder = BldOracle.postorderOf(slots);
            BldTree builder = new BldTree();
            assertEquals(BldOracle.fromPreorderAndInorder(preorder, inorder),
                    BldTree.shape(builder.fromPreorderAndInorder(preorder, inorder)));
            assertEquals(BldOracle.fromInorderAndPostorder(inorder, postorder),
                    BldTree.shape(builder.fromInorderAndPostorder(inorder, postorder)));
            assertEquals(BldOracle.shape(slots), BldTree.shape(builder.fromPreorderAndInorder(preorder, inorder)));
        }
    }

    @Test
    void bothBuildsGiveTheSameTree() {
        Random random = new Random(1823);
        for (int round = 0; round < 100; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(12));
            BldTree builder = new BldTree();
            String fromPreIn = BldTree.shape(builder.fromPreorderAndInorder(
                    BldOracle.preorderOf(slots), BldOracle.inorderOf(slots)));
            String fromInPost = BldTree.shape(builder.fromInorderAndPostorder(
                    BldOracle.inorderOf(slots), BldOracle.postorderOf(slots)));
            assertEquals(fromPreIn, fromInPost);
        }
    }
}
