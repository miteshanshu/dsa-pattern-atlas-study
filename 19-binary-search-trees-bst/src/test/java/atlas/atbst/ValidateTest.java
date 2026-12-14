package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The sixth row's lesson: the bounded reading, the ordered reading and what each one visits. */
class ValidateTest {

    private static BstNode lesson() {
        return new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
    }

    private static BstNode wrongShape() {
        return BstNode.fromQueue(new Integer[] {10, 5, 15, null, null, 6, 20});
    }

    @Test
    void theLessonTreeIsValidInEveryReading() {
        BstValidate validate = new BstValidate();
        assertTrue(validate.bounded(lesson()));
        assertEquals(7, validate.visits());
        validate.reset();
        assertTrue(validate.inorder(lesson()));
        assertEquals(7, validate.visits());
        validate.reset();
        assertTrue(validate.inorderStack(lesson()));
        assertEquals(7, validate.visits());
    }

    @Test
    void theCheapReadingAcceptsTheWrongShape() {
        BstNode wrong = wrongShape();
        assertTrue(BstEngine.wrapping(wrong).isValidLocal());
        BstValidate validate = new BstValidate();
        assertFalse(validate.bounded(wrong));
        assertEquals(4, validate.visits());
    }

    @Test
    void theBoundedReadingNamesTheInterval() {
        assertEquals("value 6 outside (10, 15)", new BstValidate().boundedViolation(wrongShape()));
    }

    @Test
    void theOrderedReadingRefusesTheSameShape() {
        BstNode wrong = wrongShape();
        assertArrayEquals(new int[] {5, 10, 6, 15, 20}, BstEngine.wrapping(wrong).inorderOf(wrong));
        BstValidate validate = new BstValidate();
        assertFalse(validate.inorder(wrong));
        assertEquals(3, validate.visits());
        assertEquals("6 after 10", validate.inorderViolation(wrong));
    }

    @Test
    void aRepeatedValueIsRefusedByTheOpenInterval() {
        BstNode repeated = BstNode.fromQueue(new Integer[] {10, 10, 15});
        BstValidate validate = new BstValidate();
        assertFalse(validate.bounded(repeated));
        assertEquals(2, validate.visits());
        assertEquals("value 10 outside (none below, 10)", validate.boundedViolation(repeated));
        assertFalse(validate.inorder(repeated));
    }

    @Test
    void aSingleNodeAndAnEmptyShapeAreValid() {
        BstValidate validate = new BstValidate();
        assertTrue(validate.bounded(new BstNode(42)));
        assertEquals(1, validate.visits());
        validate.reset();
        assertTrue(validate.bounded(null));
        assertEquals(0, validate.visits());
        assertTrue(validate.inorder(null));
        assertTrue(validate.inorderStack(null));
        assertEquals("", validate.boundedViolation(null));
        assertEquals("", validate.inorderViolation(null));
    }

    @Test
    void theThreeReadingsAgreeOnRandomShapes() {
        Random random = new Random(1906);
        for (int round = 0; round < 300; round++) {
            Integer[] slots = new Integer[1 + random.nextInt(9)];
            for (int i = 0; i < slots.length; i++) {
                slots[i] = random.nextInt(6) == 0 ? null : 1 + random.nextInt(20);
            }
            if (slots[0] == null) {
                slots[0] = 1 + random.nextInt(20);
            }
            for (int i = 1; i < slots.length; i++) {
                if (slots[(i - 1) / 2] == null) {
                    slots[i] = null;
                }
            }
            BstNode shape = BstNode.fromSlots(slots);
            boolean bounded = new BstValidate().bounded(shape);
            boolean ordered = new BstValidate().inorder(shape);
            boolean stacked = new BstValidate().inorderStack(shape);
            assertEquals(bounded, ordered, Arrays.toString(slots));
            assertEquals(bounded, stacked, Arrays.toString(slots));
            int[] order = BstEngine.wrapping(shape).inorderOf(shape);
            boolean sorted = true;
            for (int i = 1; i < order.length; i++) {
                if (order[i] <= order[i - 1]) {
                    sorted = false;
                }
            }
            assertEquals(sorted, bounded, Arrays.toString(slots));
        }
    }

    @Test
    void aChainNeedsNoPendingCalls() {
        int[] values = new int[300];
        for (int i = 0; i < values.length; i++) {
            values[i] = i + 1;
        }
        BstNode chain = new BstInsert().build(values);
        BstValidate validate = new BstValidate();
        assertTrue(validate.inorderStack(chain));
        assertEquals(300, validate.visits());
        validate.reset();
        assertTrue(validate.bounded(chain));
        assertEquals(300, validate.visits());
    }

    @Test
    void aValidShapeHasNoViolationToReport() {
        BstValidate validate = new BstValidate();
        assertEquals("", validate.boundedViolation(lesson()));
        assertEquals("", validate.inorderViolation(lesson()));
    }
}
