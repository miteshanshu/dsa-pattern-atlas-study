# Three objectives, three movement certificates

[Main note](../notes/10-container-with-most-water.md) | [Chapter](../README.md) | [Repository](../../README.md)

These current official references practise selection, not a difficulty ladder for one identical algorithm. The separate linked solutions are existing original repository work and remain unchanged. Later source rows are not marked complete by these exercises.

## Easy 121: Best Time to Buy and Sell Stock

[Official problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | [Separate original solution](../../problem-sets/stock-trading-contracts.md)

One buy must precede one sell. Profit is a difference, not height times width. Use prefix-minimum tracking. Current official constraints permit 1 through 100000 nonnegative prices up to 10000. Examples return 5 and 0.

<details><summary>Hint 1: name the pair score</summary>

Write prices[sell]-prices[buy], then keep buy strictly earlier. Do not multiply by elapsed days.

</details>
<details><summary>Hint 2: summarize the earlier choices</summary>

For one fixed selling day, the cheapest earlier price gives the best profit. Keep that minimum as you scan.

</details>
<details><summary>Hint 3: keep zero as the no-trade option</summary>

Compare the current profit with best, then update the earlier-price summary. A decreasing array should not force a loss. Explain this separately from container dominance.

</details>

## Visual certificate

![Diagram: container-practice-contracts](../diagrams/container-practice-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Easy121: earlier buy, later sell"] --> B["Prefix minimum, no width factor"]
 B ~~~ C["Medium11: one largest rectangle"]
 C --> D["Retire bounded endpoint families"]
 D ~~~ E["Hard42: sum above terrain bars"]
 E --> F["Finalize by boundary maxima"]
```

</details>

[Editable source](../diagrams/container-practice-contracts.mmd).

## Medium 11: Container With Most Water

[Official problem](https://leetcode.com/problems/container-with-most-water/) | [Separate original solution and native class](../solutions/container-11.md)

Choose two vertical lines, no slant. Their unit-index distance multiplies their shorter height. Current official constraints are 2 through 100000 heights, each 0 through 10000. The Java int return is safe within that domain. The new checked core uses long and explicit library extensions instead.

<details><summary>Hint 1: begin with every pair</summary>

The complete quadratic baseline gives both a correct answer and an oracle. What family shares the shorter endpoint of the widest surviving pair?

</details>
<details><summary>Hint 2: bound all nearer partners</summary>

Their width is smaller and their usable height cannot exceed the retained short wall. Record the current candidate before discarding that wall.

</details>
<details><summary>Hint 3: state the global invariant</summary>

Every excluded pair is bounded by best. Retiring a certified family preserves that statement. At exhaustion no pair remains. Best is not necessarily the final current score. Equal and zero heights need non-strict inequalities.

</details>

## Hard 42: Trapping Rain Water

[Official problem](https://leetcode.com/problems/trapping-rain-water/) | [Separate original solution](../solutions/rain-42.md)

Sum water above unit-width terrain bars. Current official constraints are 1 through 20000 heights, each 0 through 100000. The two examples return 6 and 9. Prefix/suffix maxima and the running-boundary two-pointer proof address column contributions, not a largest pair rectangle.

<details><summary>Hint 1: use a distinguishing input</summary>

For [3,0,3], calculate container area 6 and rainwater 3. What is being added in the rainwater answer?

</details>
<details><summary>Hint 2: bound one column</summary>

A column's water depends on a boundary on both sides and its own height. A shorter endpoint's rectangle cap is not that per-column formula.

</details>
<details><summary>Hint 3: prove finalization, not pair retirement</summary>

Use known left/right boundary maxima to justify which side can be finalized. Read the separate solution before claiming the pair-family invariant proves this different algorithm.

</details>

## After the exercises

Explain which input property makes each move safe. Test the published examples and small independent oracles. Do not claim online acceptance from local tests. The [contract comparison](../comparisons/container-score-contracts.md) and [tie ledger](../worked-examples/container-ties-and-coordinates.md) prepare the follow-up questions about witnesses, zeros and physical geometry.
