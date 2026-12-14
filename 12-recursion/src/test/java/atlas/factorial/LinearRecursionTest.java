package atlas.factorial;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigInteger;
import java.util.List;
import org.junit.jupiter.api.Test;

class LinearRecursionTest {
    @Test
    void lessonExamplesAndSmallCases() {
        assertEquals(120, LinearRecursion.factorial(5));
        assertEquals(1, LinearRecursion.factorial(0));
        assertEquals(1, LinearRecursion.factorial(1));
        assertEquals(2432902008176640000L, LinearRecursion.factorial(20));
        assertEquals(6, LinearRecursion.trailingZeros(25));
        assertEquals(0, LinearRecursion.trailingZeros(4));
        assertEquals(120 % 7, LinearRecursion.factorialMod(5, 7));
        assertEquals(0, LinearRecursion.factorialMod(0, 1));
        assertEquals(1, LinearRecursion.factorialMod(0, 7));
    }

    @Test
    void badInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> LinearRecursion.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> LinearRecursion.factorial(21));
        assertThrows(IllegalArgumentException.class, () -> LinearRecursion.factorialMod(-1, 7));
        assertThrows(IllegalArgumentException.class, () -> LinearRecursion.factorialMod(LinearRecursion.MAX_DEPTH + 1, 7));
        assertThrows(IllegalArgumentException.class, () -> LinearRecursion.factorialMod(3, 0));
        assertThrows(IllegalArgumentException.class, () -> LinearRecursion.factorialTrace(21));
        assertThrows(IllegalArgumentException.class, () -> LinearRecursion.trailingZeros(-1));
        assertEquals(BigInteger.valueOf(LinearRecursion.factorial(20)), LinearRecursionOracle.factorialBig(20));
    }

    @Test
    void factorialAndModMatchTheExactBigInteger() {
        for (int n = 0; n <= 20; n++) {
            assertEquals(LinearRecursionOracle.factorialBig(n), BigInteger.valueOf(LinearRecursion.factorial(n)));
        }
        int[] mods = {1, 2, 7, 1000, 1_000_000_007, 2_147_483_647};
        for (int m : mods) {
            for (int n = 0; n <= 400; n++) {
                assertEquals(LinearRecursionOracle.factorialModBig(n, m), LinearRecursion.factorialMod(n, m));
            }
        }
        assertEquals(LinearRecursionOracle.factorialModBig(5000, 1_000_000_007), LinearRecursion.factorialMod(5000, 1_000_000_007));
    }

    @Test
    void trailingZerosMatchTheDigitsOfTheExactValue() {
        for (int n = 0; n <= 700; n++) {
            assertEquals(LinearRecursionOracle.trailingZerosByDigits(n), LinearRecursion.trailingZeros(n));
        }
        assertEquals(2499, LinearRecursion.trailingZeros(10000));
    }

    @Test
    void traceHasTheCallsBaseCaseAndReturnsInOrder() {
        assertEquals(List.of("call factorial(2)", "call factorial(1)", "call factorial(0)", "base factorial(0) = 1",
                "return factorial(1) = 1", "return factorial(2) = 2"), LinearRecursion.factorialTrace(2));
        for (int n = 0; n <= 20; n++) {
            List<String> trace = LinearRecursion.factorialTrace(n);
            assertEquals(LinearRecursionOracle.factorialTraceLoop(n), trace);
            assertEquals(n + 1, LinearRecursion.maxStackDepth(trace));
            assertEquals(2 * n + 2, trace.size());
        }
    }
}
