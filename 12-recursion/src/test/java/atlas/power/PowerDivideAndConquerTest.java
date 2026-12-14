package atlas.power;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PowerDivideAndConquerTest {
    @Test
    void lessonExamples() {
        assertEquals(243, PowerDivideAndConquer.linear(3, 5, 1000));
        assertEquals(243, PowerDivideAndConquer.twoCalls(3, 5, 1000));
        assertEquals(243, PowerDivideAndConquer.reuse(3, 5, 1000));
        assertEquals(24, PowerDivideAndConquer.reuse(2, 10, 1000));
        assertEquals(73741817, PowerDivideAndConquer.reuse(2, 30, 1_000_000_007L));
        assertEquals(1, PowerDivideAndConquer.reuse(0, 0, 7));
        assertEquals(0, PowerDivideAndConquer.reuse(5, 0, 1));
        assertEquals(List.of("return 0 1", "return 1 3", "return 2 9", "return 5 243"), PowerDivideAndConquer.returnTrace(3, 5, 1000));
        assertEquals(6, PowerDivideAndConquer.linearCallCount(5));
        assertEquals(9, PowerDivideAndConquer.twoCallsCallCount(5));
        assertEquals(4, PowerDivideAndConquer.reuseCallCount(5));
    }

    @Test
    void badInputsAreRejected() {
        int big = PowerDivideAndConquer.MAX_LINEAR + 1;
        assertThrows(IllegalArgumentException.class, () -> PowerDivideAndConquer.linear(2, big, 7));
        assertThrows(IllegalArgumentException.class, () -> PowerDivideAndConquer.twoCalls(2, big, 7));
        assertThrows(IllegalArgumentException.class, () -> PowerDivideAndConquer.reuse(2, -1, 7));
        assertThrows(IllegalArgumentException.class, () -> PowerDivideAndConquer.reuse(-1, 2, 7));
        assertThrows(IllegalArgumentException.class, () -> PowerDivideAndConquer.reuse(2, 2, 0));
        assertThrows(IllegalArgumentException.class, () -> PowerDivideAndConquer.reuse(2, 2, Integer.MAX_VALUE + 1L));
        assertThrows(IllegalArgumentException.class, () -> PowerDivideAndConquer.linearCallCount(big));
        assertThrows(IllegalArgumentException.class, () -> PowerDivideAndConquer.twoCallsCallCount(-1));
        assertThrows(IllegalArgumentException.class, () -> PowerDivideAndConquer.reuseCallCount(-1));
    }

    @Test
    void allThreeFormsMatchTheOraclesForEveryExponentAndAtTheLimits() {
        Random r = new Random(1046);
        long[] mods = {1, 2, 10, 1000, 1_000_000_007L, Integer.MAX_VALUE};
        for (long mod : mods) {
            for (int e = 0; e <= 300; e++) {
                long base = r.nextInt(Integer.MAX_VALUE);
                long want = PowerOracle.byLoop(base, e, mod);
                assertEquals(want, PowerDivideAndConquer.linear(base, e, mod));
                assertEquals(want, PowerDivideAndConquer.twoCalls(base, e, mod));
                assertEquals(want, PowerDivideAndConquer.reuse(base, e, mod));
            }
        }
        for (int rep = 0; rep < 3000; rep++) {
            long base = r.nextInt(Integer.MAX_VALUE);
            int e = r.nextInt(Integer.MAX_VALUE);
            long mod = 1 + r.nextInt(Integer.MAX_VALUE);
            assertEquals(PowerOracle.byBigInteger(base, e, mod), PowerDivideAndConquer.reuse(base, e, mod), base + " " + e + " " + mod);
        }
        assertEquals(PowerOracle.byBigInteger(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE - 1), PowerDivideAndConquer.reuse(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE - 1));
        long want = PowerOracle.byBigInteger(1_999_999_999L, 2000, 1_999_999_973L);
        assertEquals(want, PowerDivideAndConquer.linear(1_999_999_999L, 2000, 1_999_999_973L));
        assertEquals(want, PowerDivideAndConquer.twoCalls(1_999_999_999L, 2000, 1_999_999_973L));
    }

    @Test
    void callCountsMatchCountingTheCalls() {
        for (int e = 0; e <= PowerDivideAndConquer.MAX_LINEAR; e++) {
            assertEquals(PowerOracle.countLinear(e), PowerDivideAndConquer.linearCallCount(e));
            assertEquals(PowerOracle.countTwo(e), PowerDivideAndConquer.twoCallsCallCount(e));
            assertEquals(PowerOracle.countReuse(e), PowerDivideAndConquer.reuseCallCount(e));
        }
        assertEquals(PowerOracle.countReuse(Integer.MAX_VALUE), PowerDivideAndConquer.reuseCallCount(Integer.MAX_VALUE));
        assertEquals(32, PowerDivideAndConquer.reuseCallCount(Integer.MAX_VALUE));
    }

    @Test
    void theReturnTraceHasOneReturnPerCallAndEndsWithTheAnswer() {
        Random r = new Random(5);
        for (int rep = 0; rep < 500; rep++) {
            int e = r.nextInt(100000);
            long base = r.nextInt(1000), mod = 1 + r.nextInt(1_000_000);
            List<String> trace = PowerDivideAndConquer.returnTrace(base, e, mod);
            assertEquals(PowerDivideAndConquer.reuseCallCount(e), trace.size());
            assertEquals("return " + e + " " + PowerOracle.byBigInteger(base, e, mod), trace.get(trace.size() - 1));
            assertEquals("return 0 " + (1 % mod), trace.get(0));
        }
    }
}
