package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The seventh row's lesson: the kth value of the order, what it costs and what it refuses. */
class KthTest {

    private static BstNode lesson() {
        return new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
    }

    private static BstNode chain() {
        return new BstInsert().build(new int[] {1, 2, 3, 4, 5, 6, 7});
    }

    @Test
    void theKthValueIsTheKthVisit() {
        BstKth kth = new BstKth();
        assertEquals(20, kth.kthSmallest(lesson(), 1));
        assertEquals(1, kth.visits());
        assertEquals(3, kth.pushes());
        kth.reset();
        assertEquals(40, kth.kthSmallest(lesson(), 3));
        assertEquals(3, kth.visits());
        kth.reset();
        assertEquals(80, kth.kthSmallest(lesson(), 7));
        assertEquals(7, kth.visits());
    }

    @Test
    void theRecursionAgreesWithTheLoop() {
        BstNode tree = lesson();
        for (int k = 1; k <= 7; k++) {
            BstKth loop = new BstKth();
            BstKth recursion = new BstKth();
            assertEquals(loop.kthSmallest(tree, k), recursion.kthSmallestRecursive(tree, k));
            assertEquals(loop.visits(), recursion.visits(), "k " + k);
        }
    }

    @Test
    void theFirstKValuesAreTheHeadOfTheOrder() {
        BstKth kth = new BstKth();
        assertArrayEquals(new int[] {20, 30, 40}, kth.firstK(lesson(), 3));
        assertEquals(3, kth.visits());
        assertArrayEquals(new int[] {}, kth.firstK(lesson(), 0));
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, kth.firstK(lesson(), 7));
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, kth.firstK(lesson(), 20));
    }

    @Test
    void sortingCostsTheWholeTree() {
        BstKth sorted = new BstKth();
        assertEquals(40, sorted.kthBySorting(lesson(), 3));
        assertEquals(7, sorted.visits());
        BstKth walked = new BstKth();
        assertEquals(40, walked.kthSmallest(lesson(), 3));
        assertEquals(3, walked.visits());
    }

    @Test
    void kOutsideTheRangeIsRefused() {
        BstKth kth = new BstKth();
        assertThrows(IllegalArgumentException.class, () -> kth.kthSmallest(lesson(), 0));
        assertThrows(IllegalArgumentException.class, () -> kth.kthSmallest(lesson(), 8));
        assertThrows(IllegalArgumentException.class, () -> kth.kthSmallestRecursive(lesson(), 0));
        assertThrows(IllegalArgumentException.class, () -> kth.kthSmallestRecursive(lesson(), 8));
        assertThrows(IllegalArgumentException.class, () -> kth.firstK(lesson(), -1));
        assertThrows(IllegalArgumentException.class, () -> kth.kthBySorting(lesson(), 8));
        kth.reset();
        assertThrows(IllegalArgumentException.class, () -> kth.kthSmallest(null, 1));
        assertEquals(0, kth.visits());
        assertEquals(42, kth.kthSmallest(new BstNode(42), 1));
    }

    @Test
    void aChainCostsWhatItEmits() {
        BstKth kth = new BstKth();
        assertEquals(7, kth.kthSmallest(chain(), 7));
        assertEquals(7, kth.visits());
        kth.reset();
        assertEquals(1, kth.kthSmallest(chain(), 1));
        assertEquals(1, kth.visits());
    }

    @Test
    void theKthValueMatchesTheSortedOrderOnRandomTrees() {
        Random random = new Random(1907);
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
                assertEquals(order[k - 1], new BstKth().kthSmallest(root, k), "k " + k);
                assertEquals(order[k - 1], new BstKth().kthSmallestRecursive(root, k), "k " + k);
                assertEquals(order[k - 1], new BstKth().kthBySorting(root, k), "k " + k);
            }
        }
    }

    @Test
    void thePushesAreThePathDown() {
        BstNode tree = lesson();
        int height = BstEngine.wrapping(tree).height();
        for (int k = 1; k <= 7; k++) {
            BstKth kth = new BstKth();
            kth.kthSmallest(tree, k);
            assertTrue(kth.pushes() >= kth.visits(), "k " + k);
            assertTrue(kth.pushes() <= kth.visits() + height, "k " + k);
        }
    }

    @Test
    void aSingleNodeAndAnEmptyTree() {
        BstKth kth = new BstKth();
        assertEquals(42, kth.kthSmallest(new BstNode(42), 1));
        assertEquals(1, kth.visits());
        assertThrows(IllegalArgumentException.class, () -> kth.kthSmallest(new BstNode(42), 2));
        kth.reset();
        assertThrows(IllegalArgumentException.class, () -> kth.kthSmallestRecursive(null, 1));
        assertEquals(0, kth.visits());
        assertArrayEquals(new int[] {}, kth.firstK(null, 3));
    }
}
