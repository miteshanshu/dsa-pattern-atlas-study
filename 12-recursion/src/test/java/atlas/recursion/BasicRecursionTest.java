package atlas.recursion;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BasicRecursionTest {
    @Test
    void lessonExamplesAndSmallCases() {
        assertEquals(10, BasicRecursion.sumTo(4));
        assertEquals(0, BasicRecursion.sumTo(0));
        assertEquals(1, BasicRecursion.sumTo(1));
        assertEquals(13, BasicRecursion.digitSum(4072));
        assertEquals(0, BasicRecursion.digitSum(0));
        assertEquals(9, BasicRecursion.digitSum(9));
        assertEquals(45, BasicRecursion.digitSum(9876543210L) );
    }

    @Test
    void badInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> BasicRecursion.sumTo(-1));
        assertThrows(IllegalArgumentException.class, () -> BasicRecursion.sumTo(BasicRecursion.MAX_DEPTH + 1));
        assertThrows(IllegalArgumentException.class, () -> BasicRecursion.digitSum(-7));
        assertThrows(IllegalArgumentException.class, () -> BasicRecursion.sumToTrace(-1));
        assertThrows(IllegalArgumentException.class, () -> BasicRecursion.sumToTrace(BasicRecursion.MAX_DEPTH + 1));
        assertEquals(BasicRecursion.MAX_DEPTH * (BasicRecursion.MAX_DEPTH + 1L) / 2, BasicRecursion.sumTo(BasicRecursion.MAX_DEPTH));
    }

    @Test
    void sumToMatchesTheLoopAndTheFormula() {
        for (int n = 0; n <= 300; n++) {
            assertEquals(BasicRecursionOracle.sumToLoop(n), BasicRecursion.sumTo(n));
            assertEquals(BasicRecursionOracle.sumToFormula(n), BasicRecursion.sumTo(n));
        }
    }

    @Test
    void digitSumMatchesTheLoop() {
        Random rnd = new Random(3901);
        for (int round = 0; round < 3000; round++) {
            long n = (rnd.nextLong() & Long.MAX_VALUE) >> rnd.nextInt(63);
            assertEquals(BasicRecursionOracle.digitSumLoop(n), BasicRecursion.digitSum(n));
        }
    }

    @Test
    void traceHasTheCallsBaseCaseAndReturnsInOrder() {
        assertEquals(List.of("call sumTo(2)", "call sumTo(1)", "call sumTo(0)", "base sumTo(0) = 0",
                "return sumTo(1) = 1", "return sumTo(2) = 3"), BasicRecursion.sumToTrace(2));
        assertEquals(List.of("call sumTo(0)", "base sumTo(0) = 0"), BasicRecursion.sumToTrace(0));
        for (int n = 0; n <= 60; n++) {
            List<String> trace = BasicRecursion.sumToTrace(n);
            assertEquals(BasicRecursionOracle.sumToTraceLoop(n), trace);
            assertEquals(n + 1, BasicRecursion.maxStackDepth(trace));
            assertEquals(2 * n + 2, trace.size());
        }
    }
}
