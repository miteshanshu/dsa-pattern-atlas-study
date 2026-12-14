package atlas.twopointers;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Counts selections of four positions, not distinct value quadruplets. Never mutates input. */
public final class TwoAnchorQuadruples {
    private TwoAnchorQuadruples() {}

    /** Independent quartic baseline. Every increasing original-position tuple is visited once. */
    public static BigInteger equalByEnumeration(int[] values, long target) {
        Objects.requireNonNull(values, "values");
        BigInteger total = BigInteger.ZERO;
        for (int i = 0; i < values.length - 3; i++)
            for (int j = i + 1; j < values.length - 2; j++)
                for (int k = j + 1; k < values.length - 1; k++)
                    for (int l = k + 1; l < values.length; l++)
                        if ((long) values[i] + values[j] + values[k] + values[l] == target)
                            total = total.add(BigInteger.ONE);
        return total;
    }

    /** Two occurrence anchors and a run-aware pair scan. Equal anchor values are NOT skipped. */
    public static BigInteger equalByPointers(int[] values, long target) {
        int[] a = sortedCopy(values);
        int n = a.length;
        if (n < 4 || target < minimum(a) || target > maximum(a)) return BigInteger.ZERO;
        if (a[0] == a[n - 1]) return chooseFour(n);
        BigInteger total = BigInteger.ZERO;
        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) a[i] + a[j] + a[left] + a[right];
                    if (sum < target) left++;
                    else if (sum > target) right--;
                    else if (a[left] == a[right]) {
                        long width = right - left + 1L;
                        total = total.add(BigInteger.valueOf(width * (width - 1) / 2));
                        break;
                    } else {
                        int low = a[left], high = a[right];
                        long lows = 0, highs = 0;
                        while (left <= right && a[left] == low) { left++; lows++; }
                        while (left <= right && a[right] == high) { right--; highs++; }
                        total = total.add(BigInteger.valueOf(lows * highs));
                    }
                }
            }
        }
        return total;
    }

    /** Expected quadratic alternative. A map contains only pairs strictly before third. */
    public static BigInteger equalByPairPrefix(int[] values, long target) {
        Objects.requireNonNull(values, "values");
        int n = values.length;
        // Four int values cannot leave this interval. This also makes target-pair safe below.
        if (n < 4 || target < 4L * Integer.MIN_VALUE || target > 4L * Integer.MAX_VALUE)
            return BigInteger.ZERO;
        Map<Long, Long> earlierPairs = new HashMap<>();
        BigInteger total = BigInteger.ZERO;
        for (int third = 2; third < n - 1; third++) {
            int second = third - 1;
            for (int first = 0; first < second; first++) {
                long sum = (long) values[first] + values[second];
                earlierPairs.merge(sum, 1L, Long::sum);
            }
            for (int fourth = third + 1; fourth < n; fourth++) {
                long pair = (long) values[third] + values[fourth];
                total = total.add(BigInteger.valueOf(earlierPairs.getOrDefault(target - pair, 0L)));
            }
        }
        return total;
    }

    /** Counts four-position sums strictly below target. */
    public static BigInteger below(int[] values, long target) {
        return boundary(sortedCopy(values), target, false);
    }

    /** Inclusive sum interval, using <=upper minus <lower without lower-1. */
    public static BigInteger inRange(int[] values, long lower, long upper) {
        Objects.requireNonNull(values, "values");
        if (lower > upper) throw new IllegalArgumentException("reversed sum interval");
        int[] a = sortedCopy(values);
        return boundary(a, upper, true).subtract(boundary(a, lower, false));
    }

    private static BigInteger boundary(int[] a, long target, boolean inclusive) {
        int n = a.length;
        if (n < 4) return BigInteger.ZERO;
        long min = minimum(a), max = maximum(a);
        if (min > target || (!inclusive && min == target)) return BigInteger.ZERO;
        if (max < target || (inclusive && max == target)) return chooseFour(n);
        BigInteger total = BigInteger.ZERO;
        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) a[i] + a[j] + a[left] + a[right];
                    if (sum < target || (inclusive && sum == target)) {
                        total = total.add(BigInteger.valueOf(right - left));
                        left++;
                    } else right--;
                }
            }
        }
        return total;
    }

    private static long minimum(int[] a) { return (long) a[0] + a[1] + a[2] + a[3]; }
    private static long maximum(int[] a) {
        int n = a.length;
        return (long) a[n - 4] + a[n - 3] + a[n - 2] + a[n - 1];
    }
    private static BigInteger chooseFour(int n) {
        return BigInteger.valueOf(n).multiply(BigInteger.valueOf(n - 1L))
                .multiply(BigInteger.valueOf(n - 2L)).multiply(BigInteger.valueOf(n - 3L))
                .divide(BigInteger.valueOf(24));
    }
    private static int[] sortedCopy(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] a = values.clone();
        Arrays.sort(a);
        return a;
    }
}
