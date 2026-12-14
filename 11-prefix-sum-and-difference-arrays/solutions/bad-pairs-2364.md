# Solution: Count Number of Bad Pairs (2364)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2364: you are given a 0-indexed integer array `nums`. A pair of indices `(i, j)` is a bad pair if `i < j` and `j - i != nums[j] - nums[i]`. Return the total number of bad pairs in `nums`. Official limits: `1 <= nums.length <= 10^5` and `1 <= nums[i] <= 10^9`. Examples: `[4,1,3,3]` answers 5 and `[1,2,3,4,5]` answers 0.

![Diagram: Solution: Count Number of Bad Pairs (2364)](../diagrams/zero-sum-solution-2364.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Key: value minus index"] --> B
 B["Equal keys make a good pair"] --> C
 C["Count good pairs in a map"] --> D
 D["Bad pairs: all pairs minus good"]
```

</details>

[Editable diagram](../diagrams/zero-sum-solution-2364.mmd).

## Approach

Rewrite the good-pair condition by moving each index to the other side: `j - i = nums[j] - nums[i]` exactly when `nums[i] - i = nums[j] - j`. So a pair is good exactly when the derived key `nums[i] - i` matches, and equal keys are what a frequency map counts. Walk left to right, add the stored count of the current key to the good count, and record the key. The bad pairs are the rest: all `n * (n - 1) / 2` pairs minus the good ones. This is the counting shape of the lesson with a derived key in place of the prefix, and the lesson page says so.

## Native code

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: a good pair keeps nums[i] - i equal, so count good pairs with a frequency map and subtract from all pairs. */
public final class BadPairsCounter {
    public long countBadPairs(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Map<Long, Long> seen = new HashMap<>();
        long good = 0;
        for (int i = 0; i < nums.length; i++) {
            long key = (long) nums[i] - i;
            good += seen.getOrDefault(key, 0L);
            seen.merge(key, 1L, Long::sum);
        }
        long n = nums.length;
        return n * (n - 1) / 2 - good;
    }
}
```

## Complexity

Time O(n) expected. Space O(n) for the key counts. The total number of pairs passes the `int` range at the official limit, so the good count, the keys and the answer are `long`.

## What was tested

The native class returns 5 and 0 on the two official examples. In `ZeroSumPracticeTest` it matches the main class and a double loop over every pair on 2000 random arrays of length 1 to 12 with values from 1 to 30, and an ascending array of 100000 values, where every key is 1, answers 0. The main class is also checked on two values of 10^9, whose keys differ and give 1 bad pair. A separate harness compares the native class with its own pair loop on 30000 random cases (seed 1028) and printed `ok 30000 seed 1028`. The saved official data has no Java method template, so the method names are my own choice and the classes were not run against an online judge.

## Mistakes to avoid

Trying to count bad pairs directly with a map. The map counts equal keys, and equal keys are the good pairs; the bad pairs come from subtracting. Putting `j - i` and `nums[j] - nums[i]` into a map without the rewrite, which mixes two quantities that never match. Keeping the total in an `int`, which overflows at the official limit.

## A dry run on 4 1 3 3

Official example 1 answers 5. The keys `nums[i] - i` are `4`, `0`, `1`, `0`.

- Position 0: key 4, not seen, adds 0 good. Position 1: key 0, not seen, adds 0.
- Position 2: key 1, not seen, adds 0. Position 3: key 0, seen once, adds 1 good pair.

All pairs number `4 * 3 / 2 = 6`, and the bad pairs are `6 - 1 = 5`. Example 2, `1 2 3 4 5`, has every key equal to 1, so all 10 pairs are good and the answer is 0.

## Why the rewrite is the whole problem

The bad-pair condition compares `j - i` with `nums[j] - nums[i]`, and the two sides mix both positions. Moving each index across gives `nums[i] - i = nums[j] - j`, where each side depends on one position only. Equality of a per-position key is exactly what a frequency map counts, so the good pairs fall out in one pass, and subtracting from all pairs gives the bad ones. No window or two-sided search can see this, because a bad pair has nothing to do with neighbouring positions.

[Practice](../problem-sets/zero-sum-practice.md) | [Lesson](../notes/08-count-zero-sum-subarrays.md) | [Ledger](../worked-examples/zero-sum-ledger.md)
