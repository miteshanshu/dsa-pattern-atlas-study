package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The lesson tree, the whole tree that is a search tree, and the brute force behind both. */
class SubtreeTest {

    private static BstNode lesson() {
        return BstNode.fromQueue(new Integer[] {10, 5, 15, 1, 8, null, 7});
    }

    private static int size(BstNode node) {
        return node == null ? 0 : 1 + size(node.left) + size(node.right);
    }

    private static boolean isSearch(BstNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        if (node.value <= low || node.value >= high) {
            return false;
        }
        return isSearch(node.left, low, node.value) && isSearch(node.right, node.value, high);
    }

    private static int bruteLargest(BstNode node) {
        if (node == null) {
            return 0;
        }
        int best = 0;
        if (isSearch(node, Long.MIN_VALUE, Long.MAX_VALUE)) {
            best = size(node);
        }
        return Math.max(best, Math.max(bruteLargest(node.left), bruteLargest(node.right)));
    }

    private static int sum(BstNode node) {
        return node == null ? 0 : node.value + sum(node.left) + sum(node.right);
    }

    @Test
    void theLessonTreeHoldsAThreeNodeSearchTree() {
        BstSubtree finder = BstSubtree.of().find(lesson());
        assertEquals(3, finder.largestSize());
        assertEquals(14, finder.bestSum());
        assertEquals(6, finder.visits());
    }

    @Test
    void aWholeSearchTreeReportsItself() {
        BstSubtree finder = BstSubtree.of().find(BstEngine.of(50, 30, 70, 20, 40, 60, 80).root());
        assertEquals(7, finder.largestSize());
        assertEquals(350, finder.bestSum());
        assertEquals(7, finder.visits());
    }

    @Test
    void oneValueIsASearchTree() {
        BstSubtree finder = BstSubtree.of().find(new BstNode(1));
        assertEquals(1, finder.largestSize());
        assertEquals(1, finder.bestSum());
        assertEquals(1, finder.visits());
    }

    @Test
    void anEmptyTreeHoldsNothing() {
        BstSubtree finder = BstSubtree.of().find(null);
        assertEquals(0, finder.largestSize());
        assertEquals(0, finder.bestSum());
        assertEquals(0, finder.visits());
    }

    @Test
    void negativeValuesGiveAnEmptyBestSum() {
        BstNode tree = BstNode.fromQueue(new Integer[] {-4, -2, -5});
        BstSubtree finder = BstSubtree.of().find(tree);
        assertEquals(1, finder.largestSize());
        assertEquals(0, finder.bestSum());
    }

    @Test
    void aLeafMakesItsParentASearchTree() {
        BstNode root = new BstNode(2, new BstNode(1), null);
        BstSubtree finder = BstSubtree.of().find(root);
        assertEquals(2, finder.largestSize());
        assertEquals(3, finder.bestSum());
        assertEquals(2, finder.visits());
    }

    @Test
    void theVisitsEqualTheNodes() {
        Random random = new Random(1919L);
        for (int round = 0; round < 100; round++) {
            Integer[] slots = new Integer[1 + random.nextInt(15)];
            for (int i = 0; i < slots.length; i++) {
                slots[i] = random.nextInt(3) == 0 ? null : random.nextInt(40);
            }
            BstNode root;
            try {
                root = BstNode.fromSlots(slots);
            } catch (IllegalArgumentException skipped) {
                continue;
            }
            assertEquals(size(root), BstSubtree.of().find(root).visits(), "round " + round);
        }
    }

    @Test
    void everyRandomShapeAgreesWithTheBruteForce() {
        Random random = new Random(9191L);
        for (int round = 0; round < 200; round++) {
            Integer[] slots = new Integer[1 + random.nextInt(12)];
            for (int i = 0; i < slots.length; i++) {
                slots[i] = random.nextInt(4) == 0 ? null : random.nextInt(30);
            }
            BstNode root;
            try {
                root = BstNode.fromSlots(slots);
            } catch (IllegalArgumentException skipped) {
                continue;
            }
            assertEquals(bruteLargest(root), BstSubtree.of().find(root).largestSize(), "round " + round);
        }
    }

    @Test
    void aTreeThatIsNotASearchTreeStillHasSearchSubtrees() {
        BstNode root = BstNode.fromQueue(new Integer[] {5, 1, 6, null, null, 3, 7});
        assertFalse(isSearch(root, Long.MIN_VALUE, Long.MAX_VALUE));
        BstSubtree finder = BstSubtree.of().find(root);
        assertEquals(bruteLargest(root), finder.largestSize());
        assertTrue(finder.largestSize() >= 1);
    }
}
