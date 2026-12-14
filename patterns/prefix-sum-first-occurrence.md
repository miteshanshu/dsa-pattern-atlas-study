# Prefix Sum + First Occurrence Map

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: Prefix Sum + First Occurrence Map pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefix-sum-first-occurrence-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Longest run with sum k"] --> B
 B["Prefix sum of the walk so far"] --> C
 C["Earliest earlier prefix decides the length"] --> D
 D["Record each prefix only the first time"]
```

</details>

[Editable diagram](../11-prefix-sum-and-difference-arrays/diagrams/prefix-sum-first-occurrence-pattern.mmd).

## When this pattern fits

Use it when a question asks for the longest or shortest contiguous run with an exact sum, the values may be negative or zero, and the best earlier boundary is the one that matters. The lesson that applies is [Longest Subarray Sum K](../11-prefix-sum-and-difference-arrays/notes/07-longest-subarray-sum-k.md). The PDF names this technique Prefix Sum + First Occurrence Map, and this guide reads that name as keeping the prefix sum of the walk so far and a map from each prefix value to the first boundary where it appeared. The same shape works with an offset array when the prefix is bounded, as in problem 1124, and with counts of each state around a pivot, as in problem 2488.

## The rule

Let `pre[j]` be the sum of the first `j` values, with `pre[0] = 0`. A run from `i` to `j` sums to the target `k` exactly when `pre[i] = pre[j] - k`, and for a fixed `j` the longest run starts at the earliest such `i`. Seed the map with prefix 0 at boundary 0, walk the values, look up `prefix - k` and keep the largest length, and record the current prefix only when it is new. Never update a stored boundary: the first occurrence is the one every future end wants. The [proof page](../11-prefix-sum-and-difference-arrays/explanations/subarray-longest-proof.md) gives the invariant and the exchange arguments, and the [ledger](../11-prefix-sum-and-difference-arrays/worked-examples/subarray-longest-ledger.md) traces every step of four questions.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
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
```

## Limits

The expected time is O(n), but a map lookup has no worst-case guarantee. Prefixes are `long`, since a prefix of large `int` values passes the `int` range. Keeping the first occurrence is the rule for the longest run; the count of runs needs how often each prefix appeared, which is the previous lesson, and the shortest run needs the latest occurrence. The +1/-1 shortcut of problem 1124 relies on steps of exactly one. The median count of problem 2488 relies on distinct values. Updates make the map stale. The [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/subarray-longest-versus-window.md) sets the walk next to a loop over all runs and a window with two edges. The earlier [first occurrence dominance guide](../08-hashing/patterns/first-occurrence-dominance.md) covers the same idea from the Hashing chapter, and the [Prefix Sum + HashMap guide](prefix-sum-hashmap.md) covers the counting form.
