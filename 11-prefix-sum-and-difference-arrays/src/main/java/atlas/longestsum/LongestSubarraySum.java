package atlas.longestsum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Prefix sums with the first occurrence of each prefix: the longest run with a given sum ends as late as possible and starts at the earliest matching prefix. */
public final class LongestSubarraySum {
    private LongestSubarraySum() { }

    /** The length of the longest non-empty subarray whose sum is k, or 0 when there is none. Values may be negative or zero. */
    public static int longestWithSum(int[] a, long k) {
        Objects.requireNonNull(a, "a");
        Map<Long, Integer> first = new HashMap<>();
        first.put(0L, 0);
        long prefix = 0;
        int best = 0;
        for (int i = 1; i <= a.length; i++) {
            prefix += a[i - 1];
            Integer j = first.get(prefix - k);
            if (j != null) best = Math.max(best, i - j);
            first.putIfAbsent(prefix, i);
        }
        return best;
    }

    /** For each query, the largest number of values that can be taken from nums with a sum at most the query. A subsequence, so order does not matter: sort and take the smallest first. */
    public static int[] answerLimitedSumQueries(int[] nums, int[] queries) {
        Objects.requireNonNull(nums, "nums");
        Objects.requireNonNull(queries, "queries");
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        long[] pre = new long[sorted.length + 1];
        for (int i = 0; i < sorted.length; i++) pre[i + 1] = pre[i] + sorted[i];
        int[] answer = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int lo = 0, hi = sorted.length;
            while (lo < hi) {
                int mid = (lo + hi + 1) >>> 1;
                if (pre[mid] <= queries[q]) lo = mid; else hi = mid - 1;
            }
            answer[q] = lo;
        }
        return answer;
    }

    /** The longest interval in which tiring days (more than 8 hours) are strictly more than non-tiring days. A +1/-1 walk, and the earliest index of each prefix. */
    public static int longestWellPerforming(int[] hours) {
        Objects.requireNonNull(hours, "hours");
        int n = hours.length, off = n + 1;
        int[] first = new int[2 * n + 3];
        Arrays.fill(first, -1);
        first[off] = 0;
        int prefix = 0, best = 0;
        for (int i = 1; i <= n; i++) {
            prefix += hours[i - 1] > 8 ? 1 : -1;
            if (prefix > 0) {
                best = i;
            } else if (first[prefix - 1 + off] >= 0) {
                best = Math.max(best, i - first[prefix - 1 + off]);
            }
            if (first[prefix + off] < 0) first[prefix + off] = i;
        }
        return best;
    }

    /** The number of non-empty subarrays of a permutation whose median is k. The walk keeps the balance of values greater than k minus values less than k around the position of k. */
    public static int countMedianK(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        int n = nums.length, pivot = -1;
        for (int i = 0; i < n; i++) if (nums[i] == k) { pivot = i; break; }
        if (pivot < 0) return 0;
        Map<Integer, Integer> left = new HashMap<>();
        left.put(0, 1);
        int balance = 0;
        for (int i = pivot - 1; i >= 0; i--) {
            balance += nums[i] > k ? 1 : -1;
            left.merge(balance, 1, Integer::sum);
        }
        balance = 0;
        long count = 0;
        for (int i = pivot; i < n; i++) {
            if (nums[i] != k) balance += nums[i] > k ? 1 : -1;
            count += left.getOrDefault(-balance, 0) + left.getOrDefault(1 - balance, 0);
        }
        return (int) count;
    }
}
