# Solution: Subarray Sums Divisible by K (974)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution: Subarray Sums Divisible by K (974)](../diagrams/divisible-solution-974.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seed remainder 0 once"] --> B
 B["Fold prefix mod k"] --> C
 C["Add stored count of residue"] --> D
 D["Record one more sighting"] --> E
 E["Sum of counts is the answer"]
```

</details>

[Editable diagram](../diagrams/divisible-solution-974.mmd).

## Problem and contract

[Problem 974](https://leetcode.com/problems/subarray-sums-divisible-by-k/): given an integer array `nums` and an integer `k`, return the number of non-empty subarrays whose sum is divisible by `k`. Constraints from the saved official statement: `1 <= nums.length <= 3 * 10^4`, `-10^4 <= nums[i] <= 10^4`, `2 <= k <= 10^4`. Official examples: `nums = [4,5,0,-2,-3,1], k = 5` gives 7, and `nums = [5], k = 9` gives 0.

## Approach

The row's own walk. A run is divisible by `k` exactly when its two boundaries carry the same prefix remainder, so the map counts how often each least non-negative residue appeared. Seed remainder 0 once, fold the prefix with `((x % k) + k) % k`, count the stored value, then record. The count comes before the record so no boundary pairs with itself.

## Native code

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: count the runs whose sum divides k by keeping how often each prefix residue appeared. */
public final class SubarraySumsDivisible {
    public int subarraysDivByK(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        Map<Long, Long> seen = new HashMap<>();
        seen.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix = ((prefix + nums[i]) % k + k) % k;
            count += seen.getOrDefault(prefix, 0L);
            seen.merge(prefix, 1L, Long::sum);
        }
        return (int) count;
    }
}
```

## Complexity

O(n) expected time, O(k) space.

## What was tested

The official examples above. Against a loop over every run on 2000 random arrays with values from -10 to 10 and divisors from 2 to 9, against the main class of the row on the same arrays, and on 30,000 independently checked cases from a separate harness. A 30,000-value patterned array runs against the main class.

## Mistakes to avoid

- Skipping the residue fold: with negative values, `-3 % 5` is -3 in Java and the map splits boundaries that agree modulo 5.
- Seeding nothing: a divisible run that starts at the first value needs remainder 0 seen once.
- Recording before counting: the boundary would match itself.

## A dry run on 4 5 0 -2 -3 1, k = 5

Residues walk `4 4 4 2 4 0` against the seed `{0:1}`. The counts are 0, 1, 2, 0, 3, 1 and total 7, matching the official explanation. The full table is in the [ledger](../worked-examples/divisible-ledger.md).

## Why each run is counted once

Every divisible run has exactly one end, and at that end its opening boundary is an earlier equal residue already in the map. The [proof page](../explanations/divisible-proof.md) carries the invariant.
