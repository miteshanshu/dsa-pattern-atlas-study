package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The first row's lesson, its two readings of the rule, and the builders. */
class BstTest {

    private static BstEngine lesson() {
        return BstEngine.of(50, 30, 70, 20, 40, 60, 80);
    }

    @Test
    void lessonReadsTheOrder() {
        BstEngine engine = lesson();
        engine.reset();
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, engine.inorder());
        assertEquals(7, engine.visits());
    }

    @Test
    void lessonShapeAndExtremes() {
        BstEngine engine = lesson();
        assertEquals(7, engine.size());
        assertEquals(2, engine.height());
        engine.reset();
        assertEquals(20, engine.min());
        assertEquals(80, engine.max());
        assertEquals(4, engine.steps());
    }

    @Test
    void lessonIsAValidSearchTreeBothWays() {
        BstEngine engine = lesson();
        engine.reset();
        assertTrue(engine.isValidLocal());
        assertEquals(7, engine.visits());
        assertTrue(engine.isValidBounded());
        assertEquals("", engine.firstViolation());
    }

    @Test
    void searchCostsOneStepPerLevel() {
        BstEngine engine = lesson();
        engine.reset();
        assertTrue(engine.contains(40));
        assertEquals(3, engine.steps());
        engine.reset();
        assertFalse(engine.contains(45));
        assertEquals(3, engine.steps());
    }

    @Test
    void localRuleAcceptsTheWrongShape() {
        BstNode wrong = BstNode.fromQueue(new Integer[] {10, 5, 15, null, null, 6, 20});
        BstEngine engine = BstEngine.wrapping(wrong);
        engine.reset();
        assertArrayEquals(new int[] {5, 10, 6, 15, 20}, engine.inorder());
        assertEquals(5, engine.visits());
        assertTrue(engine.isValidLocal());
        assertFalse(engine.isValidBounded());
        assertEquals("value 6 outside (10, 15)", engine.firstViolation());
        assertArrayEquals(new int[] {10, 6}, engine.inversions());
    }

    @Test
    void equalValuesAreRefused() {
        BstEngine engine = BstEngine.wrapping(BstNode.fromQueue(new Integer[] {10, 5, 15, 10, null, null, 20}));
        assertFalse(engine.isValidLocal());
        assertFalse(engine.isValidBounded());
        assertEquals("value 10 outside (none below, 5)", engine.firstViolation());
    }

    @Test
    void singleNodeAndEmptyTree() {
        BstEngine one = BstEngine.of(7);
        assertEquals(1, one.size());
        assertEquals(0, one.height());
        assertTrue(one.isValidBounded());
        assertEquals(7, one.min());
        BstEngine empty = BstEngine.of();
        assertEquals(0, empty.size());
        assertEquals(-1, empty.height());
        assertEquals(0, empty.inorder().length);
        assertTrue(empty.isValidBounded());
        assertThrows(IllegalStateException.class, empty::min);
        assertThrows(IllegalStateException.class, empty::max);
    }

    @Test
    void buildersKeepTheirOwnShape() {
        BstEngine engine = lesson();
        assertArrayEquals(new Integer[] {50, 30, 70, 20, 40, 60, 80}, BstNode.toQueue(engine.root()));
        BstNode roundTrip = BstNode.fromSlots(BstNode.toQueue(engine.root()));
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, BstEngine.wrapping(roundTrip).inorder());
        BstNode slots = BstNode.fromSlots(new Integer[] {3, 0, 4, null, 2});
        assertArrayEquals(new Integer[] {3, 0, 4, null, 2}, BstNode.toQueue(slots));
        BstNode queue = BstNode.fromQueue(new Integer[] {3, 0, 4, null, 2, null, null, 1});
        assertArrayEquals(new Integer[] {3, 0, 4, null, 2, null, null, 1}, BstNode.toQueue(queue));
        assertThrows(IllegalArgumentException.class,
                () -> BstNode.fromSlots(new Integer[] {3, 0, 4, null, 2, null, null, 1}));
    }

    @Test
    void randomInsertionsAgreeWithTheirOrder() {
        Random random = new Random(1901);
        for (int round = 0; round < 300; round++) {
            int size = 1 + random.nextInt(40);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(200) - 100;
            }
            BstEngine engine = BstEngine.of(values);
            int[] order = engine.inorder();
            for (int i = 1; i < order.length; i++) {
                assertTrue(order[i - 1] < order[i], Arrays.toString(order));
            }
            assertTrue(engine.isValidBounded());
            assertEquals(engine.isValidBounded(), engine.isValidLocal());
            assertEquals("", engine.firstViolation());
            assertEquals(order.length, engine.size());
        }
    }
}
