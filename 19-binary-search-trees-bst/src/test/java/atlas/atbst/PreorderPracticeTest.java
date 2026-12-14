package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings: one order with a bound, and two orders with a count. */
class PreorderPracticeTest {

    private static void collect(BstNode node, List<Integer> out, boolean pre) {
        if (node == null) {
            return;
        }
        if (pre) {
            out.add(node.value);
        }
        collect(node.left, out, pre);
        if (!pre) {
            out.add(node.value);
        }
        collect(node.right, out, pre);
    }

    private static int[] orderOf(BstNode node, boolean pre) {
        List<Integer> out = new ArrayList<>();
        collect(node, out, pre);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }

    @Test
    void q1008BuildsTheFirstOfficialExample() {
        BstNode root = Q1008.bstFromPreorder(new int[] {8, 5, 1, 7, 10, 12});
        assertArrayEquals(new int[] {1, 5, 7, 8, 10, 12}, orderOf(root, false));
        assertArrayEquals(new int[] {8, 5, 1, 7, 10, 12}, orderOf(root, true));
    }

    @Test
    void q1008BuildsTheSecondOfficialExample() {
        BstNode root = Q1008.bstFromPreorder(new int[] {1, 3});
        assertEquals(1, root.value);
        assertEquals(3, root.right.value);
        assertNull(root.left);
    }

    @Test
    void q1008AgreesWithTheInsertionBuildOnRandomSequences() {
        Random random = new Random(1616L);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(15);
            int[] stream = new int[size];
            for (int i = 0; i < size; i++) {
                stream[i] = 1 + random.nextInt(40);
            }
            int[] pre = orderOf(BstEngine.of(stream).root(), true);
            assertArrayEquals(orderOf(BstPreorder.of(pre).build(), false),
                    orderOf(Q1008.bstFromPreorder(pre), false), "round " + round);
        }
    }

    @Test
    void q105BuildsTheOfficialExample() {
        BstNode root = Q105.buildTree(new int[] {3, 9, 20, 15, 7}, new int[] {9, 3, 15, 20, 7});
        assertArrayEquals(new int[] {3, 9, 20, 15, 7}, orderOf(root, true));
        assertArrayEquals(new int[] {9, 3, 15, 20, 7}, orderOf(root, false));
    }

    @Test
    void q105RebuildsRandomTreesFromTheirTwoOrders() {
        Random random = new Random(105105L);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(15);
            int[] stream = new int[size];
            for (int i = 0; i < size; i++) {
                stream[i] = 1 + random.nextInt(40);
            }
            BstNode original = BstEngine.of(stream).root();
            BstNode rebuilt = Q105.buildTree(orderOf(original, true), orderOf(original, false));
            assertArrayEquals(orderOf(original, true), orderOf(rebuilt, true), "round " + round);
        }
    }

    @Test
    void q105BuildsOneNode() {
        BstNode root = Q105.buildTree(new int[] {7}, new int[] {7});
        assertEquals(7, root.value);
        assertNull(root.left);
        assertNull(root.right);
    }

    @Test
    void q105BuildsNothingFromTwoEmptyOrders() {
        assertNull(Q105.buildTree(new int[] {}, new int[] {}));
        assertNull(Q1008.bstFromPreorder(new int[] {}));
    }
}
