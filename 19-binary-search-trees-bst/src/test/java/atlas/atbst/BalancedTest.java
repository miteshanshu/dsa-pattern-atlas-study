package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The lesson's two middles, the counts, and the balance the build promises. */
class BalancedTest {

    private static final int[] LESSON = {-10, -3, 0, 5, 9};

    private static void fill(BstNode node, List<Integer> out, boolean pre) {
        if (node == null) {
            return;
        }
        if (pre) {
            out.add(node.value);
        }
        fill(node.left, out, pre);
        if (!pre) {
            out.add(node.value);
        }
        fill(node.right, out, pre);
    }

    private static int[] orderOf(BstNode node, boolean pre) {
        List<Integer> out = new ArrayList<>();
        fill(node, out, pre);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }

    @Test
    void theLowerMiddleBuildsTheLessonShape() {
        BstNode root = BstBalanced.of(LESSON).build();
        assertArrayEquals(new int[] {0, -10, -3, 5, 9}, orderOf(root, true));
        assertArrayEquals(LESSON, orderOf(root, false));
        assertEquals(3, BstBalanced.height(root));
        assertTrue(BstBalanced.balanced(root));
    }

    @Test
    void theLessonBuildCountsItsCalls() {
        BstBalanced builder = BstBalanced.of(LESSON);
        builder.build();
        assertEquals(11, builder.calls());
        assertEquals(5, builder.nodes());
    }

    @Test
    void theUpperMiddleBuildsADifferentTree() {
        BstNode root = BstBalanced.of(LESSON).buildUpperMiddle();
        assertArrayEquals(new int[] {0, -3, -10, 9, 5}, orderOf(root, true));
        assertArrayEquals(LESSON, orderOf(root, false));
        assertEquals(3, BstBalanced.height(root));
        assertTrue(BstBalanced.balanced(root));
    }

    @Test
    void sevenValuesGiveBothMiddlesTheSameTree() {
        BstNode lower = BstBalanced.of(1, 2, 3, 4, 5, 6, 7).build();
        BstNode upper = BstBalanced.of(1, 2, 3, 4, 5, 6, 7).buildUpperMiddle();
        assertArrayEquals(new int[] {4, 2, 1, 3, 6, 5, 7}, orderOf(lower, true));
        assertArrayEquals(orderOf(lower, true), orderOf(upper, true));
        assertEquals(3, BstBalanced.height(lower));
    }

    @Test
    void anEmptyArrayBuildsNothing() {
        BstBalanced builder = BstBalanced.of();
        assertNull(builder.build());
        assertEquals(1, builder.calls());
        assertEquals(0, builder.nodes());
        assertTrue(BstBalanced.balanced(null));
        assertEquals(0, BstBalanced.height(null));
    }

    @Test
    void oneValueBuildsOneNode() {
        BstBalanced builder = BstBalanced.of(42);
        BstNode root = builder.build();
        assertEquals(42, root.value);
        assertNull(root.left);
        assertNull(root.right);
        assertEquals(3, builder.calls());
        assertEquals(1, BstBalanced.height(root));
    }

    @Test
    void everyRandomArrayIsBalancedAndInOrder() {
        Random random = new Random(1917L);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(30);
            int[] values = new int[size];
            int next = -50;
            for (int i = 0; i < size; i++) {
                next += 1 + random.nextInt(4);
                values[i] = next;
            }
            BstNode root = BstBalanced.of(values).build();
            assertArrayEquals(values, orderOf(root, false), "round " + round);
            assertTrue(BstBalanced.balanced(root), "round " + round);
            int bound = 1;
            while ((1 << bound) - 1 < size) {
                bound++;
            }
            assertTrue(BstBalanced.height(root) <= bound, "round " + round);
        }
    }

    @Test
    void theListFormBuildsTheSameTreeAsTheUpperMiddle() {
        BstBalanced.FromList list = new BstBalanced.FromList();
        BstNode fromList = list.build(BstBalanced.Chain.of(LESSON));
        assertArrayEquals(new int[] {0, -3, -10, 9, 5}, orderOf(fromList, true));
        assertArrayEquals(LESSON, orderOf(fromList, false));
        assertEquals(11, list.calls());
        assertEquals(3, BstBalanced.height(fromList));
    }

    @Test
    void theBalanceCheckRejectsAChain() {
        BstNode chain = BstEngine.of(1, 2, 3, 4, 5, 6, 7).root();
        assertFalse(BstBalanced.balanced(chain));
        assertTrue(BstBalanced.balanced(BstBalanced.of(1, 2, 3, 4, 5, 6, 7).build()));
        assertEquals(7, BstBalanced.height(chain));
    }
}
