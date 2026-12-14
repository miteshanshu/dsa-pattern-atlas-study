# Solution: Make Sum Divisible by P (1590)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution: Make Sum Divisible by P (1590)](../diagrams/divisible-solution-1590.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["need = total mod p"] --> B
 B["need 0 means answer 0"] --> C
 C["Fold prefix, want prefix - need"] --> D
 D["Latest position gives shortest run"] --> E
 E["Best n means -1"]
```

</details>

[Editable diagram](../diagrams/divisible-solution-1590.mmd).

## Problem and contract

[Problem 1590](https://leetcode.com/problems/make-sum-divisible-by-p/): given an array of positive integers `nums` and an integer `p`, remove the smallest subarray, possibly empty, so the sum of what remains is divisible by `p`; removing the whole array is not allowed. Return the length removed, or -1 if impossible. Constraints from the saved official statement: `1 <= nums.length <= 10^5`, `1 <= nums[i] <= 10^9`, `1 <= p <= 10^9`. Official examples: `[3,1,4,2], p = 6` gives 1, `[6,3,5,2], p = 9` gives 2, and `[1,2,3], p = 3` gives 0.

## Approach

Removing a run leaves `total - run`, which is divisible by `p` exactly when the run's remainder equals the total's remainder `need`. If `need` is 0 the answer is 0 with no walk. Otherwise walk the folded prefix and at each step look for an earlier boundary with remainder `(prefix - need + p) % p`; the run between has exactly the remainder to remove. The map keeps the latest position of each remainder, because the latest start gives the shortest run. A best length equal to the whole array is not allowed and means -1.

## Native code

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: the shortest run to remove has sum equal to the total modulo p, found with prefix residues. */
public final class MinRemoval {
    public int minSubarray(int[] nums, int p) {
        Objects.requireNonNull(nums, "nums");
        long total = 0;
        for (int v : nums) total += v;
        int need = (int) (((total % p) + p) % p);
        if (need == 0) return 0;
        Map<Long, Integer> last = new HashMap<>();
        last.put(0L, -1);
        long prefix = 0;
        int best = nums.length;
        for (int i = 0; i < nums.length; i++) {
            prefix = ((prefix + nums[i]) % p + p) % p;
            Integer earlier = last.get(((prefix - need) % p + p) % p);
            if (earlier != null) best = Math.min(best, i - earlier);
            last.put(prefix, i);
        }
        return best == nums.length ? -1 : best;
    }
}
```

## Complexity

O(n) expected time, O(min(n, p)) space.

## What was tested

The official examples above. Against a loop over every run on 2000 random arrays with values from 1 to 9 and divisors from 1 to 9, against the main class of the row on the same arrays, and on 30,000 independently checked cases from a separate harness. A 100,000-value array of 10^9 with `p = 10^9` sums to a multiple of `p` and answers 0, and `[1]` with `p = 2` answers -1.

## Mistakes to avoid

- Keeping the earliest position when the shortest run is wanted: that finds the longest run instead.
- Forgetting the whole-array rule: a best length of n must become -1.
- Walking with an `int` total: 10^5 values of 10^9 reach 10^14.

## A dry run on 6 3 5 2, p = 9

The total is 16, so `need = 7`. Folded residues walk `6 0 5 7` against the seed `{0:-1}`. At index 2 the wanted remainder is `(5 - 7 + 9) % 9 = 7`, not yet seen. At index 3 the wanted remainder is `(7 - 7 + 9) % 9 = 0`, seen at index 1, so the run `5 2` of length `3 - 1 = 2` is the answer: removing it leaves `6 3` with sum 9.

## Why the latest position decides

For a fixed end, every earlier boundary with the wanted remainder closes a run with the right remainder, and the latest of them gives the shortest. Taking the best over all ends gives the shortest run overall, and -1 when only the whole array would do.
