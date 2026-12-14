# 239 Sliding Window Maximum: prove back removal

[Chapter](../README.md) | [Repository](../../README.md)

## Verified official contract

[LeetCode 239](https://leetcode.com/problems/sliding-window-maximum/) is Hard. Return one maximum for every complete contiguous window of size k. Current constraints are 1 <= k <= n <= 100,000 and -10000 <= nums[i] <= 10000. The Java method is maxSlidingWindow(int[] nums, int k). Native code relies on valid judge inputs; the general first-negative core's missing-window policy is not silently added to this contract.

A direct scan takes O((n - k + 1) * k) time and constant working variables plus output. A generic heap can retain stale entries lazily, but without extra deletion machinery its stored entries may grow with n rather than k. For this query, stronger value dominance gives a linear deque method.

## Two independent reasons to remove

First expire front indices <= right - k. They no longer belong to the current window. Then remove back indices whose values are <= nums [right]. The new item is at least as large and expires later, so no future maximum needs those older smaller-or-equal candidates. Append right. Once the first window is complete, front holds its maximum.

Indices increase from front to back, and retained values strictly decrease because equal older values are removed. The largest retained value is at the front. Every discarded active candidate has a retained or later replacement at least as large, so discarding does not lose the true maximum. Repeating that argument through replacement chains preserves a maximum until it expires.

This dominance proof does not apply to first negative. An earlier -2 is still the correct earliest negative even if a later -9 arrives. The [comparison guide](../comparisons/negative-position-rank-and-extremum.md) is part of this solution, not an optional naming distinction.

## Complete native Java

```java
import java.util.ArrayDeque;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] result = new int[nums.length - k + 1];
        ArrayDeque<Integer> pending = new ArrayDeque<>();
        for (int right = 0; right < nums.length; right++) {
            while (!pending.isEmpty() && pending.peekFirst() <= right - k) pending.removeFirst();
            while (!pending.isEmpty() && nums[pending.peekLast()] <= nums[right]) pending.removeLast();
            pending.addLast(right);
            if (right >= k - 1) result[right - k + 1] = nums[pending.peekFirst()];
        }
        return result;
    }
}
```

The [packaged adapter](../src/main/java/atlas/window/adapters/p239/WindowMaximum239.java) is the same source apart from package and class name. Full imports and signature compile independently with Java 17. No repository helpers are required by the native file.

## Follow the official example

For [1, 3, -1, -3, 5, 3, 6, 7], k = 3, index 1 value 3 removes index 0 value 1 from the back. At right 2, the queue is [1, 2], so the first output is 3. At right 3, queue [1, 2, 3] still answers 3. When 5 arrives at index 4, index 1 expires and indices 3 and 2 are dominated, leaving [4] and answer 5.

Index 5 value 3 stays behind index 4 value 5, so the next answer is 5. Index 6 value 6 removes the older candidates and answers 6. Index 7 value 7 replaces 6 and answers 7. Final output is [3, 3, 5, 5, 6, 7]. The single-item official example [1], k = 1 returns [1]. All-negative inputs still return a real negative maximum, never an initial zero.

## Complexity and boundary checks

Every index enters once and is removed at most once, from either end. Although the inner loops can remove multiple positions on one arrival, their total work is O(n). With ArrayDeque, total time is O(n) amortized. At most k active indices are retained, giving O(k) working storage plus O(n - k + 1) output.

k = 1 expires the previous item and answers the incoming item. Decreasing inputs retain k candidates until expiry; increasing inputs repeatedly clear the back. Equal values may retain only the newer occurrence because it outlives the older one and the native output asks only for values. If an extension required the earliest index among equal maxima, the <= tie rule would need reconsidering. Do not transfer a value-only tie decision into an index-witness API silently.

The [tests](../src/test/java/atlas/window/FirstNegativePracticeTest.java) check official examples and independent per-window maxima. The standalone native program passes 30,000 local cases, including signed-int stress outside the official magnitude restriction; that stress is not a broadened judge contract. Later Atlas 10.15 remains unfinished despite this complete contrast implementation. No online submission or personal solve claim is made.

## Visual explanation

![Diagram: 239 Sliding Window Maximum: prove back removal](../diagrams/window-maximum-239.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Current maximum candidates: 3, -1, -3"] --> B["Incoming value 5"]
 B --> C["Older 3 expires by index"]
 C --> D["Back values -3 and -1 are dominated by 5"]
 D --> E["Keep newer 5: at least as large, later expiry"]
 E --> F["This deletion is invalid for earliest-negative order"]
```

</details>
