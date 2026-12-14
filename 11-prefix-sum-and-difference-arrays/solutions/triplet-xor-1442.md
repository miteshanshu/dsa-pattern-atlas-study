# Solution: Count Triplets That Can Form Two Arrays of Equal XOR (1442)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution: Count Triplets That Can Form Two Arrays of Equal XOR (1442)](../diagrams/prefixxor-solution-1442.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Equal halves, run XOR 0"] --> B
 B["Equal prefix boundaries"] --> C
 C["Run l..r offers r-l-1 splits"] --> D
 D["Add count*(r-1) - positionSum"]
```

</details>

[Editable diagram](../diagrams/prefixxor-solution-1442.mmd).

## Problem and contract

[Problem 1442](https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/): given an array `arr`, count triplets `i < j <= k` where the XOR of `arr[i..j-1]` equals the XOR of `arr[j..k]`. Constraints from the saved official statement: `1 <= arr.length <= 300`, `1 <= arr[i] <= 10^8`. Official examples: `[2,3,1,6,7]` gives 4, and `[1,1,1,1,1]` gives 10.

## Approach

Equal halves mean the whole run `i..k` XORs to 0, because `a == b` is `a ^ b == 0`. A zero-XOR run is a pair of boundaries with equal prefix XORs, and a run from boundary `l` to boundary `r` offers `r - l - 1` places for the split `j`. The walk keeps a count and a position sum per prefix value, seeded with 0 at position 0, and at boundary `r` adds `count * (r - 1) - positionSum` before recording `r`.

## Native code

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: equal halves mean a zero XOR over the whole run, so equal prefix XORs close triplets. */
public final class TripletCounter {
    public int countTriplets(int[] arr) {
        Objects.requireNonNull(arr, "arr");
        Map<Integer, Integer> seen = new HashMap<>();
        Map<Integer, Long> positions = new HashMap<>();
        seen.put(0, 1);
        positions.put(0, 0L);
        int pre = 0;
        long count = 0;
        for (int r = 1; r <= arr.length; r++) {
            pre ^= arr[r - 1];
            int c = seen.getOrDefault(pre, 0);
            count += (long) c * (r - 1) - positions.getOrDefault(pre, 0L);
            seen.merge(pre, 1, Integer::sum);
            positions.merge(pre, (long) r, Long::sum);
        }
        return (int) count;
    }
}
```

## Complexity

O(n) expected time, O(n) space.

## What was tested

The official examples above. Against a triple loop that computes both halves of every split on 2000 random arrays, against the main class of the row on the same arrays, and on 30,000 independently checked cases from a separate harness. A 300-value all-equal array at the official limit runs against the main class.

## Mistakes to avoid

- Counting boundary pairs as the answer: each pair closes one run, and the run contributes one triplet per split.
- Recording the boundary before counting it: the boundary would pair with itself.
- Forgetting the seed of prefix 0 at position 0: a zero-XOR run starting at the first value needs it.

## A dry run on 2 3 1 6 7

The boundaries are `0 2 1 0 6 1`. Prefix 0 repeats at boundary 3 and adds `1 * 2 - 0 = 2` triplets, prefix 1 repeats at boundary 5 and adds `1 * 4 - 2 = 2` more. Total 4, matching the official list: (0,1,2), (0,2,2), (2,3,4) and (2,4,4).

## Why the formula adds r - l - 1 per pair

A run from boundary `l` to boundary `r` covers values `l..r-1`, and the split `j` can sit at any of `l + 1 .. r - 1`, which is `r - l - 1` positions. Summed over the earlier equal boundaries, that is `count * (r - 1) - positionSum`, one addition per boundary.
