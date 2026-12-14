package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings: rebalancing a search tree, and rebuilding from two orders. */
class RebalancePracticeTest {

    private static void fill(BstNode node, List<Integer> out, int mode) {
        if (node == null) {
            return;
        }
        if (mode == 1) {
            out.add(node.value);
        }
        fill(node.left, out, mode);
        if (mode == 0) {
            out.add(node.value);
        }
        fill(node.right, out, mode);
        if (mode == 2) {
            out.add(node.value);
        }
    }

    private static int[] orderOf(BstNode node, int mode) {
        List<Integer> out = new ArrayList<>();
        fill(node, out, mode);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }

    @Test
    void q1382BalancesTheOfficialExample() {
        BstNode root = Q1382.balanceBST(BstEngine.of(1, 2, 3, 4).root());
        assertArrayEquals(new int[] {1, 2, 3, 4}, orderOf(root, 0));
        assertTrue(BstBalanced.balanced(root));
        assertEquals(3, BstBalanced.height(root));
    }

    @Test
    void q1382LeavesAnEmptyTreeEmpty() {
        assertNull(Q1382.balanceBST(null));
    }

    @Test
    void q1382BalancesEveryRandomTree() {
        Random random = new Random(1382L);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(20);
            int[] stream = new int[size];
            for (int i = 0; i < size; i++) {
                stream[i] = 1 + random.nextInt(40);
            }
            BstNode original = BstEngine.of(stream).root();
            BstNode balanced = Q1382.balanceBST(original);
            assertArrayEquals(orderOf(original, 0), orderOf(balanced, 0), "round " + round);
            assertTrue(BstBalanced.balanced(balanced), "round " + round);
        }
    }

    @Test
    void q889BuildsTheOfficialExample() {
        BstNode root = Q889.constructFromPrePost(new int[] {1, 2, 4, 5, 3, 6, 7},
                new int[] {4, 5, 2, 6, 7, 3, 1});
        assertArrayEquals(new int[] {1, 2, 4, 5, 3, 6, 7}, orderOf(root, 1));
        assertArrayEquals(new int[] {4, 5, 2, 6, 7, 3, 1}, orderOf(root, 2));
        assertEquals(3, BstBalanced.height(root));
    }

    @Test
    void q889BuildsOneNode() {
        BstNode root = Q889.constructFromPrePost(new int[] {1}, new int[] {1});
        assertEquals(1, root.value);
        assertNull(root.left);
        assertNull(root.right);
    }

    @Test
    void q889BuildsNothingFromTwoEmptyOrders() {
        assertNull(Q889.constructFromPrePost(new int[] {}, new int[] {}));
    }

    @Test
    void q889RebuildsRandomTreesFromTheirTwoOrders() {
        Random random = new Random(889889L);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(15);
            int[] stream = new int[size];
            for (int i = 0; i < size; i++) {
                stream[i] = 1 + random.nextInt(30);
            }
            BstNode original = BstEngine.of(stream).root();
            BstNode rebuilt = Q889.constructFromPrePost(orderOf(original, 1), orderOf(original, 2));
            assertArrayEquals(orderOf(original, 1), orderOf(rebuilt, 1), "round " + round);
            assertArrayEquals(orderOf(original, 2), orderOf(rebuilt, 2), "round " + round);
        }
    }
}
