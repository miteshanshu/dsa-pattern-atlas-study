# Solution: Count the Number of Good Subarrays (2537)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2537: a subarray is good when it has at least `k` pairs of indices `(i, j)` with `i < j` and `arr[i] == arr[j]`. Return the number of good subarrays. Official limits: `1 <= nums.length <= 10^5` and `1 <= nums[i], k <= 10^9`.

![Diagram: Solution: Count the Number of Good Subarrays (2537)](../diagrams/at-most-solution-2537.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add right: pairs grow by its old count"] --> B
 B["Pairs at least k? Drop left"] --> C
 C["Each drop adds n minus right"] --> D
 D["Pairs shrink by the new count"]
```

</details>

[Editable diagram](../diagrams/at-most-solution-2537.mmd).

## Approach

This is the same mirror form as the complete-subarray problem, with a different count. Keep a frequency map and the number of equal pairs inside `[left, right]`. Adding a value that already appears `f` times adds `f` new pairs. Removing a value that appears `g + 1` times removes `g` pairs. After adding `right`, while the pairs are at least `k`, the window `[left, right]` is good, and so is every longer window that starts at `left`, since more elements never remove a pair. So each removal first adds `n - right` to the total, then updates the map and the pair count.

## Native code

```java
import java.util.HashMap;
import java.util.Map;

/** Standalone solution: count subarrays that hold at least k equal-value index pairs. */
public final class GoodSubarraysWindow {
    public long countGood(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        long pairs = 0, total = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            int f = freq.merge(nums[right], 1, Integer::sum);
            pairs += f - 1;
            while (pairs >= k) {
                int g = freq.merge(nums[left++], -1, Integer::sum);
                pairs -= g;
                total += nums.length - right;
            }
        }
        return total;
    }
}
```

## Complexity

Time O(n) expected with a hash map, since `left` and `right` only move forward and each map update is constant on average. Space O(n) for the map. The pair count can reach about 5 billion for 100000 equal values, so it is a `long`. The total can also reach about 5 billion, so it is a `long` too.

## What was tested

The native class returns 1 and 4 on the two official examples. It matches a direct pair count on 2000 random arrays of length 1 to 14 with values 1 to 4 and `k` from 1 to 12, in `AtMostOddPracticeTest`. A test with 100000 equal values and `k = 1` checks the total `n(n-1)/2` and that this pair count is above the `int` range. The separate harness (seed 1017, 30000 cases) also uses `k` up to 10^9, and printed `ok 30000 seed 1017`.

## Mistakes to avoid

Using an `int` for the pair count. Adding the new frequency instead of the old one when a value joins. Removing the wrong amount: when a value leaves, the pairs lost equal its frequency after the decrement. Counting only the shortest good window. Forgetting that `k` can be larger than any possible pair count, in which case the answer is 0.

## A dry run on 3 1 4 3 2 2 4 with k = 2

Official example 2 answers 4. The array has `n = 7`.

- **right 0 to 2.** Values 3, 1, 4. No repeats. Pairs 0.
- **right 3, value 3.** It already appears once, so pairs become 1. Below 2.
- **right 4, value 2.** Pairs stay 1.
- **right 5, value 2.** It already appears once, so pairs become 2. The window `[0, 5]` is good. Remove index 0, a 3, which now has one copy left, so pairs drop by 1 and become 1. That removal adds `7 - 5 = 2`. Left is 1. Total 2.
- **right 6, value 4.** It already appears once, so pairs become 2. The window `[1, 6]` is good. Remove index 1, a 1, which has no other copy, so pairs stay 2. That adds `7 - 6 = 1`. Total 3. The window `[2, 6]` is still good. Remove index 2, a 4, which has one copy left, so pairs become 1. That adds 1. Total 4. Left is 3.

The four good subarrays match the official list.

## Why the pair count updates this way

Pairs inside a window are the sum over values of `c choose 2`, where `c` is how many times the value appears. Going from `c - 1` copies to `c` copies adds `c - 1` pairs, which is the old frequency. Going from `c` back to `c - 1` removes `c - 1` pairs, which is the new frequency. Both updates cost one map lookup. With 5 equal values and `k = 10`, the pair count reaches 10 only when the window is the whole array, and the total is 1.
