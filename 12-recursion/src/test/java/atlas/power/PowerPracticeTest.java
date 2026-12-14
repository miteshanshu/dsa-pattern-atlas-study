package atlas.power;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PowerPracticeTest {
    @Test
    void powerOfThreeExamplesAndTheLoopOracle() {
        PowerOfThree p = new PowerOfThree();
        assertEquals(true, p.isPowerOfThree(27));
        assertEquals(false, p.isPowerOfThree(0));
        assertEquals(false, p.isPowerOfThree(-1));
        assertEquals(true, p.isPowerOfThree(1));
        assertEquals(false, p.isPowerOfThree(Integer.MIN_VALUE));
        for (int n = -50; n <= 5000; n++) assertEquals(PowerOracle.isPowerOfThreeByLoop(n), p.isPowerOfThree(n), "n=" + n);
        long power = 1;
        for (int i = 0; i <= 19; i++, power *= 3) {
            assertEquals(true, p.isPowerOfThree((int) power));
            if (power > 1) {
                assertEquals(false, p.isPowerOfThree((int) power - 1));
                assertEquals(false, p.isPowerOfThree((int) power + 1));
            }
        }
        assertEquals(false, p.isPowerOfThree(Integer.MAX_VALUE));
        Random r = new Random(326);
        for (int rep = 0; rep < 5000; rep++) {
            int n = r.nextInt();
            assertEquals(PowerOracle.isPowerOfThreeByLoop(n), p.isPowerOfThree(n), "n=" + n);
        }
    }

    @Test
    void monkeyCollisionsExamplesAndTwoOracles() {
        MonkeyCollisions m = new MonkeyCollisions();
        assertEquals(6, m.monkeyMove(3));
        assertEquals(14, m.monkeyMove(4));
        for (int n = 3; n <= 16; n++) {
            long want = PowerOracle.monkeysByEnumeration(n);
            assertEquals(want, m.monkeyMove(n), "n=" + n);
            assertEquals(want, PowerOracle.byBigInteger(2, n, 1_000_000_007L) - 2, "n=" + n);
        }
        Random r = new Random(2550);
        for (int rep = 0; rep < 3000; rep++) {
            int n = 3 + r.nextInt(1_000_000_000 - 2);
            long want = (PowerOracle.byBigInteger(2, n, 1_000_000_007L) - 2 + 1_000_000_007L) % 1_000_000_007L;
            assertEquals(want, m.monkeyMove(n), "n=" + n);
        }
        assertEquals((PowerOracle.byBigInteger(2, 1_000_000_000, 1_000_000_007L) - 2 + 1_000_000_007L) % 1_000_000_007L, m.monkeyMove(1_000_000_000));
    }

    @Test
    void subsequenceWidthsExamplesAndTwoOracles() {
        SubsequenceWidths s = new SubsequenceWidths();
        assertEquals(6, s.sumSubseqWidths(new int[] {2, 1, 3}));
        assertEquals(0, s.sumSubseqWidths(new int[] {2}));
        Random r = new Random(891);
        for (int rep = 0; rep < 1500; rep++) {
            int n = 1 + r.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + r.nextInt(r.nextInt(3) == 0 ? 100000 : 6);
            int[] copy = a.clone();
            long want = PowerOracle.widthsByEnumeration(a, 1_000_000_007L);
            assertEquals(want, s.sumSubseqWidths(a), java.util.Arrays.toString(a));
            assertEquals(want, PowerOracle.widthsByBigInteger(a, 1_000_000_007L));
            assertEquals(java.util.Arrays.toString(copy), java.util.Arrays.toString(a));
        }
        for (int rep = 0; rep < 100; rep++) {
            int n = 1 + r.nextInt(300);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + r.nextInt(100000);
            assertEquals(PowerOracle.widthsByBigInteger(a, 1_000_000_007L), s.sumSubseqWidths(a));
        }
        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++) big[i] = 1 + r.nextInt(100000);
        assertEquals(PowerOracle.widthsByBigInteger(big, 1_000_000_007L), s.sumSubseqWidths(big));
    }
}
