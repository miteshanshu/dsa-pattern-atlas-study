package atlas.atmin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MinPracticeTest {

    private static MinNode tree(Integer[] slots) {
        return MinOracle.fromSlots(slots);
    }

    @Test
    void official111Examples() {
        assertEquals(2, Q111.minDepth(tree(new Integer[] {3, 9, 20, null, null, 15, 7})));
        assertEquals(5, Q111.minDepth(MinimumTest.rightChain()));
        assertEquals(0, Q111.minDepth(tree(new Integer[] {})));
    }

    @Test
    void official111Edges() {
        assertEquals(0, Q111.minDepth(null));
        assertEquals(1, Q111.minDepth(new MinNode(5)));
        assertEquals(3, Q111.minDepth(MinimumTest.oneChild()));
        assertEquals(3, Q111.minDepth(tree(new Integer[] {1, 2, null, 4, 5})));
    }

    @Test
    void official110Examples() {
        assertTrue(Q110.isBalanced(tree(new Integer[] {3, 9, 20, null, null, 15, 7})));
        assertFalse(Q110.isBalanced(tree(new Integer[] {1, 2, 2, 3, 3, null, null, 4, 4})));
        assertTrue(Q110.isBalanced(tree(new Integer[] {})));
    }

    @Test
    void official110Edges() {
        assertTrue(Q110.isBalanced(null));
        assertTrue(Q110.isBalanced(new MinNode(1)));
        assertFalse(Q110.isBalanced(MinimumTest.rightChain()), "a chain has a height difference of more than one at its root");
        assertFalse(Q110.isBalanced(tree(new Integer[] {1, 2, null, 3, null, 4})));
    }

    @Test
    void q111AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1825);
        for (int round = 0; round < 200; round++) {
            MinNode root = MinimumTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(MinOracle.minDepth(MinimumTest.slotsOf(root)), Q111.minDepth(root), "round " + round);
        }
    }

    @Test
    void q110AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1826);
        for (int round = 0; round < 200; round++) {
            MinNode root = MinimumTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(MinOracle.balanced(MinimumTest.slotsOf(root)), Q110.isBalanced(root), "round " + round);
        }
    }

    @Test
    void theMinimumCountsNodesAndTheBalanceCountsHeights() {
        MinNode lesson = new MinNode(1, new MinNode(2, new MinNode(4), new MinNode(5)), new MinNode(3));
        assertEquals(2, Q111.minDepth(lesson));
        assertTrue(Q110.isBalanced(lesson));
        MinNode lopsided = new MinNode(1, new MinNode(2, new MinNode(3, new MinNode(4), null), null), null);
        assertEquals(4, Q111.minDepth(lopsided));
        assertFalse(Q110.isBalanced(lopsided));
    }
}
