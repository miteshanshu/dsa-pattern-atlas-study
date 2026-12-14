package atlas.atbld;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BldPracticeTest {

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
    void problem105FirstExample() {
        BldNode root = Q105.buildTree(new int[] {3, 9, 20, 15, 7}, new int[] {9, 3, 15, 20, 7});
        assertArrayEquals(new Integer[] {3, 9, 20, null, null, 15, 7}, BldTree.slots(root));
    }

    @Test
    void problem105SecondExample() {
        BldNode root = Q105.buildTree(new int[] {-1}, new int[] {-1});
        assertArrayEquals(new Integer[] {-1}, BldTree.slots(root));
    }

    @Test
    void problem105ReturnsTheTraversalsItWasGiven() {
        BldNode root = Q105.buildTree(new int[] {3, 9, 20, 15, 7}, new int[] {9, 3, 15, 20, 7});
        assertArrayEquals(new int[] {3, 9, 20, 15, 7}, BldTree.preorderOf(root));
        assertArrayEquals(new int[] {9, 3, 15, 20, 7}, BldTree.inorderOf(root));
    }

    @Test
    void problem106FirstExample() {
        BldNode root = Q106.buildTree(new int[] {9, 3, 15, 20, 7}, new int[] {9, 15, 7, 20, 3});
        assertArrayEquals(new Integer[] {3, 9, 20, null, null, 15, 7}, BldTree.slots(root));
    }

    @Test
    void problem106SecondExample() {
        BldNode root = Q106.buildTree(new int[] {-1}, new int[] {-1});
        assertArrayEquals(new Integer[] {-1}, BldTree.slots(root));
    }

    @Test
    void problem106ReturnsTheTraversalsItWasGiven() {
        BldNode root = Q106.buildTree(new int[] {9, 3, 15, 20, 7}, new int[] {9, 15, 7, 20, 3});
        assertArrayEquals(new int[] {9, 3, 15, 20, 7}, BldTree.inorderOf(root));
        assertArrayEquals(new int[] {9, 15, 7, 20, 3}, BldTree.postorderOf(root));
    }

    @Test
    void bothProblemsAgreeWithTheMapFreeReadingOnRandomTrees() {
        Random random = new Random(1823);
        for (int round = 0; round < 200; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(14));
            int[] preorder = BldOracle.preorderOf(slots);
            int[] inorder = BldOracle.inorderOf(slots);
            int[] postorder = BldOracle.postorderOf(slots);
            assertEquals(BldOracle.shape(slots), BldTree.shape(Q105.buildTree(preorder, inorder)));
            assertEquals(BldOracle.shape(slots), BldTree.shape(Q106.buildTree(inorder, postorder)));
        }
    }
}
