package atlas.atshift;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ShiftWalkTest {

    private static final int[] MOVES = {1, 1, -2, -1};

    @Test
    @DisplayName("the lesson chain runs thirteen to twenty-six, twenty, five and two")
    void lessonChain() {
        assertArrayEquals(new int[] {13, 26, 20, 5, 2}, ShiftWalk.run(13, 5, MOVES, new ShiftStats()));
    }

    @Test
    @DisplayName("the lesson reads four steps, two each way and two bits lost")
    void lessonCounters() {
        ShiftStats stats = new ShiftStats();
        ShiftWalk.run(13, 5, MOVES, stats);
        assertEquals("steps 4 lefts 2 rights 2 bitsLost 2", stats.toString());
    }

    @Test
    @DisplayName("a left shift drops the bits it pushes past the width, and reports how many")
    void leftShiftsDropHighBits() {
        assertEquals(26, Shift.left(13, 1, 5));
        assertEquals(20, Shift.left(26, 1, 5));
        assertEquals(1, Shift.lostLeft(26, 1, 5));
        assertEquals(0, Shift.lostLeft(13, 1, 5));
        assertEquals(0, Shift.left(13, 5, 5));
    }

    @Test
    @DisplayName("a right shift drops the low bits, and reports how many")
    void rightShiftsDropLowBits() {
        assertEquals(5, Shift.right(20, 2, 5));
        assertEquals(2, Shift.right(5, 1, 5));
        assertEquals(1, Shift.lostRight(5, 1, 5));
        assertEquals(13, Shift.right(13, 0, 5));
    }

    @Test
    @DisplayName("a width is measured from the highest set bit, and zero takes one bit")
    void widths() {
        assertEquals(4, Shift.widthOf(13));
        assertEquals(1, Shift.widthOf(1));
        assertEquals(1, Shift.widthOf(0));
        assertEquals(5, Shift.widthOf(16));
        assertThrows(IllegalArgumentException.class, () -> Shift.widthOf(-1));
    }

    @Test
    @DisplayName("the chain agrees with a power of two oracle on five hundred random chains")
    void chainAgreesWithOracle() {
        Random random = new Random(1702);
        for (int trial = 0; trial < 500; trial++) {
            int width = 1 + random.nextInt(8);
            int start = random.nextInt(1 << width);
            int steps = 1 + random.nextInt(4);
            int[] moves = new int[steps];
            for (int step = 0; step < steps; step++) {
                int move = random.nextInt(2 * width + 1) - width;
                moves[step] = move == 0 ? 1 : move;
            }
            assertArrayEquals(ShiftOracle.run(start, width, moves),
                    ShiftWalk.run(start, width, moves, new ShiftStats()), "trial " + trial);
        }
    }

    @Test
    @DisplayName("a mask of a width is that many ones, and a width outside the range is refused")
    void masks() {
        assertEquals(31, Shift.mask(5));
        assertEquals(1, Shift.mask(1));
        assertThrows(IllegalArgumentException.class, () -> Shift.mask(0));
        assertThrows(IllegalArgumentException.class, () -> Shift.mask(31));
    }

    @Test
    @DisplayName("a shift past the width, a value that does not fit and a move of zero are refused")
    void refusals() {
        assertThrows(IllegalArgumentException.class, () -> Shift.left(13, 6, 5));
        assertThrows(IllegalArgumentException.class, () -> Shift.left(13, -1, 5));
        assertThrows(IllegalArgumentException.class, () -> Shift.left(32, 1, 5));
        assertThrows(IllegalArgumentException.class, () -> Shift.left(-1, 1, 5));
        assertThrows(IllegalArgumentException.class, () -> Shift.right(13, 6, 5));
        assertThrows(IllegalArgumentException.class, () -> ShiftWalk.run(13, 5, null, new ShiftStats()));
        assertThrows(IllegalArgumentException.class, () -> ShiftWalk.run(13, 5, MOVES, null));
        assertThrows(IllegalArgumentException.class, () -> ShiftWalk.run(32, 5, MOVES, new ShiftStats()));
        assertThrows(IllegalArgumentException.class,
                () -> ShiftWalk.run(13, 5, new int[] {0}, new ShiftStats()));
        assertThrows(IllegalArgumentException.class, () -> ShiftOracle.run(13, 5, null));
        assertThrows(IllegalArgumentException.class, () -> ShiftOracle.run(13, 5, new int[] {0}));
    }

    @Test
    @DisplayName("a chain of no moves answers its start")
    void noMoves() {
        assertArrayEquals(new int[] {13}, ShiftWalk.run(13, 5, new int[0], new ShiftStats()));
        assertArrayEquals(new int[] {13}, ShiftOracle.run(13, 5, new int[0]));
    }
}
