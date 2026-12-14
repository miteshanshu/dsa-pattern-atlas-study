# Prefix Sum + HashMap

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: Prefix Sum + HashMap pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefix-sum-hashmap-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count runs that sum to k"] --> B
 B["Prefix sum of the walk so far"] --> C
 C["Earlier prefix is current minus k"] --> D
 D["Map: look up first, then record"]
```

</details>

[Editable diagram](../11-prefix-sum-and-difference-arrays/diagrams/prefix-sum-hashmap-pattern.mmd).

## When this pattern fits

Use it when a question about contiguous runs has an exact sum, the values may be negative or zero, and an earlier boundary has to match a later one: counting the runs with a given sum, or choosing runs by a prefix state. The lesson that applies is [Subarray Sum Equals K](../11-prefix-sum-and-difference-arrays/notes/06-subarray-sum-equals-k.md). The PDF names this technique Prefix Sum + HashMap, and this guide reads that name as keeping the prefix sum of the walk so far and a map from each earlier prefix value to how many times it appeared. The same shape works with two counters when only parity matters, with a set when picks must not overlap, and with the latest index of each prefix when the shortest run is wanted.

## The rule

Let `pre[j]` be the sum of the first `j` values, with `pre[0] = 0`. A run from `i` to `j` sums to `pre[j] - pre[i]`, so it sums to the target `k` exactly when the earlier prefix equals `pre[j] - k`. Seed the map with 0 seen once, walk the values, look up `prefix - k` and add the count found, and only then record the prefix. The lookup before the record keeps a target of 0 from matching a boundary with itself. The [proof page](../11-prefix-sum-and-difference-arrays/explanations/subarray-sum-proof.md) gives the invariant and the exchange argument for the non-overlapping picks, and the [ledger](../11-prefix-sum-and-difference-arrays/worked-examples/subarray-sum-ledger.md) traces every step of four questions.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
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
```

## Limits

The expected time is O(n), but a map lookup has no worst-case guarantee, so nothing here is a hard bound. Prefixes and counts are `long`; a prefix of large `int` values and a count near `n * (n + 1) / 2` both pass the `int` range. The pattern needs values that stay fixed between questions, and it does not count runs whose sum lies in a range or runs modulo a number other than the parity case. The greedy set form of `maxNonOverlapping` fits the "most non-overlapping runs" question; it is not a recipe for other choices such as the longest total length. The [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/subarray-sum-map-versus-window.md) sets the map next to a loop over all runs and a window with two edges. The earlier [ordered prefix-frequency contract](../08-hashing/patterns/ordered-prefix-frequency-contract.md) covers the same problem from the Hashing chapter, and the [Prefix Sum Frequency Map guide](prefix-sum-frequency-map.md) covers the frequency form from the Arrays chapter.
