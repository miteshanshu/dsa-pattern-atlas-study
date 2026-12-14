package atlas.atvrt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class VrtPracticeTest {

    private static VrtNode tree(Integer[] slots) {
        return VrtOracle.fromSlots(slots);
    }

    @Test
    void official662Examples() {
        assertEquals(4, Q662.widthOfBinaryTree(tree(new Integer[] {1, 3, 2, 5, 3, null, 9})));
        assertEquals(7, Q662.widthOfBinaryTree(tree(new Integer[] {1, 3, 2, 5, null, null, 9, 6, null, null, null, null, null, 7})));
        assertEquals(2, Q662.widthOfBinaryTree(tree(new Integer[] {1, 3, 2, 5})));
    }

    @Test
    void official662Edges() {
        assertEquals(0, Q662.widthOfBinaryTree(null));
        assertEquals(1, Q662.widthOfBinaryTree(new VrtNode(5)));
        assertEquals(1, Q662.widthOfBinaryTree(tree(new Integer[] {1, 2})));
        assertEquals(1, Q662.widthOfBinaryTree(tree(new Integer[] {1, null, 2})));
    }

    @Test
    void official958Examples() {
        assertTrue(Q958.isCompleteTree(tree(new Integer[] {1, 2, 3, 4, 5, 6})));
        assertFalse(Q958.isCompleteTree(tree(new Integer[] {1, 2, 3, 4, 5, null, 7})));
    }

    @Test
    void official958Edges() {
        assertTrue(Q958.isCompleteTree(null));
        assertTrue(Q958.isCompleteTree(new VrtNode(1)));
        assertFalse(Q958.isCompleteTree(tree(new Integer[] {1, null, 2})));
        assertTrue(Q958.isCompleteTree(tree(new Integer[] {1, 2, null})));
    }

    @Test
    void q662AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1859);
        for (int round = 0; round < 200; round++) {
            VrtNode root = VrtTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(VrtOracle.width(VrtTest.slotsOf(root)), Q662.widthOfBinaryTree(root), "round " + round);
        }
    }

    @Test
    void q958AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1860);
        for (int round = 0; round < 200; round++) {
            VrtNode root = VrtTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(VrtOracle.complete(VrtTest.slotsOf(root)), Q958.isCompleteTree(root), "round " + round);
        }
    }

    @Test
    void theTwoProblemsReadDifferentThings() {
        assertEquals(4, Q662.widthOfBinaryTree(VrtTest.lesson()));
        assertFalse(Q958.isCompleteTree(VrtTest.lesson()), "the lesson tree has a gap before its last leaf");
        assertEquals(5, new Columns().vertical(VrtTest.lesson()).size());
    }
}
