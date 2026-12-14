package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The lesson's readings, the two shapes of a broken order, and the array form agreeing. */
class SwapTest {

    private static BstNode lesson() {
        return BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
    }

    private static void inorder(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        inorder(node.left, out);
        out.add(node.value);
        inorder(node.right, out);
    }

    private static int[] inorderOf(BstNode node) {
        List<Integer> out = new ArrayList<>();
        inorder(node, out);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }

    @Test
    void theLessonOrderShowsTwoDescents() {
        BstSwaps swaps = BstSwaps.of(BstSwaps.exchange(lesson(), 20, 60)).detect();
        assertEquals(List.of(60, 30, 40, 50, 20, 70, 80), swaps.orderValues());
        assertEquals(2, swaps.inversions());
        assertEquals(6, swaps.comparisons());
    }

    @Test
    void theFirstDescentNamesTheLargerAndTheLastTheSmaller() {
        BstSwaps swaps = BstSwaps.of(BstSwaps.exchange(lesson(), 20, 60)).detect();
        assertEquals(60, swaps.firstValue());
        assertEquals(20, swaps.secondValue());
        assertFalse(swaps.adjacentPair());
    }

    @Test
    void repairingTheLessonTreeRestoresTheOrder() {
        BstSwaps swaps = BstSwaps.of(BstSwaps.exchange(lesson(), 20, 60)).detect();
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, inorderOf(swaps.repaired()));
    }

    @Test
    void neighboursInTheOrderBreakItOnce() {
        BstNode chain = BstEngine.of(10, 20, 30).root();
        BstSwaps swaps = BstSwaps.of(BstSwaps.exchange(chain, 20, 30)).detect();
        assertEquals(1, swaps.inversions());
        assertEquals(2, swaps.comparisons());
        assertEquals(30, swaps.firstValue());
        assertEquals(20, swaps.secondValue());
        assertTrue(swaps.adjacentPair());
    }

    @Test
    void aCleanTreeNeverDecreases() {
        BstSwaps swaps = BstSwaps.of(lesson()).detect();
        assertEquals(0, swaps.inversions());
        assertEquals(6, swaps.comparisons());
        assertFalse(swaps.found());
        assertThrows(IllegalStateException.class, swaps::firstValue);
        assertThrows(IllegalStateException.class, swaps::secondValue);
    }

    @Test
    void anEmptyTreeHasNothingToCompare() {
        BstSwaps swaps = BstSwaps.of(null).detect();
        assertEquals(0, swaps.comparisons());
        assertEquals(0, swaps.inversions());
        assertTrue(swaps.orderValues().isEmpty());
        assertFalse(swaps.found());
    }

    @Test
    void theArrayFormAgreesWithTheWalk() {
        Random random = new Random(1915L);
        for (int round = 0; round < 200; round++) {
            BstEngine engine = new BstEngine();
            for (int i = 0; i < 12; i++) {
                engine.insert(random.nextInt(100));
            }
            BstNode clean = engine.root();
            int[] order = engine.inorder();
            int one = order.length < 2 ? 0 : order[random.nextInt(order.length)];
            int other = order.length < 2 ? 0 : order[random.nextInt(order.length)];
            BstSwaps swaps = BstSwaps.of(BstSwaps.exchange(clean, one, other)).detect();
            BstSwaps.ArrayForm form = new BstSwaps.ArrayForm(swaps.orderValues().stream()
                    .mapToInt(Integer::intValue).toArray());
            assertEquals(swaps.inversions(), form.inversions(), "round " + round);
            assertEquals(swaps.comparisons(), form.comparisons(), "round " + round);
            assertEquals(swaps.found(), form.inversions() > 0, "round " + round);
            if (swaps.found()) {
                assertEquals(swaps.firstValue(), form.firstValue(), "round " + round);
                assertEquals(swaps.secondValue(), form.secondValue(), "round " + round);
                assertArrayEquals(inorderOf(swaps.repaired()), form.repaired(), "round " + round);
            }
        }
    }

    @Test
    void theArrayFormRepairsByPosition() {
        BstSwaps.ArrayForm form = new BstSwaps.ArrayForm(new int[] {60, 30, 40, 50, 20, 70, 80});
        assertEquals(2, form.inversions());
        assertEquals(6, form.comparisons());
        assertEquals(60, form.firstValue());
        assertEquals(20, form.secondValue());
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, form.repaired());
    }

    @Test
    void exchangingValuesKeepsTheShape() {
        BstNode clean = lesson();
        BstNode broken = BstSwaps.exchange(clean, 20, 60);
        assertEquals(clean.left.value, broken.left.value);
        assertEquals(clean.right.value, broken.right.value);
        assertEquals(clean.left.right.value, broken.left.right.value);
        assertEquals(clean.right.right.value, broken.right.right.value);
        assertEquals(60, broken.left.left.value);
        assertEquals(20, broken.right.left.value);
    }
}
