package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The chain that becomes balanced, the counts, and the order that survives. */
class RebalanceTest {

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
    void aChainOfSevenBecomesATreeOfHeightThree() {
        BstNode chain = BstEngine.of(1, 2, 3, 4, 5, 6, 7).root();
        BstNode balanced = BstRebalance.of(chain).rebalance();
        assertEquals(7, BstBalanced.height(chain));
        assertEquals(3, BstBalanced.height(balanced));
        assertTrue(BstBalanced.balanced(balanced));
        assertArrayEquals(new int[] {4, 2, 1, 3, 6, 5, 7}, orderOf(balanced, true));
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6, 7}, orderOf(balanced, false));
    }

    @Test
    void theChainKeepsItsOrderAndCountsItsNodes() {
        BstRebalance rebalance = BstRebalance.of(BstEngine.of(1, 2, 3, 4, 5, 6, 7).root());
        rebalance.rebalance();
        assertEquals(List.of(1, 2, 3, 4, 5, 6, 7), rebalance.orderValues());
        assertEquals(7, rebalance.nodes());
        assertEquals(15, rebalance.calls());
    }

    @Test
    void theLessonTreeKeepsItsHeightAndItsOrder() {
        BstNode lesson = BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
        BstNode balanced = BstRebalance.of(lesson).rebalance();
        assertEquals(3, BstBalanced.height(lesson));
        assertEquals(3, BstBalanced.height(balanced));
        assertArrayEquals(orderOf(lesson, false), orderOf(balanced, false));
        assertArrayEquals(new int[] {50, 30, 20, 40, 70, 60, 80}, orderOf(balanced, true));
    }

    @Test
    void anEmptyTreeStaysEmpty() {
        BstRebalance rebalance = BstRebalance.of(null);
        assertNull(rebalance.rebalance());
        assertEquals(0, rebalance.nodes());
        assertEquals(1, rebalance.calls());
        assertTrue(rebalance.orderValues().isEmpty());
    }

    @Test
    void oneValueStaysOneNode() {
        BstNode one = BstRebalance.of(new BstNode(42)).rebalance();
        assertEquals(42, one.value);
        assertNull(one.left);
        assertNull(one.right);
        assertEquals(1, BstBalanced.height(one));
    }

    @Test
    void everyRandomTreeKeepsItsOrderAndBecomesBalanced() {
        Random random = new Random(1918L);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(25);
            int[] stream = new int[size];
            for (int i = 0; i < size; i++) {
                stream[i] = 1 + random.nextInt(60);
            }
            BstNode original = BstEngine.of(stream).root();
            BstNode balanced = BstRebalance.of(original).rebalance();
            assertArrayEquals(orderOf(original, false), orderOf(balanced, false), "round " + round);
            assertTrue(BstBalanced.balanced(balanced), "round " + round);
            int bound = 1;
            while ((1 << bound) - 1 < orderOf(original, false).length) {
                bound++;
            }
            assertTrue(BstBalanced.height(balanced) <= bound, "round " + round);
        }
    }

    @Test
    void theRebuildMakesTheSmallestPossibleHeight() {
        for (int size = 1; size <= 31; size++) {
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = i + 1;
            }
            BstNode balanced = BstRebalance.of(BstPreorder.of(values).build()).rebalance();
            int smallest = 1;
            int room = 1;
            while (room < size) {
                room = room * 2 + 1;
                smallest++;
            }
            assertEquals(smallest, BstBalanced.height(balanced), "size " + size);
        }
    }

    @Test
    void aRepeatedValueIsKeptOncePerNode() {
        BstNode root = new BstNode(2, new BstNode(1), new BstNode(2));
        BstNode balanced = BstRebalance.of(root).rebalance();
        assertArrayEquals(new int[] {1, 2, 2}, orderOf(balanced, false));
        assertTrue(BstBalanced.balanced(balanced));
    }

    @Test
    void theCountsResetBetweenRebalances() {
        BstRebalance rebalance = BstRebalance.of(BstEngine.of(1, 2, 3, 4, 5, 6, 7).root());
        rebalance.rebalance();
        int calls = rebalance.calls();
        rebalance.rebalance();
        assertEquals(calls, rebalance.calls());
        assertEquals(7, rebalance.nodes());
    }
}
