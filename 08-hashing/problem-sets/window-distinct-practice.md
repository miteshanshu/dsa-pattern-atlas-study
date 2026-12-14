# Window distinct practice

[Hashing](../README.md) | [Repository root](../../README.md)

## Identify what k measures first

The source exercise asks for the number of different values in every fixed-width block. These problems reuse its state but change the objective. Start by saying whether k measures positions, index distance or distinct values. Choosing a familiar loop before settling that question is an easy way to solve the wrong problem.

![Diagram: Window distinct practice](../diagrams/window-distinct-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 subgraph A["Easy 219"]
 a["k is index distance<br/>query previous k positions"]
 end
 subgraph B["Medium 2461"]
 b["k is fixed width<br/>keep sum and frequencies"]
 end
 subgraph C["Hard 992"]
 c["k is distinct budget<br/>subtract at-most counts"]
 end
 A ~~~ B
 B ~~~ C
```

</details>

[Editable source](../diagrams/window-distinct-practice.mmd).

### Easy 219

[Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/). Keep previous k positions and query the incoming value before inserting it. Read the [distance-window solution](../solutions/nearby-duplicate-219.md).

### Medium 2461

[Maximum Sum of Distinct Subarrays With Length K](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/). Maintain fixed width, sum and positive frequencies. Accept a complete window only when its key count equals k. Read the [distinct-sum solution](../solutions/distinct-sum-2461.md).

### Hard 992

[Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/). Two variable at-most budgets count nested sets of ranges; their difference isolates exactly k. Read the [all-starts solution](../solutions/exact-distinct-992.md).

These titles, difficulties, current constraints and Java signatures were checked against official question records on 26 November 2026. Implementations and explanations are original, not copied editorials. Supporting practice does not mark another source row complete.

## Easy, a nearby equal pair

For 219, two distinct indices must have equal values and gap at most k. The inclusive boundary matters: a gap exactly k qualifies. k=0 permits no pair. Negative values are ordinary keys.

<details>
<summary>Hint 1</summary>

At an incoming index r, which previous indices can still form an allowed pair?

</details>

<details>
<summary>Hint 2</summary>

Keep positions from max(0,r-k) through r-1. The incoming position is not in this queried range yet.

</details>

<details>
<summary>Hint 3</summary>

Expire position r-k-1 when it exists, then query the incoming value, then insert it. Returning on the first match proves existence without storing a pair history.

</details>

## Medium, a fixed-width sum with no repeated value

For 2461, having a large sum is not enough. A complete window must have exactly k positions and k distinct keys. Because official values are positive, no qualifying window can have a negative sum. That is why the native judge method can return 0 for absence. The local general signed-array method instead returns OptionalLong.

<details>
<summary>Hint 1</summary>

What does key count tell you when the complete window has exactly k positions?

</details>

<details>
<summary>Hint 2</summary>

Retain the outgoing/incoming frequency updates and attach a running long sum to the same interval.

</details>

<details>
<summary>Hint 3</summary>

Only update best after warmup and after both endpoints are current. A window with k keys is all-distinct. A larger sum from a repeated-value window is not a candidate.

</details>

## Hard, all ranges with exactly k different values

For 992, width is not fixed. With `[1,2,1,2,3]` and k=2, valid ranges have several lengths. A single current window per right endpoint can represent several valid starts, so merely incrementing the answer once is insufficient.

<details>
<summary>Hint 1</summary>

Is exactly k easier to maintain than at most k while extending a right endpoint?

</details>

<details>
<summary>Hint 2</summary>

Every nonempty subarray counted by atMost(k) either has exactly k distinct values or belongs to atMost(k-1), with no overlap between those groups.

</details>

<details>
<summary>Hint 3</summary>

For each at-most pass, shrink while key count exceeds its limit. Once repaired, add right-left+1 valid starts. Subtract the two pass totals. Use long in a generic implementation.

</details>

## Exact task and checks

[CSES Sliding Window Distinct Values](https://www.cses.fi/problemset/task/3222/) asks for the exact fixed-window sequence. The current statement has n at most 200000, positive values up to 1000000000 and output of n-k+1 counts. No official Easy/Medium/Hard label is assigned here. The [main note](../notes/12-distinct-elements-in-window.md) and [core class](../src/main/java/atlas/hashing/WindowDistinct.java) solve that contract with a local API rather than claiming an online-judge submission.

After each solution, test a singleton, repeated outgoing value, same outgoing/incoming value, a boundary gap or width, and repeated method calls. For 2461, test a sum above int range. For 992, test many equal values so the count is quadratic even though execution is expected linear. The JUnit and standalone tests check the local implementations, not a claim of acceptance by a remote judge.
