# Solution: Maximum Number of Non-Overlapping Subarrays With Sum Equals Target (1546)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1546: given an array `nums` and an integer `target`, return the maximum number of non-empty non-overlapping subarrays such that the sum of values in each subarray is equal to target. Official limits: `1 <= nums.length <= 10^5`, `-10^4 <= nums[i] <= 10^4` and `0 <= target <= 10^6`. Examples: `[1,1,1,1,1]` with target 2 answers 2 and `[-1,3,5,1,4,2,-9]` with target 6 answers 2.

![Diagram: Solution: Maximum Number of Non-Overlapping Subarrays With Sum Equals Target (1546)](../diagrams/subarray-sum-solution-1546.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Set of prefixes since the last pick"] --> B
 B["Prefix minus target in the set"] --> C
 C["Count a pick, clear the set"] --> D
 D["Record the prefix, go on"]
```

</details>

[Editable diagram](../diagrams/subarray-sum-solution-1546.mmd).

## Approach

The lesson counts matching pairs of boundaries; here the chosen pairs must not overlap and as many as possible are wanted. Keep a set of the prefix values seen since the last pick, starting with 0. When `prefix - target` is in the set, a matching subarray ends at the current position: count it, clear the set so nothing reaches back across the pick, and record the current prefix, which is where the next subarray may start. Taking a subarray as soon as it ends is safe, because any choice that starts with a later-ending subarray can swap it for this one and keep the rest.

## Native code

```java
import java.util.HashSet;
import java.util.Set;

/** Standalone solution: a set of prefixes since the last pick, cleared whenever a subarray with the target sum ends. */
public final class NonOverlappingSums {
    public int maxNonOverlapping(int[] nums, int target) {
        Set<Long> seen = new HashSet<>();
        seen.add(0L);
        long prefix = 0;
        int count = 0;
        for (int v : nums) {
            prefix += v;
            if (seen.contains(prefix - target)) {
                count++;
                seen.clear();
            }
            seen.add(prefix);
        }
        return count;
    }
}
```

## Complexity

Time O(n) expected for one pass with set lookups. Space O(n) for the set. The prefix sum is a `long`, since 100000 values of 10000 reach 1 billion and the class also accepts any `int` values through the standalone signature.

## What was tested

The native class returns 2 on both official examples. In `SubarraySumPracticeTest` it matches the main class and a dynamic program that tries every start for every end, on 3000 random arrays of length 1 to 13 with values from -4 to 4 and targets from 0 to 5, and 100000 ones with target 2 give 50000. A separate harness compares the native class with its own dynamic program on 30000 random cases (seed 1026) and printed `ok 30000 seed 1026`. The saved official data has no Java method template, so the method names are my own choice and the classes were not run against an online judge.

## Mistakes to avoid

Keeping prefixes from before the last pick in the set, which lets a new subarray reach back across the pick and overlap it. Not seeding the set with 0, so a subarray that starts at the first value is missed. Clearing the set without adding the current prefix, so the next subarray cannot begin where the last one ended. Answering with the total length covered instead of the number of subarrays.

## A dry run on -1 3 5 1 4 2 -9 with target 6

Official example 2 answers 2. The set starts as `{0}`.

- -1: prefix -1, look for -7, no. Set `{-1, 0}`.
- 3: prefix 2, look for -4, no. Set `{-1, 0, 2}`.
- 5: prefix 7, look for 1, no. Set `{-1, 0, 2, 7}`.
- 1: prefix 8, look for 2, yes: `5 1` is the first pick. Clear and record 8. Set `{8}`.
- 4: prefix 12, look for 6, no. Set `{8, 12}`.
- 2: prefix 14, look for 8, yes: `4 2` is the second pick. Clear and record 14.
- -9: prefix 5, look for -1, no.

The third matching subarray, `3 5 1 4 2 -9`, is skipped because it overlaps the first pick.

## Why the earliest pick is safe

A subarray that ends earlier leaves more room to the right. Take any largest set of non-overlapping matches and look at its first subarray: the walk found a match that ends no later, and swapping the two keeps the set valid and the same size. So a largest set exists whose first pick is the one the walk takes, and the rest is the same question on the part after the pick. The cleared set is exactly the part after the pick.
