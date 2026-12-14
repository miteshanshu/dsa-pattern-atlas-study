# Shortest signed subarray: keep nondominated prefix starts

[Chapter](../README.md) | [Repository](../../README.md)

[Official 862 task](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/), Hard. Current full statement, every example, constraints and Java starter verified.

## Derive the implementation

Negative values can make sum decrease on expansion or increase on removal. The plain shortest window misses [3] on [1,-1,3], target 3. Use prefix boundaries instead: [s,e) is sufficient exactly when prefix[e]-prefix[s]>=k.

Keep candidate boundaries in increasing original index order and strictly increasing prefix-sum order. At a new end, repeatedly check the front. If sufficient, record its length and remove that start: every later end gives a longer interval for it. If the front is insufficient, all later candidate prefix sums are larger and therefore also insufficient at this end.

Then remove backs whose prefix sum is at least the current prefix. The current boundary is later and has no larger prefix sum, so every future interval from it is no longer and has no smaller sum. It dominates the removed earlier start. Equal prefix sums must also remove the earlier one because the later boundary is shorter for any future end. Append the current boundary only after checking candidates, preserving nonempty answers.

Each boundary enters once and leaves at most once, from one side. Prefix construction plus deque work is O(n), with O(n) prefixes and deque storage. Use long: the official n and value bounds permit sums near ten billion in magnitude. Deque operations are amortized constant time. This is not the same O(1)-space live window as 209.

All current examples are [1], k = 1, answer 1; [1, 2], k = 4, answer -1; and [2, -1, 2], k = 3, answer 3. For [1,-1,3],k 3, prefix boundary 2 dominates boundary 0 at equal prefix zero; the final end then finds length 1. For [-4,6,8],k 13, the correct answer is 2, while the plain positive window never reaches target from its initial start.

A direct independent baseline enumerates interval lengths and recomputes each sum. Tests cover both deletion reasons, equal prefixes, no answer, singletons, input ownership and large official-domain totals. The native class trusts the exact official domain. No online verdict is claimed. This solution is contrast practice for 10.07, not completion of a later shortest-signed occurrence.

## Complete native Java

This class has no repository dependency. Its packaged adapter changes only package and class name for tests.

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int shortestSubarray(int[] nums, int k) {
        long[] prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) prefix[i + 1] = prefix[i] + nums[i];
        Deque<Integer> starts = new ArrayDeque<>();
        int best = Integer.MAX_VALUE;
        for (int end = 0; end < prefix.length; end++) {
            while (!starts.isEmpty() && prefix[end] - prefix[starts.peekFirst()] >= k) {
                best = Math.min(best, end - starts.removeFirst());
            }
            while (!starts.isEmpty() && prefix[starts.peekLast()] >= prefix[end]) {
                starts.removeLast();
            }
            starts.addLast(end);
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
```

Run the chapter tests for verified official examples and independent direct-interval checks. Local tests do not claim an online submission or personal solve history. [Return to the hints](../problem-sets/variable-window-practice.md).

## Visual explanation

![Diagram: Shortest signed subarray: keep nondominated prefix starts](../diagrams/variable-signed-shortest-862.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["New prefix boundary e"] --> B["Front sufficient? Record length and finish that start"]
 B --> C["Back prefix no smaller? New later start dominates it"]
 C --> D["Append e after queries to keep answers nonempty"]
 D --> E["Candidate prefix sums stay strictly increasing"]
 E --> F["Each boundary enters once and leaves at most once"]
```

</details>

[Editable diagram source](../diagrams/variable-signed-shortest-862.mmd).
