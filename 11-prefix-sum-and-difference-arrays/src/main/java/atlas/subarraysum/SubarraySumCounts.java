package atlas.subarraysum;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Prefix sums with a map of earlier prefixes: a subarray sums to k when the prefix before it equals the current prefix minus k. */
public final class SubarraySumCounts {
    private static final long MOD = 1_000_000_007L;

    private SubarraySumCounts() { }

    /** The number of non-empty subarrays whose sum is k. Values may be negative or zero. */
    public static long countWithSum(int[] a, long k) {
        Objects.requireNonNull(a, "a");
        Map<Long, Long> earlier = new HashMap<>();
        earlier.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int v : a) {
            prefix += v;
            count += earlier.getOrDefault(prefix - k, 0L);
            earlier.merge(prefix, 1L, Long::sum);
        }
        return count;
    }

    /** The number of subarrays with an odd sum, modulo 10^9 + 7. Only the parity of the prefix matters, so two counters replace the map. */
    public static int oddSumSubarrays(int[] a) {
        Objects.requireNonNull(a, "a");
        long even = 1, odd = 0, count = 0;
        int parity = 0;
        for (int v : a) {
            parity ^= v & 1;
            if (parity == 1) {
                count += even;
                odd++;
            } else {
                count += odd;
                even++;
            }
        }
        return (int) (count % MOD);
    }

    /** The largest number of non-empty, non-overlapping subarrays that each sum to target: take a match as early as it ends, then start fresh. */
    public static int maxNonOverlapping(int[] a, long target) {
        Objects.requireNonNull(a, "a");
        Set<Long> seen = new HashSet<>();
        seen.add(0L);
        long prefix = 0;
        int count = 0;
        for (int v : a) {
            prefix += v;
            if (seen.contains(prefix - target)) {
                count++;
                seen.clear();
            }
            seen.add(prefix);
        }
        return count;
    }

    /** The smallest total length of two non-overlapping subarrays that each sum to target, or -1 if there are no two. */
    public static int minTwoLengths(int[] a, long target) {
        Objects.requireNonNull(a, "a");
        int n = a.length, none = Integer.MAX_VALUE;
        int[] best = new int[n + 1];
        best[0] = none;
        Map<Long, Integer> last = new HashMap<>();
        last.put(0L, 0);
        long prefix = 0;
        int answer = none;
        for (int i = 1; i <= n; i++) {
            prefix += a[i - 1];
            best[i] = best[i - 1];
            Integer j = last.get(prefix - target);
            if (j != null) {
                int length = i - j;
                best[i] = Math.min(best[i], length);
                if (best[j] != none) answer = Math.min(answer, best[j] + length);
            }
            last.put(prefix, i);
        }
        return answer == none ? -1 : answer;
    }
}
