package atlas.factorial;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigInteger;
import org.junit.jupiter.api.Test;

class LinearRecursionPracticeTest {
    private static boolean prime(int v) {
        if (v < 2) return false;
        for (int d = 2; d * d <= v; d++) if (v % d == 0) return false;
        return true;
    }

    private static long primePermutations(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i + 1;
        return permute(a, 0);
    }

    private static long permute(int[] a, int from) {
        if (from == a.length) {
            for (int i = 0; i < a.length; i++) if (prime(a[i]) != prime(i + 1)) return 0;
            return 1;
        }
        long total = 0;
        for (int i = from; i < a.length; i++) {
            int t = a[from]; a[from] = a[i]; a[i] = t;
            total += permute(a, from + 1);
            t = a[from]; a[from] = a[i]; a[i] = t;
        }
        return total;
    }

    private static long sequences(int n) {
        return place(new boolean[n], new boolean[n], 0, 2 * n);
    }

    private static long place(boolean[] picked, boolean[] delivered, int placed, int total) {
        if (placed == total) return 1;
        long count = 0;
        for (int i = 0; i < picked.length; i++) {
            if (!picked[i]) {
                picked[i] = true;
                count += place(picked, delivered, placed + 1, total);
                picked[i] = false;
            } else if (!delivered[i]) {
                delivered[i] = true;
                count += place(picked, delivered, placed + 1, total);
                delivered[i] = false;
            }
        }
        return count;
    }

    @Test
    void officialExamples() {
        assertEquals(0, new TrailingZeroes().trailingZeroes(3));
        assertEquals(1, new TrailingZeroes().trailingZeroes(5));
        assertEquals(0, new TrailingZeroes().trailingZeroes(0));
        assertEquals(12, new PrimeArrangements().numPrimeArrangements(5));
        assertEquals(682289015, new PrimeArrangements().numPrimeArrangements(100));
        assertEquals(1, new PickupDelivery().countOrders(1));
        assertEquals(6, new PickupDelivery().countOrders(2));
        assertEquals(90, new PickupDelivery().countOrders(3));
    }

    @Test
    void trailingZeroesMatchTheDigitsOfTheExactFactorial() {
        for (int n = 0; n <= 800; n++) {
            assertEquals(LinearRecursionOracle.trailingZerosByDigits(n), new TrailingZeroes().trailingZeroes(n));
        }
        assertEquals(2499, new TrailingZeroes().trailingZeroes(10000));
    }

    @Test
    void primeArrangementsMatchTheSearchOverEveryPermutation() {
        for (int n = 1; n <= 9; n++) {
            assertEquals(primePermutations(n), new PrimeArrangements().numPrimeArrangements(n));
        }
        for (int n = 1; n <= 100; n++) {
            int primes = 0;
            for (int v = 1; v <= n; v++) if (prime(v)) primes++;
            BigInteger want = LinearRecursionOracle.factorialBig(primes).multiply(LinearRecursionOracle.factorialBig(n - primes));
            assertEquals(want.mod(BigInteger.valueOf(1_000_000_007)).intValue(), new PrimeArrangements().numPrimeArrangements(n));
        }
    }

    @Test
    void pickupDeliveryMatchesTheSearchAndTheExactFormula() {
        for (int n = 1; n <= 4; n++) assertEquals(sequences(n), new PickupDelivery().countOrders(n));
        for (int n = 1; n <= 500; n++) {
            BigInteger want = BigInteger.ONE;
            for (int i = 2; i <= n; i++) want = want.multiply(BigInteger.valueOf((long) i * (2 * i - 1)));
            assertEquals(want.mod(BigInteger.valueOf(1_000_000_007)).intValue(), new PickupDelivery().countOrders(n));
        }
    }
}
