# Count the Number of Beautiful Subarrays, 2588

[Official problem](https://leetcode.com/problems/count-the-number-of-beautiful-subarrays/) | [Practice route](../problem-sets/subarray-xor-practice.md) | [Hashing](../README.md) | [Repository](../../README.md)

![Diagram: Count the Number of Beautiful Subarrays, 2588](../diagrams/xor-beautiful-2588.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One legal move clears two ones<br/>in the same column"] --> B["Every column keeps its parity<br/>Odd cannot finish at zero"]
 B --> C["Even counts are sufficient<br/>Pair and clear each column"]
 C --> D["Beautiful means range XOR zero<br/>Two boundary prefixes are equal"]
 D --> E["Count earlier equal prefixes<br/>Then record the new one"]
```

</details>

A legal move chooses two different positions that both have bit k set and subtracts 2^k from both. The question asks how many nonempty ranges can become all zero. It does not allow arbitrary subtraction from every element of a range. The legal move is the reason XOR parity appears.

## Prove both directions before counting

In one column, a legal move removes exactly two ones. Its parity is unchanged. An odd count cannot reach zero, so every column must begin even. That proves necessity.

For sufficiency, take any column with an even positive number of ones. Pair the positions containing those ones. Clear that bit in each pair with a legal move. Subtracting a power of two from a number with that bit set clears it without borrowing and leaves every other column unchanged. Repeat for each column. The process ends with all values zero. Thus even counts in every column are sufficient too.

A column has even multiplicity exactly when its XOR column is zero. Therefore a range is beautiful exactly when its total XOR is zero. All-zero ranges already satisfy the condition and need no moves.

## From a slow oracle to prefix counting

A direct baseline visits every range and counts one-bits in each column. It accepts a range only when all column counts are even. For fixed int width this uses quadratic ranges and extra per-range work. Extending a running XOR per start reduces that baseline to O(n squared) time and O(1) state.

To remove the start loop, use prefix XOR. A range has XOR zero when its two boundary prefixes are equal. Before recording the new boundary, add the frequency of its parity state among earlier boundaries. Seed state zero once. This is the general [earlier-frequency contract](../patterns/earlier-xor-frequency-contract.md) with target zero.

## Dry run

For `[4,3,1,2,4]`, boundary XORs are `[0,4,7,6,4,0]`. At end four, state 4 matches the earlier boundary one and identifies `[3,1,2]`. At end five, state zero matches boundary zero and identifies the full range. No other repeated state appears, so the answer is two.

For `[0,0,0]`, additions are one, two and three, yielding six ranges. Updating the map before the lookup instead adds two, three and four, counting three empty ranges that are not allowed.

## Ordinary Java judge class

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Solution {
    public long beautifulSubarrays(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        for (int value : nums) {
            if (value < 0) throw new IllegalArgumentException("values must be nonnegative");
        }
        Map<Integer, Long> boundaries = new HashMap<>();
        boundaries.put(0, 1L);
        int parity = 0;
        long answer = 0;
        for (int value : nums) {
            parity ^= value;
            answer += boundaries.getOrDefault(parity, 0L);
            boundaries.put(parity, boundaries.getOrDefault(parity, 0L) + 1L);
        }
        return answer;
    }
}
```

The implementation rejects null and negative values. Official inputs are nonnegative and nonempty. Empty input is an explicit course extension returning zero. The code accepts all nonnegative ints rather than imposing the narrower official value cap. It leaves nums unchanged.

## Correctness and cost

The bit-pair proof establishes the exact zero-XOR condition. At each end boundary, the map contains exactly all earlier boundaries. Each equal state gives one beautiful range ending there; no other state can. Recording after counting preserves the invariant and excludes empty ranges. Distinct right boundaries identify distinct ranges.

There is one pass, with expected O(1) HashMap work per value under proper hash dispersion, for expected O(n) time. At most n+1 states are stored, for O(n) auxiliary space. This is not an unconditional worst-case hash-table guarantee. For 100000 zeros the answer is 5000050000, so both accumulation and return use long. XOR itself stays in int and does not suffer numeric addition overflow.

## Mistakes and revision

Do not replace the move with arbitrary subtraction, confuse even sum with even column counts, or use a set instead of frequencies. Do not discard the seeded boundary or insert the current boundary first. A single zero is beautiful. A single positive value is not, because two different positions are required to clear a bit.

Hints: track one column's parity, prove how to clear every even column, then count equal boundary states. The automated adapter is mechanically equivalent to the standalone class. Independent tests inspect per-range arithmetic column counts rather than reusing the same prefix recurrence. No personal solve or online acceptance is claimed. Compare [the count-versus-longest decision](../comparisons/xor-frequency-earliest-and-window.md) before moving to the reused Hard parity-mask problem.
