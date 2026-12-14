# Prefix Modulo + Frequency Map

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: Prefix Modulo + Frequency Map pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefix-modulo-frequency-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Runs wanted by remainder of sum"] --> B
 B["Fold prefix to least residue"] --> C
 C["Count, earliest, or latest payload"] --> D
 D["Count before record"] --> E
 E["Seed residue 0"]
```

</details>

[Editable diagram](../11-prefix-sum-and-difference-arrays/diagrams/prefix-modulo-frequency-pattern.mmd).

## When this pattern fits

Use it when a run is wanted by the remainder of its sum, not the sum itself: counting divisible runs, as in problem 974, proving one exists with a minimum length, as in problem 523, or finding the shortest run to remove, as in problem 1590. The values may be negative or zero. The lesson that applies is [Subarray Sum Divisible by K](../11-prefix-sum-and-difference-arrays/notes/09-subarray-sum-divisible-by-k.md). The PDF names this technique Prefix Modulo + Frequency Map, and this guide reads that name as keeping the prefix sum of the walk taken modulo the divisor and a map keyed on the remainder. If the target is an exact sum rather than a remainder, use the [Prefix Frequency HashMap guide](prefix-frequency-hashmap.md) or its position-keeping siblings.

## The rule

Let `pre[j]` be the sum of the first `j` values. A run from `i` to `j` is divisible by `k` exactly when `pre[i] mod k = pre[j] mod k`, so each earlier boundary with the same remainder closes one divisible run. Fold every value that touches the map to the least non-negative residue with `((x % k) + k) % k`, because Java's `%` keeps the sign of the left side. Seed remainder 0, with a count of 1 for counting or at position -1 for positions. Count or check before recording, so no boundary pairs with itself. The payload follows the question: a count for how many, the earliest position for existence with a length, the latest position for the shortest. The [proof page](../11-prefix-sum-and-difference-arrays/explanations/divisible-proof.md) gives the invariant, and the [ledger](../11-prefix-sum-and-difference-arrays/worked-examples/divisible-ledger.md) traces every step of the sample.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.HashMap;
import java.util.Map;

/** Template: count the runs whose sum is a multiple of k by keeping how often each prefix residue appeared. */
public final class ModuloFrequency {
    private ModuloFrequency() { }

    /** The number of non-empty subarrays of a whose values sum to a multiple of k. Values may be negative or zero. */
    public static long countDivisible(int[] a, int k) {
        Map<Long, Long> seen = new HashMap<>();
        seen.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int i = 0; i < a.length; i++) {
            prefix = ((prefix + a[i]) % k + k) % k;
            count += seen.getOrDefault(prefix, 0L);
            seen.merge(prefix, 1L, Long::sum);
        }
        return count;
    }
}
```

## Limits

The expected time is O(n), but a map lookup has no worst-case guarantee. The count form uses O(k) space, since only `k` residues exist. Prefixes and counts are `long`, since values reach 10^9, arrays reach 10^5, and a count can reach `n * (n + 1) / 2`. The divisor must be at least 1. A window with two edges does not apply, because negative values let the sum move either way as an edge moves; the [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/divisible-versus-window.md) sets the walk next to a loop over all runs. Whole-array edge rules belong to the question, as in problem 1590, where removing everything is not allowed and a best length equal to the array means -1.
