# Prefix XOR + HashMap

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: Prefix XOR + HashMap pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefix-xor-map-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["x ^ x = 0, x ^ 0 = x"] --> B
 B["Keep the running XOR and a map"] --> C
 C["Boundary needed = pre ^ k"] --> D
 D["Count the matches before recording"]
```

</details>

## When this pattern fits

Use it when a question asks for the count or best length of contiguous runs whose XOR hits a target: how many subarrays XOR to `k`, how many substrings have a given parity profile, or the longest run with an even profile. The shared prefix cancels, so each run is two boundaries, and the map answers how many earlier boundaries fit.

## The rule

Keep `pre`, the XOR of the walk so far, seeded at `0`. A run from `l` to `r - 1` XORs to `pre[r] ^ pre[l]`, so it hits the target `k` exactly when the earlier boundary equals `pre[r] ^ k`. The map holds how often each earlier boundary appeared, seeded with `0` seen once, and the count is added before the current boundary is recorded. Parity questions are the same shape with a bit mask as the state: equal masks close an even run, masks one bit apart close a run with one odd count, and the longest form keeps the first position of each mask instead of a count.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.HashMap;
import java.util.Map;

/** Template: count the subarrays whose XOR equals k with one running XOR and a frequency map of earlier boundaries. */
public final class PrefixXorMapTemplate {
    private PrefixXorMapTemplate() { }

    /** The number of subarrays of arr whose XOR equals k. */
    public static long countSubarraysXorK(int[] arr, int k) {
        Map<Integer, Long> seen = new HashMap<>();
        seen.put(0, 1L);
        int pre = 0;
        long count = 0;
        for (int v : arr) {
            pre ^= v;
            count += seen.getOrDefault(pre ^ k, 0L);
            seen.merge(pre, 1L, Long::sum);
        }
        return count;
    }
}
```

## Limits

The count is one pass, O(n) time and O(states) space, but a single one-off question on a short input is cheaper walked directly. XOR is bitwise, so values stay inside the `int` range with no carry; counts are `long`. AND and OR do not cancel, so runs defined by them are not this pattern. The [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/xork-versus-walks.md) sets the map next to direct walks, and the [prefix XOR guide](xor-prefix-cancellation.md) holds the stored-prefix range form of the previous row.

## Related guides

The hashing chapter row [Subarray XOR Equals K](../08-hashing/notes/09-subarray-xor-equals-k.md) reviews the same technique for its own source row with the guide [earlier XOR frequency contract](../08-hashing/patterns/earlier-xor-frequency-contract.md). This guide carries the complete tested template for the prefix chapter row.
