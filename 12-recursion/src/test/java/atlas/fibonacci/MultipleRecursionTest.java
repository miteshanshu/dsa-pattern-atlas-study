package atlas.fibonacci;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigInteger;
import java.util.List;
import org.junit.jupiter.api.Test;

class MultipleRecursionTest {
    @Test
    void lessonExamplesAndSmallCases() {
        long[] expected = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55};
        for (int n = 0; n < expected.length; n++) {
            assertEquals(expected[n], MultipleRecursion.fibonacci(n));
            assertEquals(expected[n], Memoization.memoFibonacci(n));
        }
        assertEquals(177, MultipleRecursion.callCount(10));
        assertEquals(19, Memoization.memoCallCount(10));
        assertEquals(2880067194370816120L, Memoization.memoFibonacci(90));
    }

    @Test
    void badInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> MultipleRecursion.fibonacci(-1));
        assertThrows(IllegalArgumentException.class, () -> MultipleRecursion.fibonacci(MultipleRecursion.MAX_NAIVE + 1));
        assertThrows(IllegalArgumentException.class, () -> MultipleRecursion.callCount(-1));
        assertThrows(IllegalArgumentException.class, () -> Memoization.memoFibonacci(-1));
        assertThrows(IllegalArgumentException.class, () -> Memoization.memoFibonacci(Memoization.MAX_MEMO + 1));
        assertThrows(IllegalArgumentException.class, () -> Memoization.memoFibonacciMod(5, 0));
        assertThrows(IllegalArgumentException.class, () -> Memoization.memoFibonacciMod(Memoization.MAX_DEPTH + 1, 7));
        assertThrows(IllegalArgumentException.class, () -> Memoization.memoTrace(Memoization.MAX_MEMO + 1));
    }

    @Test
    void plainAndMemoMatchTheExactBigIntegerAndTheCallFormula() {
        for (int n = 0; n <= MultipleRecursion.MAX_NAIVE; n++) {
            assertEquals(FibonacciOracle.fibBig(n), BigInteger.valueOf(MultipleRecursion.fibonacci(n)));
            assertEquals(FibonacciOracle.plainCallsByFormula(n), BigInteger.valueOf(MultipleRecursion.callCount(n)));
        }
        for (int n = 0; n <= Memoization.MAX_MEMO; n++) {
            assertEquals(FibonacciOracle.fibBig(n), BigInteger.valueOf(Memoization.memoFibonacci(n)));
        }
    }

    @Test
    void moduloVersionMatchesTheExactBigInteger() {
        int[] ns = {0, 1, 2, 10, 100, 1000, 5000};
        int[] ms = {1, 2, 1_000_000_007, 2_000_000_000};
        for (int n : ns) {
            for (int m : ms) assertEquals(FibonacciOracle.fibModBig(n, m), Memoization.memoFibonacciMod(n, m));
        }
    }

    @Test
    void memoTraceHasTheCallsHitsAndTwoNMinusOneCalls() {
        List<String> expected = List.of(
            "call fib(4)", "call fib(3)", "call fib(2)", "call fib(1)", "base fib(1) = 1",
            "call fib(0)", "base fib(0) = 0", "store fib(2) = 1", "call fib(1)", "base fib(1) = 1",
            "store fib(3) = 2", "call fib(2)", "hit fib(2) = 1", "store fib(4) = 3");
        assertEquals(expected, Memoization.memoTrace(4));
        assertEquals(1, Memoization.memoCallCount(0));
        for (int n = 1; n <= 60; n++) {
            assertEquals(2 * n - 1, Memoization.memoCallCount(n));
            assertEquals(n, Memoization.maxStackDepth(Memoization.memoTrace(n)));
        }
    }
}
