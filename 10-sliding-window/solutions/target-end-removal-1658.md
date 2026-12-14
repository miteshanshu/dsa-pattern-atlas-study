# 1658: retain the longest exact-sum middle

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Verified model

[Minimum Operations to Reduce X to Zero](https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/) is Medium. Each operation removes the current leftmost or rightmost value and subtracts it fromx. The official array andx are positive, with n through 100000, values through 10000 andx through 10^9. Return fewest operations or-1. All three full examples and the exact Java starter were checked.

## Derive the complement

Any sequence of end removals removes one original prefix and one original suffix without overlap. The remaining values form one middle. If total is the original sum, removed sumx means retained sum total-x. Conversely, any middle with that exact sum can be retained by deleting its outside prefix and suffix. Removed count is n-middleLength, so minimizing it maximizes retained length.

For [1, 1, 4, 2, 3], x 5, total 11 and keep 6, retain [1, 1, 4] of length 3, remove 2. For [5, 6, 7, 8, 9], x 4, no permitted removed combination equals 4. For [3, 2, 20, 1, 1, 3], x 10, the longest retained exact middle is [20], so remove 5.

If keep<0, even deleting everything cannot remove x. If keep==0, strictly positive values imply only an empty middle, so alln removals are needed. That shortcut would need revision if zeros were allowed.

## Original native Java 17

```java
class Solution {
    public int minOperations(int[] nums, int x) {
        long total = 0;
        for (int value : nums) total += value;
        long keep = total - x;
        if (keep < 0) return -1;
        // Official values are strictly positive, so only an empty middle sums to zero.
        if (keep == 0) return nums.length;
        int left = 0, longest = -1;
        long sum = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > keep) sum -= nums[left++];
            if (sum == keep) longest = Math.max(longest, right - left + 1);
        }
        return longest < 0 ? -1 : nums.length - longest;
    }
}
```

## Why the exact window works

For positive keep, add right and remove left while sum>keep. Any discarded start was already too large and future positive extensions cannot repair it. When sum==keep, record the maximum retained length. If sum<keep, removing more positive values cannot reach keep. This is a longest-exact problem, not the shortest-sufficient loop from 209.

Both pointers advance at most n, so time is O(n) and auxiliary space O(1). Long total and sum avoid coupling implementation safety to small test values. No input mutation occurs. Direct independent enumeration of all nonoverlapping prefix/suffix removals checks the reduction rather than reusing a longest-window oracle. Local examples and the maximum official-size all-removed case pass. No online verdict is claimed.

[Practice route](../problem-sets/target-sum-practice.md) | [Source lesson](../notes/12-smallest-subarray-with-sum-target.md)

## Visual explanation

![Diagram: 1658: retain the longest exact-sum middle](../diagrams/target-end-removal-1658.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Remove prefix and suffix"] --> B
 B["Remaining middle sum is total minus x"] --> C
 C["Fewest removals means longest middle"] --> D
 D["Handle negative keep and zero keep"] --> E
 E["Shrink while retained sum is too high"] --> F
 F["On exact equality maximize retained length"]
```

</details>

[Diagram source](../diagrams/target-end-removal-1658.mmd) | [Sliding Window](../README.md)
