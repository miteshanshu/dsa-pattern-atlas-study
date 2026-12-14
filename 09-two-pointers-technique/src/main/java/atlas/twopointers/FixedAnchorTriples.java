package atlas.twopointers;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;

/** Counts occurrence triples, not distinct value triples. Input arrays stay unchanged. */
public final class FixedAnchorTriples {
    private FixedAnchorTriples() {}

    /** Independent cubic baseline over the original occurrence positions. */
    public static BigInteger equalByEnumeration(int[] values, long target) {
        Objects.requireNonNull(values, "values");
        BigInteger count = BigInteger.ZERO;
        for (int i = 0; i < values.length; i++)
            for (int j = i + 1; j < values.length; j++)
                for (int k = j + 1; k < values.length; k++)
                    if ((long) values[i] + values[j] + values[k] == target)
                        count = count.add(BigInteger.ONE);
        return count;
    }

    /** All i < j < k whose mathematical sum equals target, including repeated values. */
    public static BigInteger equalByPointers(int[] values, long target) {
        int[] a = sortedCopy(values);
        BigInteger count = BigInteger.ZERO;
        if (a.length < 3) return count;
        if (target < (long) a[0] + a[1] + a[2]
                || target > (long) a[a.length-3] + a[a.length-2] + a[a.length-1]) return count;
        for (int anchor = 0; anchor < a.length - 2; anchor++) {
            // Equal anchors own different occurrence triples. Do not skip them.
            int left = anchor + 1, right = a.length - 1;
            while (left < right) {
                long sum = (long) a[anchor] + a[left] + a[right];
                if (sum < target) left++;
                else if (sum > target) right--;
                else if (a[left] == a[right]) {
                    long width = right - left + 1L;
                    count = count.add(BigInteger.valueOf(width * (width-1) / 2));
                    break;
                } else {
                    int low = a[left], high = a[right];
                    long lowCount = 0, highCount = 0;
                    while (left <= right && a[left] == low) { lowCount++; left++; }
                    while (left <= right && a[right] == high) { highCount++; right--; }
                    count = count.add(BigInteger.valueOf(lowCount * highCount));
                }
            }
        }
        return count;
    }

    /** All i < j < k with sum strictly below target. */
    public static BigInteger below(int[] values, long target) {
        return boundary(sortedCopy(values), target, false);
    }

    /** Inclusive sum interval. Does not compute lower-1, which could overflow. */
    public static BigInteger inRange(int[] values, long lower, long upper) {
        Objects.requireNonNull(values, "values");
        if (lower > upper) throw new IllegalArgumentException("reversed sum interval");
        int[] a = sortedCopy(values);
        return boundary(a, upper, true).subtract(boundary(a, lower, false));
    }

    private static BigInteger boundary(int[] a, long target, boolean inclusive) {
        int n = a.length;
        if (n < 3) return BigInteger.ZERO;
        long minimum = (long) a[0] + a[1] + a[2];
        long maximum = (long) a[n-3] + a[n-2] + a[n-1];
        if (minimum > target || (!inclusive && minimum == target)) return BigInteger.ZERO;
        if (maximum < target || (inclusive && maximum == target)) return chooseThree(n);
        BigInteger count = BigInteger.ZERO;
        for (int anchor = 0; anchor < n - 2; anchor++) {
            int left = anchor + 1, right = n - 1;
            while (left < right) {
                long sum = (long) a[anchor] + a[left] + a[right];
                if (sum < target || (inclusive && sum == target)) {
                    // Every partner left+1 through right belongs to this disjoint row.
                    count = count.add(BigInteger.valueOf(right-left));
                    left++;
                } else right--;
            }
        }
        return count;
    }

    private static BigInteger chooseThree(int n) {
        return BigInteger.valueOf(n).multiply(BigInteger.valueOf(n-1L))
                .multiply(BigInteger.valueOf(n-2L)).divide(BigInteger.valueOf(6));
    }

    private static int[] sortedCopy(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] copy = values.clone();
        Arrays.sort(copy);
        return copy;
    }
}
