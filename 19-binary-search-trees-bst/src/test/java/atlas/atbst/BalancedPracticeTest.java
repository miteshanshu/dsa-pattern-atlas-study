package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings: an array that can be indexed, and a list that cannot. */
class BalancedPracticeTest {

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
    void q108BuildsTheOfficialExample() {
        BstNode root = Q108.sortedArrayToBST(LESSON);
        assertArrayEquals(LESSON, orderOf(root, false));
        assertTrue(BstBalanced.balanced(root));
        assertEquals(3, BstBalanced.height(root));
    }

    @Test
    void q108BuildsNothingFromAnEmptyArray() {
        assertNull(Q108.sortedArrayToBST(new int[] {}));
    }

    @Test
    void q108BuildsOneNode() {
        BstNode root = Q108.sortedArrayToBST(new int[] {7});
        assertEquals(7, root.value);
        assertNull(root.left);
        assertNull(root.right);
    }

    @Test
    void q108AgreesWithTheEngineOnRandomArrays() {
        Random random = new Random(108108L);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(25);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = i * 3 - 20;
            }
            assertArrayEquals(orderOf(BstBalanced.of(values).build(), true),
                    orderOf(Q108.sortedArrayToBST(values), true), "round " + round);
        }
    }

    @Test
    void q109BuildsTheOfficialExample() {
        BstNode root = Q109.sortedListToBST(BstBalanced.Chain.of(LESSON));
        assertArrayEquals(new int[] {0, -3, -10, 9, 5}, orderOf(root, true));
        assertArrayEquals(LESSON, orderOf(root, false));
        assertTrue(BstBalanced.balanced(root));
    }

    @Test
    void q109MatchesTheListFormOfTheEngine() {
        BstBalanced.FromList list = new BstBalanced.FromList();
        assertArrayEquals(orderOf(list.build(BstBalanced.Chain.of(LESSON)), true),
                orderOf(Q109.sortedListToBST(BstBalanced.Chain.of(LESSON)), true));
    }

    @Test
    void q109HandlesTheEmptyAndSingleCases() {
        assertNull(Q109.sortedListToBST(null));
        BstNode one = Q109.sortedListToBST(BstBalanced.Chain.of(5));
        assertEquals(5, one.value);
        assertNull(one.left);
        assertNull(one.right);
    }

    @Test
    void q109AgreesWithTheArrayReadingOnRandomValues() {
        Random random = new Random(109109L);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(25);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = i * 2 + 1;
            }
            BstNode byList = Q109.sortedListToBST(BstBalanced.Chain.of(values));
            assertArrayEquals(values, orderOf(byList, false), "round " + round);
            assertTrue(BstBalanced.balanced(byList), "round " + round);
        }
    }
}
