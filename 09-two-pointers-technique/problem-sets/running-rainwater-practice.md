# Running bounds practice, three different directional questions

[Chapter](../README.md) | [Repository](../../README.md)

Try each problem before opening its existing original solution. This row adds a pattern-specific route, not duplicate judge classes. No online solve or acceptance is claimed. The official links are identity and contract references; the local explanation links contain our own reasoning and Java.

## Easy 1299, Replace Elements with Greatest Element on Right Side

[Official problem](https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/) | [Existing explanation and solution](../../problem-sets/replace-elements-with-greatest-element-on-right-side.md).

Every position becomes the maximum strictly to its right; the last becomes -1. The operation is in place and does not ask for trapped water. The strict suffix must exclude the current original value. Walk backward while preserving that original value before overwrite.

<details><summary>Hint 1, what information repeats?</summary>
For each position, the direct method scans every later position for a maximum. Those suffixes overlap.
</details>
<details><summary>Hint 2, which side can be settled?</summary>
The final position has an empty strict suffix. Start there and move left while retaining the best original value already visited.
</details>
<details><summary>Hint 3, when is the summary updated?</summary>
Save the original current value, write the old strict-right maximum, then fold the saved value into the summary. Updating first would include the current slot by mistake.
</details>

## Medium 739, Daily Temperatures

[Official problem](https://leetcode.com/problems/daily-temperatures/) | [Existing explanation and solution](../../problem-sets/rainwater-and-warmer-days.md).

Return the number of days until the first strictly warmer future temperature, or zero. A suffix maximum can show that some warmer value exists but does not identify the first qualifying distance. Keep unresolved indices and settle them when a sufficiently warm day arrives.

<details><summary>Hint 1, what must the answer preserve?</summary>
The first qualifying future index matters, not merely the largest later temperature. Equal temperatures do not count as warmer.
</details>
<details><summary>Hint 2, what stays unresolved?</summary>
Maintain earlier day indices whose answers are unknown. A strictly warmer current day can resolve the most recently pending cooler days.
</details>
<details><summary>Hint 3, why is a nested loop still linear?</summary>
Each index is pushed once and popped at most once. When popped, its answer is currentIndex-oldIndex. Unpopped entries retain zero.
</details>

## Hard 42, Trapping Rain Water

[Official problem](https://leetcode.com/problems/trapping-rain-water/) | [Existing native explanation and solution](../solutions/rain-42.md).

The bars have width one and nonnegative heights. Sum all trapped depths, not one rectangle. Our wider core returns long and permits empty terrain, while the official method returns int under its smaller bounds. Use the [new standalone template](../templates/CertifiedRainColumns.java) only after stating its inclusive state.

<details><summary>Hint 1, what limits one column?</summary>
The lower of the tallest inclusive prefix and suffix walls limits the level. Subtract the solid bar itself.
</details>
<details><summary>Hint 2, do both true maxima need arrays?</summary>
If an exact left bound is no larger than a known right wall, the left contribution is already fixed. Hidden middle walls cannot lower the known right wall.
</details>
<details><summary>Hint 3, write one consistent loop</summary>
Update both endpoint-inclusive maxima, settle the smaller-bound current endpoint, then move that pointer. Include the meeting slot with left <= right. Do not transplant this order into the differently initialized native loop.
</details>

## Before comparing solutions

Derive the direct baseline, state the range included by every maximum, and write the expected mutation/output contract. Explain [3,0,3], [5,4,1,2], flat and monotone terrain. For 739, include equal temperatures. For 1299, test one element and save the original value before overwrite. Read [the transfer explanation](../explanations/running-rainwater-transfer.md) after making those choices yourself.

## Visual explanation

![Diagram: running-rainwater-practice](../diagrams/running-rainwater-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph E[Easy1299]
 A["Strict-right maximum<br/>Save original before in-place overwrite"]
 end
 subgraph M[Medium739]
 B["First strictly warmer future index<br/>Pending indices, distance output"]
 end
 subgraph H[Hard42]
 C["Two inclusive wall bounds<br/>Settle one water depth, sum totals"]
 end
 E ~~~ M
 M ~~~ H
```

</details>

[Editable diagram](../diagrams/running-rainwater-practice.mmd).
