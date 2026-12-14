package atlas.atshift;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ShiftPracticeTest {

    /** The flips counted by shifting each number and comparing the low bits, used as the check on 2220. */
    private static int slowFlips(int start, int goal) {
        int flips = 0;
        int left = start;
        int right = goal;
        while (left != 0 || right != 0) {
            if ((left & 1) != (right & 1)) {
                flips++;
            }
            left >>= 1;
            right >>= 1;
        }
        return flips;
    }

    /** The alternation checked by writing the bits out and comparing neighbours, used as the check on 693. */
    private static boolean slowAlternating(int n) {
        String bits = Integer.toBinaryString(n);
        for (int i = 1; i < bits.length(); i++) {
            if (bits.charAt(i) == bits.charAt(i - 1)) {
                return false;
            }
        }
        return true;
    }

    @Test
    @DisplayName("2220 answers both of its official examples")
    void flipsOfficial() {
        assertEquals(3, Q2220.minBitFlips(10, 7));
        assertEquals(3, Q2220.minBitFlips(3, 4));
    }

    @Test
    @DisplayName("2220 answers equal numbers and a zero against a one")
    void flipsEdges() {
        assertEquals(0, Q2220.minBitFlips(7, 7));
        assertEquals(1, Q2220.minBitFlips(0, 1));
        assertEquals(5, Q2220.minBitFlips(0, 31));
        assertThrows(IllegalArgumentException.class, () -> Q2220.minBitFlips(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> Q2220.minBitFlips(0, -1));
    }

    @Test
    @DisplayName("2220 agrees with a shift and compare count on five hundred random pairs")
    void flipsRandom() {
        Random random = new Random(2220);
        for (int trial = 0; trial < 500; trial++) {
            int start = random.nextInt(1 << 20);
            int goal = random.nextInt(1 << 20);
            assertEquals(slowFlips(start, goal), Q2220.minBitFlips(start, goal), "trial " + trial);
        }
    }

    @Test
    @DisplayName("693 answers its three official examples")
    void alternatingOfficial() {
        assertTrue(Q693.hasAlternatingBits(5));
        assertFalse(Q693.hasAlternatingBits(7));
        assertFalse(Q693.hasAlternatingBits(11));
    }

    @Test
    @DisplayName("693 answers one, two, ten and the largest alternating number below the limit")
    void alternatingEdges() {
        assertTrue(Q693.hasAlternatingBits(1));
        assertTrue(Q693.hasAlternatingBits(2));
        assertTrue(Q693.hasAlternatingBits(10));
        assertFalse(Q693.hasAlternatingBits(3));
        assertThrows(IllegalArgumentException.class, () -> Q693.hasAlternatingBits(0));
        assertThrows(IllegalArgumentException.class, () -> Q693.hasAlternatingBits(-1));
    }

    @Test
    @DisplayName("693 agrees with a written-out bit string on five hundred random numbers")
    void alternatingRandom() {
        Random random = new Random(693);
        for (int trial = 0; trial < 500; trial++) {
            int n = 1 + random.nextInt(1 << 20);
            assertEquals(slowAlternating(n), Q693.hasAlternatingBits(n), "trial " + trial);
        }
    }

    @Test
    @DisplayName("a left shift is a multiplication and a right shift a division, inside the width")
    void shiftsAreScaling() {
        assertEquals(52, Shift.left(13, 2, 8));
        assertEquals(26, Shift.left(13, 1, 8));
        assertEquals(6, Shift.right(13, 1, 8));
        assertEquals(3, Shift.right(13, 2, 8));
        assertEquals(13, Shift.right(Shift.left(13, 2, 8), 2, 8));
    }
}
