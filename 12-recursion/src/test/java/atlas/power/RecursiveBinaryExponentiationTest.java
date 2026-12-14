package atlas.power;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RecursiveBinaryExponentiationTest {
    @Test
    void lessonExamples() {
        assertEquals(243, RecursiveBinaryExponentiation.power(3, 5, 1000));
        assertEquals(24, RecursiveBinaryExponentiation.power(2, 10, 1000));
        assertEquals(73741817, RecursiveBinaryExponentiation.power(2, 30, 1_000_000_007L));
        assertEquals(1, RecursiveBinaryExponentiation.power(0, 0, 9));
        assertEquals(0, RecursiveBinaryExponentiation.power(9, 3, 3));
        assertEquals("101", RecursiveBinaryExponentiation.exponentBits(5));
        assertEquals("0", RecursiveBinaryExponentiation.exponentBits(0));
        assertEquals(List.of("return 81 0 1", "return 81 1 81", "return 9 2 81", "return 3 4 81", "return 3 5 243"), RecursiveBinaryExponentiation.returnTrace(3, 5, 1000));
        assertEquals(5, RecursiveBinaryExponentiation.callCount(5));
        assertEquals(4, RecursiveBinaryExponentiation.multiplicationCount(5));
    }

    @Test
    void badInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> RecursiveBinaryExponentiation.power(2, -1, 7));
        assertThrows(IllegalArgumentException.class, () -> RecursiveBinaryExponentiation.power(-2, 1, 7));
        assertThrows(IllegalArgumentException.class, () -> RecursiveBinaryExponentiation.power(2, 1, 0));
        assertThrows(IllegalArgumentException.class, () -> RecursiveBinaryExponentiation.power(Integer.MAX_VALUE + 1L, 1, 7));
        assertThrows(IllegalArgumentException.class, () -> RecursiveBinaryExponentiation.returnTrace(2, -1, 7));
        assertThrows(IllegalArgumentException.class, () -> RecursiveBinaryExponentiation.callCount(-1));
        assertThrows(IllegalArgumentException.class, () -> RecursiveBinaryExponentiation.exponentBits(-1));
    }

    @Test
    void powersMatchTheLoopAndBigIntegersIncludingTheLargestExponent() {
        Random r = new Random(2046);
        for (int e = 0; e <= 500; e++) {
            long base = r.nextInt(Integer.MAX_VALUE), mod = 1 + r.nextInt(Integer.MAX_VALUE);
            assertEquals(PowerOracle.byLoop(base, e, mod), RecursiveBinaryExponentiation.power(base, e, mod));
        }
        for (int rep = 0; rep < 3000; rep++) {
            long base = r.nextInt(Integer.MAX_VALUE), mod = 1 + r.nextInt(Integer.MAX_VALUE);
            int e = r.nextInt(Integer.MAX_VALUE);
            assertEquals(PowerOracle.byBigInteger(base, e, mod), RecursiveBinaryExponentiation.power(base, e, mod), base + " " + e + " " + mod);
        }
        assertEquals(PowerOracle.byBigInteger(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE), RecursiveBinaryExponentiation.power(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE));
        assertEquals(PowerOracle.byBigInteger(Integer.MAX_VALUE, Integer.MAX_VALUE, 2), RecursiveBinaryExponentiation.power(Integer.MAX_VALUE, Integer.MAX_VALUE, 2));
    }

    @Test
    void callAndMultiplicationCountsMatchCountingThem() {
        for (int e = 0; e <= 5000; e++) {
            assertEquals(PowerOracle.countSquaring(e), RecursiveBinaryExponentiation.callCount(e));
            assertEquals(PowerOracle.multiplicationsSquaring(e), RecursiveBinaryExponentiation.multiplicationCount(e));
            assertEquals(RecursiveBinaryExponentiation.callCount(e), RecursiveBinaryExponentiation.returnTrace(3, e, 1_000_003L).size());
        }
        assertEquals(PowerOracle.countSquaring(Integer.MAX_VALUE), RecursiveBinaryExponentiation.callCount(Integer.MAX_VALUE));
        assertEquals(62, RecursiveBinaryExponentiation.callCount(Integer.MAX_VALUE));
        assertEquals(PowerOracle.countSquaring(1 << 30), RecursiveBinaryExponentiation.callCount(1 << 30));
    }
}
