# Practice the removal argument before the code

[Chapter](../README.md) | [Repository](../../README.md)

Use these hints in order, without opening the solutions first. The first two tasks use different directions of expand-shrink. The Hard contrast permits signed values and therefore needs a new invariant. No unrelated Easy task fills a difficulty slot.

## Medium 209: Minimum Size Subarray Sum

[Current official task](https://leetcode.com/problems/minimum-size-subarray-sum/) promises positive values and positive target. Return minimum nonempty length, or 0 if absent. All three examples and current Java starter were verified. The reusable core permits zero values as a documented extension, but the native program follows the official promise.

<details><summary>Hint 1: choose the proof unit</summary>

Fix one original start. What is the earliest end where it becomes sufficient? Can any later end improve that start's length?

</details>
<details><summary>Hint 2: measure before removing</summary>

While the sum reaches target, record the interval and remove its first value. If the sum drops below target, every suffix has no greater sum, so expansion is needed. Do not record only after the loop.

</details>

[Separate original 209 solution](../solutions/variable-minimum-sum-209.md).

## Medium 1004: Max Consecutive Ones III

[Current official task](https://leetcode.com/problems/max-consecutive-ones-iii/) gives a binary array and at most k flips of zero to one. It asks only the maximum resulting run length, not positions to mutate or exactly k flips. Both examples, bounds and current Java starter were verified.

<details><summary>Hint 3: charge the right resource</summary>

Each zero costs one flip; a one costs nothing. A range is feasible when its zero count is at most k. The sum of the binary values measures ones, not this cost.

</details>
<details><summary>Hint 4: restore fully</summary>

Remove left positions until the zero budget is restored. Some removals are ones and reduce no cost. Explain why appending future values cannot rescue an over-budget start, then record the feasible width.

</details>

[Separate original 1004 solution](../solutions/variable-zero-budget-1004.md).

## Hard 862: Shortest Subarray with Sum at Least K

[Current official task](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) permits negative values and returns -1 when absent. Its three examples, full constraints and current Java starter were verified. The plain positive-sum window is not a complete solution.

<details><summary>Hint 5: turn intervals into two boundaries</summary>

Use prefix[e]-prefix[s]>=k. If b is later than a and prefix[b]<=prefix[a], compare both possible intervals ending at any future e. Which start is permanently unnecessary?

</details>
<details><summary>Hint 6: distinguish two deque deletions</summary>

Remove fulfilled starts from the front after recording. Remove dominated prefixes from the back before appending the new boundary. Prove both deletions separately. The deque is not a queue of the live original window's values.

</details>

[Separate original 862 solution](../solutions/variable-signed-shortest-862.md).

## Check the scope and the costs

All native programs have independent packaged adapters and tests against direct interval oracles. Local execution is not an online verdict or personal solve history. The source ledger will preserve the verified contracts when this row is registered. Minimum-size sum and other later source occurrences remain separate. Revisit the [comparison](../comparisons/variable-window-direction-and-signed.md) until every deletion has a reason.

## Visual explanation

![Diagram: Practice the removal argument before the code](../diagrams/variable-window-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["209: positive sum; shortest sufficient range"] --> B["Record, then remove while sufficient"]
 B --> C["1004: zero costs; longest within budget"]
 C --> D["Restore feasibility, then record"]
 D --> E["862: signed sums break one-window proof"]
 E --> F["Prove fulfilled fronts and dominated backs separately"]
```

</details>

[Editable diagram source](../diagrams/variable-window-practice.mmd).
