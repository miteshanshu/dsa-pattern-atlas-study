package atlas.atpow;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PowPracticeTest {

    @Test
    void official231Examples() {
        assertTrue(Q231.isPowerOfTwo(1));
        assertTrue(Q231.isPowerOfTwo(16));
        assertFalse(Q231.isPowerOfTwo(3));
    }

    @Test
    void official231Edges() {
        assertFalse(Q231.isPowerOfTwo(0));
        assertFalse(Q231.isPowerOfTwo(-16));
        assertFalse(Q231.isPowerOfTwo(Integer.MIN_VALUE));
        assertTrue(Q231.isPowerOfTwo(1 << 30));
        assertFalse(Q231.isPowerOfTwo((1 << 30) + 1));
    }

    @Test
    void official338Examples() {
        assertArrayEquals(new int[] {0, 1, 1}, Q338.countBits(2));
        assertArrayEquals(new int[] {0, 1, 1, 2, 1, 2}, Q338.countBits(5));
    }

    @Test
    void official338ZeroAndOne() {
        assertArrayEquals(new int[] {0}, Q338.countBits(0));
        assertArrayEquals(new int[] {0, 1}, Q338.countBits(1));
    }

    @Test
    void q231AgreesWithTheOracleOnFiveHundredRandomValues() {
        Random random = new Random(231);
        for (int i = 0; i < 500; i++) {
            int n = random.nextInt(1 << 20);
            String bits = Integer.toBinaryString(n);
            assertTrue(Q231.isPowerOfTwo(n) == PowOracle.isPower(bits), "value " + n);
        }
    }

    @Test
    void q338AgreesWithTheBuiltInCountOnFiveHundredRandomValues() {
        Random random = new Random(338);
        for (int i = 0; i < 500; i++) {
            int n = random.nextInt(2048);
            int[] ones = Q338.countBits(n);
            for (int value = 0; value <= n; value++) {
                assertTrue(ones[value] == Integer.bitCount(value), "value " + value);
            }
        }
    }

    @Test
    void negativeLengthIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> Q338.countBits(-1));
    }
}
