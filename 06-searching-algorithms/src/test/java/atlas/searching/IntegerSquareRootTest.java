package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigInteger;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class IntegerSquareRootTest {
    private static long oracle(long n) {
        return BigInteger.valueOf(n).sqrt().longValueExact();
    }
    private static void check(long n) {
        long expected = oracle(n), actual = IntegerSquareRoot.floor(n);
        assertEquals(expected, actual, "n=" + n);
        BigInteger square = BigInteger.valueOf(actual).pow(2);
        boolean perfect = square.equals(BigInteger.valueOf(n));
        assertEquals(perfect, IntegerSquareRoot.isPerfectSquare(n));
        assertEquals(perfect ? expected : expected + 1, IntegerSquareRoot.ceiling(n));
        assertTrue(square.compareTo(BigInteger.valueOf(n)) <= 0);
        assertTrue(BigInteger.valueOf(actual + 1).pow(2).compareTo(BigInteger.valueOf(n)) > 0);
    }
    @Test void exhaustiveSmallAndBaseline() {
        for (int n = 0; n <= 20000; n++) {
            check(n);
            assertEquals(oracle(n), IntegerSquareRoot.linear(n));
        }
    }
    @Test void fullLongRandomAndAllPowersOfTwo() {
        Random random = new Random(61469);
        for (int i = 0; i < 12000; i++) check(random.nextLong() & Long.MAX_VALUE);
        for (int bit = 0; bit < 63; bit++) {
            long n = 1L << bit;
            for (long d = -1; d <= 1; d++) check(n + d);
        }
        check(Long.MAX_VALUE); check(Long.MAX_VALUE - 1);
    }
    @Test void squareBoundariesAcrossLongDomain() {
        long[] roots = {1, 2, 3, 4, 46340, 46341, 65535, 65536, 94906265,
                        94906266, 1000000000, 2147483647L, 3037000498L, 3037000499L};
        for (long r : roots) {
            long square = r * r;
            check(square - 1); check(square); check(square + 1);
        }
        Random random = new Random(614367);
        for (int i = 0; i < 4000; i++) {
            long r = 1 + (random.nextLong() & Long.MAX_VALUE) % 3037000499L;
            long square = r * r;
            check(square - 1); check(square); check(square + 1);
        }
    }
    @Test void actualTracePreservesBracketAndShrinks() {
        for (long n : new long[] {0, 1, 2, 3, 4, 8, 10, 27, 2147483647L, Long.MAX_VALUE}) {
            var trace = IntegerSquareRoot.trace(n);
            assertEquals(IntegerSquareRoot.floor(n), trace.root());
            assertThrows(UnsupportedOperationException.class, () -> trace.probes().clear());
            if (n < 2) { assertTrue(trace.probes().isEmpty()); continue; }
            long low = 1, high = n / 2 + 1, answer = 0;
            for (var step : trace.probes()) {
                assertEquals(low, step.low()); assertEquals(high, step.high());
                long middle = low + (high - low) / 2;
                assertEquals(middle, step.middle()); assertTrue(middle > 0);
                assertEquals(n / middle, step.quotient());
                boolean feasible = BigInteger.valueOf(middle).pow(2).compareTo(BigInteger.valueOf(n)) <= 0;
                assertEquals(feasible, step.feasible());
                long oldWidth = high - low + 1;
                if (feasible) { answer = middle; low = middle + 1; }
                else high = middle - 1;
                assertTrue(high - low + 1 < oldWidth);
                assertTrue(answer <= trace.root());
                assertTrue(low <= trace.root() || answer == trace.root());
                assertTrue(trace.root() <= high || answer == trace.root());
            }
            assertTrue(low > high); assertEquals(trace.root(), answer);
            assertTrue(trace.probes().size() <= 63);
        }
        assertEquals(List.of(7L, 3L, 5L, 6L), IntegerSquareRoot.trace(27).probes().stream()
                .map(IntegerSquareRoot.Probe::middle).toList());
        assertFalse(IntegerSquareRoot.isPerfectSquare(10)); // 10/3==3 is not an exact square.
    }
    private static boolean pairOracle(int c) {
        for (long a = 0; a * a <= c; a++)
            for (long b = 0; a * a + b * b <= c; b++)
                if (a * a + b * b == c) return true;
        return false;
    }
    @Test void squareSumExhaustiveAndBoundaryComparisons() {
        for (int c = 0; c <= 1600; c++) {
            boolean expected = pairOracle(c);
            assertEquals(expected, IntegerSquareRoot.sumOfTwoSquaresBySearch(c));
            assertEquals(expected, IntegerSquareRoot.sumOfTwoSquaresByPointers(c));
        }
        for (int c : new int[] {2147395600, 2147483646, Integer.MAX_VALUE, 1000000007})
            assertEquals(IntegerSquareRoot.sumOfTwoSquaresByPointers(c),
                         IntegerSquareRoot.sumOfTwoSquaresBySearch(c));
    }
    @Test void officialExamplesAndInvalidInputs() {
        assertEquals(2, IntegerSquareRoot.floor(4)); assertEquals(2, IntegerSquareRoot.floor(8));
        assertTrue(IntegerSquareRoot.isPerfectSquare(16)); assertFalse(IntegerSquareRoot.isPerfectSquare(14));
        assertTrue(IntegerSquareRoot.sumOfTwoSquaresBySearch(5));
        assertFalse(IntegerSquareRoot.sumOfTwoSquaresBySearch(3));
        assertEquals(0, IntegerSquareRoot.ceiling(0)); assertTrue(IntegerSquareRoot.isPerfectSquare(0));
        for (long n : new long[] {-1, -2, Long.MIN_VALUE}) {
            assertThrows(IllegalArgumentException.class, () -> IntegerSquareRoot.floor(n));
            assertThrows(IllegalArgumentException.class, () -> IntegerSquareRoot.trace(n));
            assertThrows(IllegalArgumentException.class, () -> IntegerSquareRoot.linear(n));
            assertThrows(IllegalArgumentException.class, () -> IntegerSquareRoot.ceiling(n));
            assertThrows(IllegalArgumentException.class, () -> IntegerSquareRoot.isPerfectSquare(n));
        }
        assertThrows(IllegalArgumentException.class, () -> IntegerSquareRoot.sumOfTwoSquaresBySearch(-1));
        assertThrows(IllegalArgumentException.class, () -> IntegerSquareRoot.sumOfTwoSquaresByPointers(-1));
    }
}
