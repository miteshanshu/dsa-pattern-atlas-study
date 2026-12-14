package atlas.tails;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class TailRecursionTest {
    @Test
    void theLessonNumbersAndTraces() {
        assertEquals(15, AccumulatorPassing.sumPlain(5));
        assertEquals(15, AccumulatorPassing.sumTail(5));
        assertEquals(15, AccumulatorPassing.sumLoop(5));
        assertEquals(0, AccumulatorPassing.sumTail(0));
        assertEquals(new AccumulatorPassing.Trace(6, 6), AccumulatorPassing.trace(5, false));
        assertEquals(new AccumulatorPassing.Trace(6, 6), AccumulatorPassing.trace(5, true));
        assertEquals(new AccumulatorPassing.Trace(1, 1), AccumulatorPassing.trace(0, true));
        assertEquals(120, AccumulatorPassing.factorialTail(5));
        assertEquals(2432902008176640000L, AccumulatorPassing.factorialTail(20));
        assertEquals(21, AccumulatorPassing.reverseDigitsTail(1200));
        assertEquals(709, AccumulatorPassing.reverseDigitsTail(907));
        assertEquals(0, AccumulatorPassing.reverseDigitsTail(0));
    }

    @Test
    void rejectedInputs() {
        assertThrows(IllegalArgumentException.class, () -> AccumulatorPassing.sumPlain(-1));
        assertThrows(IllegalArgumentException.class, () -> AccumulatorPassing.sumTail(-1));
        assertThrows(IllegalArgumentException.class, () -> AccumulatorPassing.sumLoop(-1));
        assertThrows(IllegalArgumentException.class, () -> AccumulatorPassing.trace(-1, true));
        assertThrows(IllegalArgumentException.class, () -> AccumulatorPassing.factorialTail(21));
        assertThrows(IllegalArgumentException.class, () -> AccumulatorPassing.factorialTail(-1));
        assertThrows(IllegalArgumentException.class, () -> AccumulatorPassing.reverseDigitsTail(-5));
        assertThrows(IllegalArgumentException.class, () -> AccumulatorPassing.reverseDigitsTail(1_000_000_000_000_000_000L));
    }

    @Test
    void everyFormAgreesWithTheOracleAndTheTraceIsNPlusOne() {
        Random r = new Random(1217);
        for (int rep = 0; rep < 800; rep++) {
            int n = r.nextInt(301);
            long want = TailsOracle.sumClosed(n);
            assertEquals(want, AccumulatorPassing.sumPlain(n));
            assertEquals(want, AccumulatorPassing.sumTail(n));
            assertEquals(want, AccumulatorPassing.sumLoop(n));
            assertEquals(new AccumulatorPassing.Trace(n + 1L, n + 1), AccumulatorPassing.trace(n, r.nextBoolean()));
            int f = r.nextInt(21);
            assertEquals(TailsOracle.factorialLoop(f), AccumulatorPassing.factorialTail(f));
            long d = (r.nextLong() >>> 1) % 1_000_000_000_000_000_000L;
            if (rep % 3 == 0) d = d % (1L + r.nextInt(100000));
            assertEquals(TailsOracle.reverseDigitsByText(d), AccumulatorPassing.reverseDigitsTail(d));
        }
    }

    @Test
    void aDeepRunNeedsALargerStackAndTheLoopDoesNot() throws Exception {
        long[] out = new long[3];
        Thread t = new Thread(null, () -> {
            out[0] = AccumulatorPassing.sumTail(200_000);
            out[1] = AccumulatorPassing.sumPlain(200_000);
            out[2] = AccumulatorPassing.trace(50_000, true).depth();
        }, "deep", 256L * 1024 * 1024);
        t.start();
        t.join();
        assertEquals(TailsOracle.sumClosed(200_000), out[0]);
        assertEquals(TailsOracle.sumClosed(200_000), out[1]);
        assertEquals(50_001, out[2]);
        assertEquals(TailsOracle.sumClosed(100_000_000), AccumulatorPassing.sumLoop(100_000_000));
    }
}
