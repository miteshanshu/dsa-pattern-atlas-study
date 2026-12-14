# Prefix Frequency HashMap

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: Prefix Frequency HashMap pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefix-frequency-hashmap-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count runs with sum zero"] --> B
 B["Prefix sum of the walk so far"] --> C
 C["Each earlier equal prefix closes one run"] --> D
 D["Record the prefix count"]
```

</details>

[Editable diagram](../11-prefix-sum-and-difference-arrays/diagrams/prefix-frequency-hashmap-pattern.mmd).

## When this pattern fits

Use it when a question asks for the count of contiguous runs with an exact sum, the values may be negative or zero, and every earlier boundary matters. The lesson that applies is [Count Zero-Sum Subarrays](../11-prefix-sum-and-difference-arrays/notes/08-count-zero-sum-subarrays.md). The PDF names this technique Prefix Frequency HashMap, and this guide reads that name as keeping the prefix sum of the walk so far and a map from each prefix value to how many times it appeared. The same counting shape works with the value itself as the key, as in problem 1512, on the walks of a tree, as in problem 437, and with a derived key, as in problem 2364.

## The rule

Let `pre[j]` be the sum of the first `j` values, with `pre[0] = 0`. A run from `i` to `j` sums to 0 exactly when `pre[i] = pre[j]`, so each earlier boundary with the same prefix closes one run. Seed the map with prefix 0 seen once, walk the values, add the stored count of the current prefix, and then record it. For a general target `k`, look up `prefix - k` instead: that is the [Prefix Sum + HashMap guide](prefix-sum-hashmap.md) of the earlier lesson. The [proof page](../11-prefix-sum-and-difference-arrays/explanations/zero-sum-proof.md) gives the invariant and the pair-counting arguments, and the [ledger](../11-prefix-sum-and-difference-arrays/worked-examples/zero-sum-ledger.md) traces every step of four questions.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
import java.util.HashMap;
import java.util.Map;

/** Template: count the runs whose values sum to zero by keeping how often each prefix appeared. */
public final class ZeroSumFrequency {
    private ZeroSumFrequency() { }

    /** The number of non-empty subarrays of a whose values sum to zero. Values may be negative or zero. */
    public static long countZeroSum(int[] a) {
        Map<Long, Long> seen = new HashMap<>();
        seen.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int i = 0; i < a.length; i++) {
            prefix += a[i];
            count += seen.getOrDefault(prefix, 0L);
            seen.merge(prefix, 1L, Long::sum);
        }
        return count;
    }
}
```

## Limits

The expected time is O(n), but a map lookup has no worst-case guarantee. Prefixes are `long`, since a prefix of large `int` values passes the `int` range, and the count is `long`, since it can reach `n * (n - 1) / 2`. Keeping the count is the rule for this row; the longest run needs the first position, which is the [Prefix Sum + First Occurrence Map guide](prefix-sum-first-occurrence.md). On a tree the map must be cleaned on the way back, as in problem 437. Updates make the map stale. The [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/zero-sum-versus-window.md) sets the walk next to a loop over all runs and a window with two edges. The earlier [frequency counting guide](hashmap-frequency-counting.md) covers the counting form from the Hashing chapter.
