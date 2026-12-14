package atlas.atkbit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class KbitPracticeTest {

    /** The power of four found by dividing by four while it stays whole, used as the check on 342. */
    private static boolean slowPowerOfFour(int n) {
        if (n <= 0) {
            return false;
        }
        int held = n;
        while (held % 4 == 0) {
            held /= 4;
        }
        return held == 1;
    }

    /** The gap found by writing the bits out and measuring between the ones, used as the check on 868. */
    private static int slowGap(int n) {
        String bits = Integer.toBinaryString(n);
        int best = 0;
        int previous = -1;
        for (int position = 0; position < bits.length(); position++) {
            if (bits.charAt(bits.length() - 1 - position) == '1') {
                if (previous >= 0 && position - previous > best) {
                    best = position - previous;
                }
                previous = position;
            }
        }
        return best;
    }

    @Test
    @DisplayName("342 answers all three of its official examples")
    void powerOfFourOfficial() {
        assertTrue(Q342.isPowerOfFour(16));
        assertFalse(Q342.isPowerOfFour(5));
        assertTrue(Q342.isPowerOfFour(1));
    }

    @Test
    @DisplayName("342 refuses zero and negative numbers and takes one, four and the largest power of four")
    void powerOfFourEdges() {
        assertFalse(Q342.isPowerOfFour(0));
        assertFalse(Q342.isPowerOfFour(-16));
        assertTrue(Q342.isPowerOfFour(4));
        assertFalse(Q342.isPowerOfFour(8));
        assertFalse(Q342.isPowerOfFour(2));
        assertTrue(Q342.isPowerOfFour(1 << 30));
        assertFalse(Q342.isPowerOfFour(Integer.MAX_VALUE));
    }

    @Test
    @DisplayName("342 agrees with a division by four on five hundred random numbers")
    void powerOfFourRandom() {
        Random random = new Random(342);
        for (int trial = 0; trial < 500; trial++) {
            int n = random.nextInt(Integer.MAX_VALUE);
            assertEquals(slowPowerOfFour(n), Q342.isPowerOfFour(n), "trial " + trial + " on " + n);
        }
    }

    @Test
    @DisplayName("868 answers all three of its official examples")
    void gapOfficial() {
        assertEquals(2, Q868.binaryGap(22));
        assertEquals(0, Q868.binaryGap(8));
        assertEquals(2, Q868.binaryGap(5));
    }

    @Test
    @DisplayName("868 answers one and two with no pair and three with one")
    void gapEdges() {
        assertEquals(0, Q868.binaryGap(1));
        assertEquals(0, Q868.binaryGap(2));
        assertEquals(1, Q868.binaryGap(3));
        assertEquals(1, Q868.binaryGap(6));
        assertEquals(29, Q868.binaryGap(1 << 29 | 1));
        assertThrows(IllegalArgumentException.class, () -> Q868.binaryGap(0));
        assertThrows(IllegalArgumentException.class, () -> Q868.binaryGap(-5));
    }

    @Test
    @DisplayName("868 agrees with a written-out bit string on five hundred random numbers")
    void gapRandom() {
        Random random = new Random(868);
        for (int trial = 0; trial < 500; trial++) {
            int n = 1 + random.nextInt(1_000_000_000);
            assertEquals(slowGap(n), Q868.binaryGap(n), "trial " + trial + " on " + n);
        }
    }

    @Test
    @DisplayName("both answers are the same whichever way the bit is read")
    void bothReadTheSameBit() {
        int value = 13;
        boolean[] byMask = KbitWalk.run(value, 5, new int[] {0, 1, 2, 3, 4}, new KbitStats());
        boolean[] byOracle = KbitOracle.run(value, 5, new int[] {0, 1, 2, 3, 4});
        assertEquals(java.util.Arrays.toString(byMask), java.util.Arrays.toString(byOracle));
        assertTrue(byMask[3]);
        assertFalse(byMask[4]);
    }
}
