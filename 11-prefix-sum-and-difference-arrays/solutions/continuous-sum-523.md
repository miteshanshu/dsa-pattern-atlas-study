# Solution: Continuous Subarray Sum (523)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution: Continuous Subarray Sum (523)](../diagrams/divisible-solution-523.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seed residue 0 at position -1"] --> B
 B["Fold prefix mod k"] --> C
 C["Residue seen 2+ places back?"] --> D
 D["Yes: a good run exists"] --> E
 E["No: keep earliest position"]
```

</details>

[Editable diagram](../diagrams/divisible-solution-523.mmd).

## Problem and contract

[Problem 523](https://leetcode.com/problems/continuous-subarray-sum/): given an integer array `nums` and an integer `k`, return true if `nums` has a subarray of length at least two whose sum is a multiple of `k`. 0 is a multiple of every `k`. Constraints from the saved official statement: `1 <= nums.length <= 10^5`, `0 <= nums[i] <= 10^9`, `1 <= k <= 2^31 - 1`. Official examples: `[23,2,4,6,7], k = 6` gives true, `[23,2,6,4,7], k = 6` gives true, and `[23,2,6,4,7], k = 13` gives false.

## Approach

The same residue equality as the row, with the payload changed from a count to a position. A good run of length at least two ends where the current remainder was already seen at least two places earlier, so the map keeps the earliest position of each remainder. The earliest position gives the longest run for that remainder; if even that run is too short, no later start helps. A repeated remainder never overwrites the stored position. Seed remainder 0 at position -1 so a good run starting at the first value is found.

## Native code

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: a good run of length at least two ends where the same prefix residue was seen two or more places earlier. */
public final class ContinuousSubarray {
    public boolean checkSubarraySum(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        Map<Long, Integer> first = new HashMap<>();
        first.put(0L, -1);
        long prefix = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix = ((prefix + nums[i]) % k + k) % k;
            Integer earlier = first.get(prefix);
            if (earlier != null && i - earlier >= 2) return true;
            if (earlier == null) first.put(prefix, i);
        }
        return false;
    }
}
```

## Complexity

O(n) expected time, O(min(n, k)) space.

## What was tested

The official examples above. Against a loop over every run on 2000 random arrays with values from 0 to 9 and divisors from 1 to 9, against the main class of the row on the same arrays, and on 30,000 independently checked cases from a separate harness. A 100,000-value array with `k = 2^31 - 1` runs against the main class, and `[0, 0]` with `k = 1` answers true.

## Mistakes to avoid

- Keeping a count when a length must be proved: a repeated remainder says nothing about how far apart the boundaries are.
- Overwriting the earliest position: the latest start gives the shortest run, which can fail the length test where the earliest would pass.
- Forgetting that 0 is a multiple of k: two zeros in a row are a good run.

## A dry run on 23 2 4 6 7, k = 6

Folded residues walk `5 1 5 5 0` against the seed `{0:-1}`. At index 1 the residue is 1, not seen before, so it is stored. At index 2 the residue is 5, seen at index 0, and `2 - 0 = 2 >= 2`: the run `2 4` sums to 6 and the answer is true.

## Why the earliest position decides

If the same remainder sits at positions `s < e`, the run between sums to a multiple of `k` and has length `e - s`. The earliest `s` maximizes that length for the remainder, so a yes from the earliest position settles the question for every later start.
