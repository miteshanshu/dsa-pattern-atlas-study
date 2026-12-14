package atlas.atdpc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BitDpPracticeTest {

    private static boolean prime(int value) {
        if (value < 2) {
            return false;
        }
        for (int divisor = 2; divisor * divisor <= value; divisor++) {
            if (value % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    private static int counted(int value) {
        int remaining = value;
        int bits = 0;
        while (remaining != 0) {
            bits += remaining & 1;
            remaining >>>= 1;
        }
        return bits;
    }

    @Test
    void official191Examples() {
        assertEquals(3, Q191.hammingWeight(11));
        assertEquals(1, Q191.hammingWeight(128));
        assertEquals(30, Q191.hammingWeight(2147483645));
    }

    @Test
    void official191Edges() {
        assertEquals(0, Q191.hammingWeight(0));
        assertEquals(1, Q191.hammingWeight(1));
        assertEquals(31, Q191.hammingWeight(2147483647));
        assertThrows(IllegalArgumentException.class, () -> Q191.hammingWeight(-1));
    }

    @Test
    void official762Examples() {
        assertEquals(4, Q762.countPrimeSetBits(6, 10));
        assertEquals(5, Q762.countPrimeSetBits(10, 15));
    }

    @Test
    void official762Edges() {
        assertEquals(0, Q762.countPrimeSetBits(1, 1));
        assertEquals(1, Q762.countPrimeSetBits(2, 3));
        assertEquals(0, Q762.countPrimeSetBits(1, 2));
        assertThrows(IllegalArgumentException.class, () -> Q762.countPrimeSetBits(0, 5));
        assertThrows(IllegalArgumentException.class, () -> Q762.countPrimeSetBits(5, 4));
    }

    @Test
    void q191AgreesWithItsOwnShiftLoopOnFiveHundredValues() {
        Random random = new Random(191);
        for (int i = 0; i < 500; i++) {
            int value = random.nextInt(Integer.MAX_VALUE);
            assertEquals(counted(value), Q191.hammingWeight(value), "value " + value);
        }
    }

    @Test
    void q762AgreesWithCountingEveryValueOnThreeHundredRanges() {
        Random random = new Random(762);
        for (int i = 0; i < 300; i++) {
            int left = random.nextInt(999_000) + 1;
            int right = left + random.nextInt(1000);
            int expected = 0;
            for (int value = left; value <= right; value++) {
                if (prime(counted(value))) {
                    expected++;
                }
            }
            assertEquals(expected, Q762.countPrimeSetBits(left, right), "range " + left + " " + right);
        }
    }

    @Test
    void bothProblemsRefuseABadInput() {
        assertThrows(IllegalArgumentException.class, () -> Q191.hammingWeight(-7));
        assertThrows(IllegalArgumentException.class, () -> Q762.countPrimeSetBits(-1, 4));
        assertThrows(IllegalArgumentException.class, () -> Q762.countPrimeSetBits(9, 8));
    }
}
