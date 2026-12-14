# 862: keep only useful signed prefix starts

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Verified signed model

[Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) is Hard. Return shortest nonempty length or-1. Official n is through 100000, values range -100000 through 100000, and positive k is through 10^9. Full examples [1], k 1 -> 1; [1, 2], k 4 returns -1; [2,-1, 2], k 3 returns 3 and the Java starter were read.

The O(n squared) running-sum baseline remains correct with negatives. The ordinary sufficient-only shrink does not. On [1,-3, 4], k 4, it never reaches the target although [4] qualifies. Prefix sums turn [start, end) into prefix[end]-prefix[start], but those prefixes are not sorted.

## Two independent safe removals

Keep a deque of earlier starts with increasing indices and strictly increasing prefix totals. For the current end, if its difference from the front reaches k, record that length and retire the front. A later end would only make that same start longer. Repeat until the front fails. Every later deque prefix is larger, so it fails too.

Next, remove back starts whose prefix is >= the current prefix. The current index is later with no larger prefix, so every future end gets an equal-or-larger sum and shorter length from it. Those starts are dominated. Append the current index only after using earlier starts, preserving nonempty pairs.

## Original native Java 17

```java
class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
        int[] deque = new int[n + 1];
        int head = 0, tail = 0, best = -1;
        for (int end = 0; end <= n; end++) {
            while (head < tail && prefix[end] - prefix[deque[head]] >= k) {
                int length = end - deque[head++];
                if (best < 0 || length < best) best = length;
            }
            while (head < tail && prefix[deque[tail - 1]] >= prefix[end]) tail--;
            deque[tail++] = end;
        }
        return best;
    }
}
```

## Walk and bound the work

For [84,-37, 32, 40, 95], k 167, prefixes are [0, 84, 47, 79, 119, 214]. At end 2, prefix 47 dominates 84, so index 1 leaves the back. At end 5, prefix 214 reaches both start 0 and start 2. They produce lengths 5 and 3. The next front prefix 79 gives 135 and fails. Best 3 comes from [32, 40, 95].

Each prefix index enters once and leaves once at most. Total time is O(n), though one end can pop many starts. Prefix and primitive index arrays use O(n) auxiliary space. The array deque has capacity n+1; tail never exceeds the number of pushes, even when head advances. Long is required because official positive totals can reach 10^10. No input mutation occurs.

Independent all-range enumeration checks signed random cases. Official examples and a 100000-item bound pass locally. This is a signed contrast within the current occurrence, not completion of later monotonic-deque rows. No online verdict is claimed.

[Practice route](../problem-sets/target-sum-practice.md) | [Source lesson](../notes/12-smallest-subarray-with-sum-target.md)

## Visual explanation

![Diagram: 862: keep only useful signed prefix starts](../diagrams/target-signed-shortest-862.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build signed long prefixes"] --> B
 B["Front sufficient: record then retire"] --> C
 C["Front failure means larger prefixes fail too"] --> D
 D["Back prefix at least current: dominated"] --> E
 E["Append current index for future ends"] --> F
 F["Each index enters and leaves at most once"]
```

</details>

[Diagram source](../diagrams/target-signed-shortest-862.mmd) | [Sliding Window](../README.md)
