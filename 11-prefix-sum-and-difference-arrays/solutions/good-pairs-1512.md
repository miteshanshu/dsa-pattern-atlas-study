# Solution: Number of Good Pairs (1512)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1512: given an array of integers `nums`, return the number of good pairs. A pair `(i, j)` is called good if `nums[i] == nums[j]` and `i < j`. Official limits: `1 <= nums.length <= 100` and `1 <= nums[i] <= 100`. Examples: `[1,2,3,1,1,3]` answers 4, `[1,1,1,1]` answers 6 and `[1,2,3]` answers 0.

![Diagram: Solution: Number of Good Pairs (1512)](../diagrams/zero-sum-solution-1512.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["How often did this value appear"] --> B
 B["Add that count to the answer"] --> C
 C["Record the value"] --> D
 D["Pairs are counted at the right end"]
```

</details>

[Editable diagram](../diagrams/zero-sum-solution-1512.mmd).

## Approach

Each new value pairs with every earlier equal value, so the stored count of the current value is exactly the number of good pairs that end here. Keep how often each value appeared in a map, walk left to right, add the stored count of the current value, then record it. This is the counting shape of the lesson with the value itself as the key: no prefix sums are needed, because a pair only asks whether two values match. The lesson page says so.

## Native code

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: count pairs with equal values by keeping how often each value appeared. */
public final class GoodPairs {
    public int numIdenticalPairs(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Map<Integer, Integer> seen = new HashMap<>();
        int count = 0;
        for (int v : nums) {
            count += seen.getOrDefault(v, 0);
            seen.merge(v, 1, Integer::sum);
        }
        return count;
    }
}
```

## Complexity

Time O(n) expected for the map lookups. Space O(n) for the counts, and at most 100 distinct values under the official limits. The count is an `int`, since 100 values give at most 4950 pairs.

## What was tested

The native class returns 4, 6 and 0 on the three official examples. In `ZeroSumPracticeTest` it matches the main class and a double loop over every pair on 2000 random arrays of length 1 to 20 with values from 1 to 10, and 100 sevens give 4950. A separate harness compares the native class with its own pair loop on 30000 random cases (seed 1028) and printed `ok 30000 seed 1028`. The saved official data has no Java method template, so the method names are my own choice and the classes were not run against an online judge.

## Mistakes to avoid

Recording the value before counting it, which pairs every value with itself and adds n phantom pairs. Counting ordered pairs, which doubles the answer; the walk counts each pair once at its right end. Using a set, which loses how often a value appeared.

## A dry run on 1 2 3 1 1 3

Official example 1 answers 4. The walk adds the stored count of each value before recording it.

- `1`: not seen, adds 0. `2`: not seen, adds 0. `3`: not seen, adds 0.
- The second `1`: seen once, adds 1. That is the pair (0,3).
- The third `1`: seen twice, adds 2. Those are (0,4) and (3,4).
- The second `3`: seen once, adds 1. That is (2,5).

The total is 4. Example 2, `1 1 1 1`, adds 0, 1, 2 and 3, which is 6, and example 3 has no repeats and answers 0.

## Why each pair is counted once

Every good pair has a right end `j`, and at that right end the map holds every earlier value, so the stored count of `nums[j]` is the number of earlier positions that make a good pair with `j`. Summing over `j` counts each pair exactly once, and no other pair is ever added, because unequal values never share a count.

[Practice](../problem-sets/zero-sum-practice.md) | [Lesson](../notes/08-count-zero-sum-subarrays.md) | [Ledger](../worked-examples/zero-sum-ledger.md)
