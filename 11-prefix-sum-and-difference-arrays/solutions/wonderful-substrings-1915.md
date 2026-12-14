# Solution: Number of Wonderful Substrings (1915)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1915](../diagrams/xork-solution-1915.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["mask ^= bit of the letter"] --> B
 B["Same earlier mask: all counts even"] --> C
 C["Mask ^ one bit: exactly one odd"] --> D
 D["Add both counts, then record mask"]
```

</details>


## Problem and contract

[Problem 1915](https://leetcode.com/problems/number-of-wonderful-substrings/) gives a string `word` over the first ten lowercase letters and asks for the number of substrings in which at most one letter appears an odd number of times. Official examples: `aba` gives 4, `aabb` gives 9, `he` gives 2. Official constraints: `1 <= word.length <= 10^5`, so the answer is a `long`.

## Approach

A ten-bit mask is the parity state: folding a letter flips its bit with `mask ^= 1 << bit`. A run has every count even exactly when its two boundary masks are equal, and it has exactly one odd count exactly when the two masks differ in one bit. The map holds the frequency of each earlier mask, seeded with mask `0` seen once. Each step adds the frequency of the same mask plus the frequencies of the ten one-bit neighbours, then records the mask. This is the row's count with eleven targets: `k = 0` and the ten single bits.

## Native code

```java
import java.util.HashMap;
import java.util.Map;

/** Standalone solution: the number of substrings in which at most one letter has an odd count, from a parity mask and a frequency map. */
public final class WonderfulSubstrings {
    public long wonderfulSubstrings(String word) {
        Map<Integer, Long> seen = new HashMap<>();
        seen.put(0, 1L);
        int mask = 0;
        long count = 0;
        for (int i = 0; i < word.length(); i++) {
            mask ^= 1 << (word.charAt(i) - 'a');
            count += seen.getOrDefault(mask, 0L);
            for (int b = 0; b < 10; b++) count += seen.getOrDefault(mask ^ (1 << b), 0L);
            seen.merge(mask, 1L, Long::sum);
        }
        return count;
    }
}
```

## Complexity

O(n) time with ten neighbour lookups per step, O(1) extra space beyond the bounded mask map.

## What was tested

The official examples above. Against a direct count of every substring on 3000 random words over a small alphabet, on 30,000 independently checked cases from a separate harness, and on a full-length word of 100,000 equal letters, whose wonderful count is every substring, `n(n + 1) / 2`.

## Mistakes to avoid

- Counting only equal masks. The ten one-bit neighbours carry the runs with one odd count.
- Recording the mask before counting, which pairs a boundary with itself.
- Using `int` for the count; the largest answer is about five billion.

## A dry run on aba

Fold `a`: mask `01`, neighbour `00` matches the seed, count 1. Fold `b`: mask `11`, neighbour `01` matches, count 2. Fold `a`: mask `10`, neighbours `11` and `00` each match once, count 4. The official example.
