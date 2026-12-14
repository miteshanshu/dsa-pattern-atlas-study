package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The fifth row's lesson: the two edges, their cost and the two ends. */
class ExtremeTest {

    private static BstNode lesson() {
        return new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
    }

    @Test
    void theTwoEndsCostTheirEdges() {
        BstExtreme extreme = new BstExtreme();
        assertEquals(20, extreme.smallest(lesson()));
        assertEquals(2, extreme.steps());
        extreme.reset();
        assertEquals(80, extreme.largest(lesson()));
        assertEquals(2, extreme.steps());
    }

    @Test
    void theEdgesAreTheValuesMetOnTheWay() {
        BstExtreme extreme = new BstExtreme();
        assertArrayEquals(new int[] {50, 30, 20}, extreme.leftEdge(lesson()));
        assertArrayEquals(new int[] {50, 70, 80}, extreme.rightEdge(lesson()));
        assertEquals("20 in 2 steps, 80 in 2 steps", extreme.both(lesson()));
    }

    @Test
    void theRecursionAgreesWithTheLoop() {
        BstExtreme loop = new BstExtreme();
        BstExtreme recursion = new BstExtreme();
        BstNode root = lesson();
        assertEquals(loop.smallest(root), recursion.smallestRecursive(root));
        assertEquals(loop.steps(), recursion.steps());
        loop.reset();
        recursion.reset();
        assertEquals(loop.largest(root), recursion.largestRecursive(root));
        assertEquals(loop.steps(), recursion.steps());
    }

    @Test
    void aChainHasOneCheapEndAndOneExpensiveOne() {
        BstExtreme extreme = new BstExtreme();
        BstNode chain = new BstInsert().build(new int[] {1, 2, 3, 4, 5, 6, 7});
        assertEquals(1, extreme.smallest(chain));
        assertEquals(0, extreme.steps());
        extreme.reset();
        assertEquals(7, extreme.largest(chain));
        assertEquals(6, extreme.steps());
    }

    @Test
    void theRootCanBeAnEnd() {
        BstExtreme extreme = new BstExtreme();
        assertEquals(1, extreme.smallest(new BstInsert().build(new int[] {1, 2, 3})));
        assertEquals(0, extreme.steps());
        extreme.reset();
        assertEquals(3, extreme.largest(new BstInsert().build(new int[] {3, 2, 1})));
        assertEquals(0, extreme.steps());
    }

    @Test
    void anEmptyTreeHasNoEnds() {
        BstExtreme extreme = new BstExtreme();
        assertThrows(IllegalStateException.class, () -> extreme.smallest(null));
        assertThrows(IllegalStateException.class, () -> extreme.largest(null));
        assertThrows(IllegalStateException.class, () -> extreme.smallestRecursive(null));
        assertThrows(IllegalStateException.class, () -> extreme.largestRecursive(null));
    }

    @Test
    void aSingleNodeIsBothEnds() {
        BstExtreme extreme = new BstExtreme();
        BstNode one = new BstInsert().build(new int[] {7});
        assertEquals(7, extreme.smallest(one));
        assertEquals(0, extreme.steps());
        extreme.reset();
        assertEquals(7, extreme.largest(one));
        assertEquals(0, extreme.steps());
        assertArrayEquals(new int[] {7}, extreme.leftEdge(one));
    }

    @Test
    void randomTreesAgreeWithTheirOrder() {
        Random random = new Random(1905);
        BstExtreme extreme = new BstExtreme();
        for (int round = 0; round < 300; round++) {
            int size = 1 + random.nextInt(25);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(120) - 60;
            }
            BstEngine tree = BstEngine.of(values);
            int[] order = tree.inorder();
            assertEquals(order[0], extreme.smallest(tree.root()));
            extreme.reset();
            assertEquals(order[order.length - 1], extreme.largest(tree.root()));
            extreme.reset();
            int[] left = extreme.leftEdge(tree.root());
            int[] right = extreme.rightEdge(tree.root());
            assertEquals(order[0], left[left.length - 1]);
            assertEquals(order[order.length - 1], right[right.length - 1]);
            assertEquals(right.length - 1, extreme.steps());
        }
    }

    @Test
    void theEdgeLengthNeverExceedsTheHeight() {
        Random random = new Random(1905);
        BstExtreme extreme = new BstExtreme();
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(20);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(80);
            }
            BstEngine tree = BstEngine.of(values);
            int height = tree.height();
            int[] left = extreme.leftEdge(tree.root());
            extreme.reset();
            int[] right = extreme.rightEdge(tree.root());
            assertTrue(left.length - 1 <= height, "left edge " + (left.length - 1) + " of " + height);
            assertTrue(right.length - 1 <= height, "right edge " + (right.length - 1) + " of " + height);
        }
    }
}
