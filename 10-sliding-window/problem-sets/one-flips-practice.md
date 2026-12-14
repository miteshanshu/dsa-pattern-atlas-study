# One-flip-model practice, hints before solutions

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Keep the same progression

[Easy 485 Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/) is the zero-budget special case. Find a longest uninterrupted run without modifying anything. It practises current streak versus historical best.

<details><summary>485 hint 1</summary>

Which value makes every range crossing it invalid when there is no budget?

</details>
<details><summary>485 hint 2</summary>

A zero ends the current run, but it does not erase an earlier longer run.

</details>
<details><summary>485 hint 3</summary>

Increase run on one, reset it on zero and update a separate best. Then read the [separate solution](../solutions/one-flips-run-485.md).

</details>

[Medium 1004 Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/) allows at most k independent zero flips. It is the direct source practice. The new native uses zero-position jumps, while the reusable core also provides scalar repair and prefix/zero-block comparisons. Earlier 10.07 practice stays unchanged.

<details><summary>1004 hint 1</summary>

How many operations are necessary and sufficient for one fixed range?

</details>
<details><summary>1004 hint 2</summary>

When a new zero becomes the first excess zero, which oldest zero must be excluded?

</details>
<details><summary>1004 hint 3</summary>

Queue zero positions and move left just after the oldest excess zero. Each zero enters and leaves at most once. Read the [separate solution](../solutions/one-flips-budget-1004.md).

</details>

[Hard 995 Minimum Number of K Consecutive Bit Flips](https://leetcode.com/problems/minimum-number-of-k-consecutive-bit-flips/) changes one operation to a block toggle of width k. It practises rejecting the source's independent-cost model and replacing it with parity expiration and forced greedy choices.

<details><summary>995 hint 1</summary>

After all positions before i are fixed, can a new operation start before i without undoing that prefix?

</details>
<details><summary>995 hint 2</summary>

If the effective bit at i is zero, a width-k toggle starting at i is forced. What if it does not fit?

</details>
<details><summary>995 hint 3</summary>

Track whether active earlier flips have odd parity and schedule the new flip's expiration at i+k. Then read the [separate solution](../solutions/one-flips-parity-995.md).

</details>

Full official statements, examples, bounds and Java signatures were read. Solutions are original and locally tested. No online accepted verdict or personal solve history is claimed. Practice contrasts do not complete later source rows.

## Visual reasoning

![Diagram: One-flip-model practice, hints before solutions](../diagrams/flips-practice-route.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["485: no repair budget"] --> B["Streak resets at zero"]
B --> C["1004: at most k independent zero repairs"]
C --> D["Count or queue the forbidden zeros"]
D --> E["995: operation changes to width-k toggles"]
E --> F["Reject zero-budget model; use forced parity repair"]
```

</details>

The [editable diagram](../diagrams/flips-practice-route.mmd) and [SVG export](../diagrams/flips-practice-route.svg) keep this argument separate from the other guides.
