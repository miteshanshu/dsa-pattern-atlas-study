package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The fourth row's lesson: the three shapes of removal and the two replacements. */
class DeleteTest {

    private static final int[] LESSON = new int[] {50, 30, 70, 20, 40, 60, 80};

    private static BstNode tree() {
        return new BstInsert().build(LESSON);
    }

    @Test
    void aLeafIsRemovedByClearingOneLink() {
        BstDelete delete = new BstDelete();
        BstNode root = delete.delete(tree(), 20);
        assertArrayEquals(new int[] {30, 40, 50, 60, 70, 80}, BstEngine.wrapping(root).inorder());
        assertEquals(6, BstEngine.wrapping(root).size());
        assertEquals(3, delete.steps());
        assertEquals(0, delete.replacements());
    }

    @Test
    void aNodeWithOneChildLiftsThatChild() {
        BstDelete delete = new BstDelete();
        BstNode root = delete.delete(new BstInsert().build(new int[] {50, 30, 20}), 30);
        assertArrayEquals(new int[] {20, 50}, BstEngine.wrapping(root).inorder());
        assertEquals(0, delete.replacements());
        BstNode other = delete.delete(new BstInsert().build(new int[] {50, 30, 60}), 30);
        assertArrayEquals(new int[] {50, 60}, BstEngine.wrapping(other).inorder());
    }

    @Test
    void twoChildrenAreReplacedByTheSuccessor() {
        BstDelete delete = new BstDelete();
        BstNode root = delete.delete(tree(), 30);
        assertArrayEquals(new int[] {20, 40, 50, 60, 70, 80}, BstEngine.wrapping(root).inorder());
        assertEquals(1, delete.replacements());
        assertEquals(3, delete.steps());
        assertTrue(BstEngine.wrapping(root).isValidBounded());
    }

    @Test
    void theRootIsReplacedToo() {
        BstDelete delete = new BstDelete();
        BstNode root = delete.delete(tree(), 50);
        assertEquals(60, root.value);
        assertArrayEquals(new int[] {20, 30, 40, 60, 70, 80}, BstEngine.wrapping(root).inorder());
        assertEquals(1, delete.replacements());
        assertEquals(4, delete.steps());
    }

    @Test
    void thePredecessorGivesAnotherValidTree() {
        BstDelete delete = new BstDelete();
        BstNode root = delete.deleteWithPredecessor(tree(), 50);
        assertEquals(40, root.value);
        assertArrayEquals(new int[] {20, 30, 40, 60, 70, 80}, BstEngine.wrapping(root).inorder());
        assertTrue(BstEngine.wrapping(root).isValidBounded());
    }

    @Test
    void aMissingValueChangesNothing() {
        BstDelete delete = new BstDelete();
        BstNode root = delete.delete(tree(), 45);
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, BstEngine.wrapping(root).inorder());
        assertEquals(7, BstEngine.wrapping(root).size());
        assertEquals(3, delete.steps());
        assertEquals(0, delete.replacements());
    }

    @Test
    void theNeighboursOfAValue() {
        BstDelete delete = new BstDelete();
        assertEquals(60, delete.successor(tree(), 50));
        assertEquals(3, delete.steps());
        delete.reset();
        assertEquals(40, delete.predecessor(tree(), 50));
        assertEquals(3, delete.steps());
        delete.reset();
        assertEquals(50, delete.successor(tree(), 40));
        assertThrows(IllegalStateException.class, () -> delete.successor(tree(), 80));
        assertThrows(IllegalStateException.class, () -> delete.predecessor(tree(), 20));
    }

    @Test
    void aSingleNodeAndAnEmptyTree() {
        BstDelete delete = new BstDelete();
        assertArrayEquals(new Integer[] {}, BstNode.toQueue(delete.delete(new BstInsert().build(new int[] {7}), 7)));
        assertArrayEquals(new Integer[] {}, BstNode.toQueue(delete.delete(null, 7)));
        BstNode root = delete.delete(tree(), 80);
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70}, BstEngine.wrapping(root).inorder());
    }

    @Test
    void randomDeletionsKeepTheOrder() {
        Random random = new Random(1904);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(25);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(80) - 40;
            }
            BstEngine tree = BstEngine.of(values);
            int[] order = tree.inorder();
            BstDelete delete = new BstDelete();
            BstNode root = tree.root();
            int[] plan = order.clone();
            for (int i = plan.length - 1; i > 0; i--) {
                int j = random.nextInt(i + 1);
                int swap = plan[i];
                plan[i] = plan[j];
                plan[j] = swap;
            }
            int[] expected = order.clone();
            for (int target : plan) {
                root = delete.delete(root, target);
                expected = Arrays.stream(expected).filter(v -> v != target).toArray();
                assertArrayEquals(expected, BstEngine.wrapping(root).inorder());
                assertTrue(BstEngine.wrapping(root).isValidBounded());
            }
            assertEquals(0, BstEngine.wrapping(root).size());
        }
    }
}
