package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The eighth row's lesson: the kth largest value, the mirror walk and what it costs. */
class LargestTest {

    private static BstNode lesson() {
        return new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
    }

    private static BstNode chain() {
        return new BstInsert().build(new int[] {1, 2, 3, 4, 5, 6, 7});
    }

    @Test
    void theKthLargestIsTheKthVisit() {
        BstLargest largest = new BstLargest();
        assertEquals(80, largest.kthLargest(lesson(), 1));
        assertEquals(1, largest.visits());
        assertEquals(3, largest.pushes());
        largest.reset();
        assertEquals(60, largest.kthLargest(lesson(), 3));
        assertEquals(3, largest.visits());
        assertEquals(4, largest.pushes());
        largest.reset();
        assertEquals(20, largest.kthLargest(lesson(), 7));
        assertEquals(7, largest.visits());
    }

    @Test
    void theRecursionAgreesWithTheLoop() {
        BstNode tree = lesson();
        for (int k = 1; k <= 7; k++) {
            BstLargest loop = new BstLargest();
            BstLargest recursion = new BstLargest();
            assertEquals(loop.kthLargest(tree, k), recursion.kthLargestRecursive(tree, k));
            assertEquals(loop.visits(), recursion.visits(), "k " + k);
        }
    }

    @Test
    void theFirstKDescendingAreTheHeadOfTheDecreasingOrder() {
        BstLargest largest = new BstLargest();
        assertArrayEquals(new int[] {80, 70, 60}, largest.firstKDescending(lesson(), 3));
        assertEquals(3, largest.visits());
        assertArrayEquals(new int[] {}, largest.firstKDescending(lesson(), 0));
        assertArrayEquals(new int[] {80, 70, 60, 50, 40, 30, 20}, largest.firstKDescending(lesson(), 7));
        assertArrayEquals(new int[] {80, 70, 60, 50, 40, 30, 20}, largest.firstKDescending(lesson(), 20));
    }

    @Test
    void sortingCostsTheWholeTree() {
        BstLargest sorted = new BstLargest();
        assertEquals(60, sorted.kthLargestBySorting(lesson(), 3));
        assertEquals(7, sorted.visits());
        BstLargest walked = new BstLargest();
        assertEquals(60, walked.kthLargest(lesson(), 3));
        assertEquals(3, walked.visits());
    }

    @Test
    void kOutsideTheRangeIsRefused() {
        BstLargest largest = new BstLargest();
        assertThrows(IllegalArgumentException.class, () -> largest.kthLargest(lesson(), 0));
        assertThrows(IllegalArgumentException.class, () -> largest.kthLargest(lesson(), 8));
        assertThrows(IllegalArgumentException.class, () -> largest.kthLargestRecursive(lesson(), 0));
        assertThrows(IllegalArgumentException.class, () -> largest.kthLargestRecursive(lesson(), 8));
        assertThrows(IllegalArgumentException.class, () -> largest.firstKDescending(lesson(), -1));
        assertThrows(IllegalArgumentException.class, () -> largest.kthLargestBySorting(lesson(), 8));
        largest.reset();
        assertThrows(IllegalArgumentException.class, () -> largest.kthLargest(null, 1));
        assertEquals(0, largest.visits());
        assertEquals(42, largest.kthLargest(new BstNode(42), 1));
    }

    @Test
    void aChainCostsWhatItEmits() {
        BstLargest largest = new BstLargest();
        assertEquals(7, largest.kthLargest(chain(), 1));
        assertEquals(1, largest.visits());
        assertEquals(7, largest.pushes());
        largest.reset();
        assertEquals(1, largest.kthLargest(chain(), 7));
        assertEquals(7, largest.visits());
    }

    @Test
    void theKthLargestMatchesTheSortedOrderOnRandomTrees() {
        Random random = new Random(1908);
        for (int round = 0; round < 300; round++) {
            int size = 1 + random.nextInt(14);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(120) - 60;
            }
            BstEngine engine = BstEngine.of(values);
            int[] order = engine.inorder();
            BstNode root = engine.root();
            for (int k = 1; k <= order.length; k++) {
                int expected = order[order.length - k];
                assertEquals(expected, new BstLargest().kthLargest(root, k), "k " + k);
                assertEquals(expected, new BstLargest().kthLargestRecursive(root, k), "k " + k);
                assertEquals(expected, new BstLargest().kthLargestBySorting(root, k), "k " + k);
            }
        }
    }

    @Test
    void thePushesAreThePathDown() {
        BstNode tree = lesson();
        int height = BstEngine.wrapping(tree).height();
        for (int k = 1; k <= 7; k++) {
            BstLargest largest = new BstLargest();
            largest.kthLargest(tree, k);
            assertTrue(largest.pushes() >= largest.visits(), "k " + k);
            assertTrue(largest.pushes() <= largest.visits() + height, "k " + k);
        }
    }

    @Test
    void theTwoWalksAreMirrors() {
        Random random = new Random(1808);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(12);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(100) - 50;
            }
            BstEngine engine = BstEngine.of(values);
            BstNode root = engine.root();
            int size2 = engine.size();
            for (int k = 1; k <= size2; k++) {
                assertEquals(new BstKth().kthSmallest(root, size2 - k + 1), new BstLargest().kthLargest(root, k), "k " + k);
            }
        }
    }
}
