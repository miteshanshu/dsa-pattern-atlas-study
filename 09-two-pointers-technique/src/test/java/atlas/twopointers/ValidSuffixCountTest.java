package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigInteger;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ValidSuffixCountTest {
    private static long sumCount(int[] a, long budget, boolean exact) {
        long answer = 0;
        for (int l = 0; l < a.length; l++) {
            BigInteger sum = BigInteger.ZERO;
            for (int r = l; r < a.length; r++) {
                sum = sum.add(BigInteger.valueOf(a[r]));
                int cmp = sum.compareTo(BigInteger.valueOf(budget));
                if (exact ? cmp == 0 : cmp <= 0) answer++;
            }
        }
        return answer;
    }

    private static long multiplicativeCount(int[] a, long k, boolean score) {
        long answer = 0;
        for (int l = 0; l < a.length; l++) {
            BigInteger sum = BigInteger.ZERO, product = BigInteger.ONE;
            for (int r = l; r < a.length; r++) {
                sum = sum.add(BigInteger.valueOf(a[r]));
                product = product.multiply(BigInteger.valueOf(a[r]));
                BigInteger value = score ? sum.multiply(BigInteger.valueOf(r - l + 1)) : product;
                if (value.compareTo(BigInteger.valueOf(k)) < 0) answer++;
            }
        }
        return answer;
    }

    @Test void exhaustiveNonnegativeSumsAndTraces() {
        for (int n = 0; n <= 7; n++) {
            int ways = (int) Math.pow(3, n);
            for (int mask = 0; mask < ways; mask++) {
                int[] a = new int[n]; int x = mask;
                for (int i = 0; i < n; i++) { a[i] = x % 3; x /= 3; }
                int[] before = a.clone();
                for (long k : new long[] {-1, 0, 1, 2, 4, 9, Long.MAX_VALUE}) {
                    long expected = sumCount(a, k, false);
                    assertEquals(expected, ValidSuffixCount.sumAtMost(a, k));
                    assertEquals(expected, ValidSuffixCount.quadraticSumAtMost(a, k));
                    assertEquals(sumCount(a, k, true), ValidSuffixCount.sumExactly(a, k));
                    List<ValidSuffixCount.Boundary> rows = ValidSuffixCount.traceSumAtMost(a, k);
                    assertEquals(n, rows.size());
                    long running = 0;
                    for (int r = 0; r < n; r++) {
                        int first = r + 1; long count = 0;
                        for (int l = 0; l <= r; l++) {
                            long sum = 0;
                            for (int j = l; j <= r; j++) sum += a[j];
                            if (sum <= k) { first = Math.min(first, l); count++; }
                        }
                        long live = 0;
                        for (int j = first; j <= r; j++) live += a[j];
                        running += count;
                        assertEquals(new ValidSuffixCount.Boundary(r, first, live, count, running), rows.get(r));
                    }
                }
                assertArrayEquals(before, a);
            }
        }
    }

    @Test void exhaustivePositiveProductsAndScores() {
        for (int n = 0; n <= 7; n++) {
            int ways = (int) Math.pow(3, n);
            for (int mask = 0; mask < ways; mask++) {
                int[] a = new int[n]; int x = mask;
                for (int i = 0; i < n; i++) { a[i] = 1 + x % 3; x /= 3; }
                int[] before = a.clone();
                for (long k : new long[] {Long.MIN_VALUE, 0, 1, 2, 3, 5, 10, 100, Long.MAX_VALUE}) {
                    assertEquals(multiplicativeCount(a, k, false), ValidSuffixCount.productBelow(a, k));
                    assertEquals(multiplicativeCount(a, k, true), ValidSuffixCount.scoreBelow(a, k));
                }
                assertArrayEquals(before, a);
            }
        }
    }

    @Test void fullIntAndLongLimits() {
        Random random = new Random(919);
        for (int t = 0; t < 500; t++) {
            int[] a = new int[random.nextInt(16)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextBoolean() ? Integer.MAX_VALUE : 1 + random.nextInt(100);
            for (long k : new long[] {1, 2, Integer.MAX_VALUE, (long) Integer.MAX_VALUE + 1, Long.MAX_VALUE - 1, Long.MAX_VALUE}) {
                assertEquals(sumCount(a, k, false), ValidSuffixCount.sumAtMost(a, k));
                assertEquals(sumCount(a, k, true), ValidSuffixCount.sumExactly(a, k));
                assertEquals(multiplicativeCount(a, k, false), ValidSuffixCount.productBelow(a, k));
                assertEquals(multiplicativeCount(a, k, true), ValidSuffixCount.scoreBelow(a, k));
            }
        }
        int[] zeros = new int[100000];
        assertEquals(5000050000L, ValidSuffixCount.sumAtMost(zeros, 0));
        assertEquals(5000050000L, ValidSuffixCount.sumExactly(zeros, 0));
        int[] ones = new int[100000]; java.util.Arrays.fill(ones, 1);
        assertEquals(5000050000L, ValidSuffixCount.productBelow(ones, 2));
        int[] huge = new int[100000]; java.util.Arrays.fill(huge, Integer.MAX_VALUE);
        long expected = 0;
        for (long length = 1; length <= huge.length; length++) {
            BigInteger score = BigInteger.valueOf(Integer.MAX_VALUE).multiply(BigInteger.valueOf(length).pow(2));
            if (score.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) < 0) expected += huge.length - length + 1;
        }
        assertEquals(expected, ValidSuffixCount.scoreBelow(huge, Long.MAX_VALUE));
    }

    @Test void domainChecksAndDetachedTrace() {
        assertThrows(NullPointerException.class, () -> ValidSuffixCount.sumAtMost(null, -1));
        assertThrows(NullPointerException.class, () -> ValidSuffixCount.productBelow(null, 0));
        assertThrows(NullPointerException.class, () -> ValidSuffixCount.scoreBelow(null, 0));
        assertThrows(IllegalArgumentException.class, () -> ValidSuffixCount.sumAtMost(new int[] {1, -1}, -1));
        assertThrows(IllegalArgumentException.class, () -> ValidSuffixCount.sumExactly(new int[] {-1}, Long.MIN_VALUE));
        assertThrows(IllegalArgumentException.class, () -> ValidSuffixCount.productBelow(new int[] {1, 0}, 0));
        assertThrows(IllegalArgumentException.class, () -> ValidSuffixCount.scoreBelow(new int[] {1, -1}, 0));
        assertThrows(IllegalArgumentException.class, () -> ValidSuffixCount.traceSumAtMost(new int[257], 0));
        assertEquals(256, ValidSuffixCount.traceSumAtMost(new int[256], -1).size());
        int[] a = {0, 2, 0, 3}; var trace = ValidSuffixCount.traceSumAtMost(a, 2);
        assertThrows(UnsupportedOperationException.class, trace::clear);
        a[0] = 100;
        assertEquals(new ValidSuffixCount.Boundary(0, 0, 0, 1, 1), trace.get(0));
        assertEquals(new ValidSuffixCount.Boundary(3, 4, 0, 0, 6), trace.get(3));
    }
}
