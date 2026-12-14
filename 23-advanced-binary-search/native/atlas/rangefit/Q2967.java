package atlas.rangefit;

import java.util.Arrays;

/**
 * 2967. Minimum Cost to Make Array Equalindromic: every palindrome is built
 * once, the median is found, and the two palindromes around it are priced
 * from prefix sums.
 */
public final class Q2967 {

    private static final long LIMIT = 1_000_000_000L;

    private Q2967() {
    }

    public static long minimumCost(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        long[] prefix = RangeFit.prefix(sorted);
        long[] palindromes = palindromes(LIMIT);
        long median = sorted[sorted.length / 2];
        int at = Arrays.binarySearch(palindromes, median);
        if (at < 0) {
            at = -at - 1;
        }
        long best = Long.MAX_VALUE;
        for (int i = Math.max(0, at - 1);
                i <= Math.min(palindromes.length - 1, at + 1); i++) {
            long cost = costAt(sorted, prefix, palindromes[i]);
            if (cost < best) {
                best = cost;
            }
        }
        return best;
    }

    /** The cost of moving every value to the target, read from the prefix. */
    static long costAt(int[] sorted, long[] prefix, long target) {
        int below = RangeFit.lowerBound(sorted, target);
        long total = prefix[sorted.length];
        long left = target * below - prefix[below];
        long right = total - prefix[below];
        right -= target * (sorted.length - below);
        return left + right;
    }

    /** Every positive palindrome up to the limit, in order. */
    static long[] palindromes(long limit) {
        long[] found = new long[200_000];
        int size = 0;
        for (long half = 1; half <= limit; half *= 10) {
            for (long prefix = half; prefix < half * 10; prefix++) {
                long odd = mirror(prefix, false);
                if (odd > limit) {
                    break;
                }
                found[size++] = odd;
                long even = mirror(prefix, true);
                if (even <= limit) {
                    found[size++] = even;
                }
            }
        }
        long[] out = Arrays.copyOf(found, size);
        Arrays.sort(out);
        return out;
    }

    /** Mirrors a prefix into a palindrome, dropping its last digit when odd. */
    private static long mirror(long prefix, boolean even) {
        long value = prefix;
        long rest = even ? prefix : prefix / 10;
        while (rest > 0) {
            value = value * 10 + rest % 10;
            rest /= 10;
        }
        return value;
    }
}
