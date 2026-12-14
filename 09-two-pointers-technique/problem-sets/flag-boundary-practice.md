# Choose the region promise before moving pointers

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Verified route

Current official statements, examples, constraints, free difficulty metadata and Java starters were checked on November 27,2026. No online submission or accepted verdict is claimed. The route deliberately includes problems where DNF is the wrong tool.

| Task | Difficulty | What it tests |
| --- | --- | --- |
| [905 Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) | Easy | Binary prefix classification, not a three-class requirement |
| [75 Sort Colors](https://leetcode.com/problems/sort-colors/) | Medium | Promised three colors, same-array one-pass follow-up |
| [2161 Partition Array According to Given Pivot](https://leetcode.com/problems/partition-array-according-to-given-pivot/) | Medium | Stable encounter order rules out ordinary swap DNF |
| [41 First Missing Positive](https://leetcode.com/problems/first-missing-positive/) | Hard | Safe value-home placement, not category partition |

## Easy 905, reduce the number of regions

Length is 1..5000 and values 0..5000. Return any even-before-odd array. Neither sorted numerical order nor within-group stability is required. The [existing independent explanation and compiled adapter](../../problem-sets/parity-region-boundary.md) stay unchanged. They preserve every occurrence and return the same array.

<details><summary>Hint 1, state a certified prefix</summary>

Before firstOdd, every value is even. Before scan but from firstOdd, every value is odd.

</details>
<details><summary>Hint 2, explain the displaced value</summary>

An arriving even value swaps into firstOdd. When firstOdd<scan, its replacement was already known odd. Both boundaries may advance.

</details>
<details><summary>Hint 3, connect without overgeneralising</summary>

This resembles DNF's low branch, not its high branch. A binary task needs no equal-pivot interval. The bit test also handles signed extensions; remainder==1 would miss negative odd values in Java.

</details>

On [3,1,2,4], scan passes both odds, then 2 swaps into position 0 and 4 into position 1, producing [2,4,3,1]. That is valid though the odds reversed. Test group order and multiset, not one mandatory incidental permutation. Linear scan, constant auxiliary space.

## Medium 75, classify one unknown item

The official array has 1..300 values, each 0,1 or 2. The return type is void. Do not use library sort. The follow-up asks for one pass with constant extra space. Read the [new standalone solution](../solutions/colors-75.md), which is separate from the earlier helper-dependent adapter.

<details><summary>Hint 1, four regions rather than three counters</summary>

Known zeros, known ones, unknowns and known twos cover the same array.

</details>
<details><summary>Hint 2, inspect the imported item</summary>

The right-swap replacement comes from unknowns. Keep mid still. The left-swap replacement was equal or self, so mid advances.

</details>
<details><summary>Hint 3, prove linear work</summary>

high-mid+1 drops by exactly one on each branch. One numeric position may be reused, but every logical occurrence leaves unknown once.

</details>

Counting then rewriting is a valid linear baseline, but has two phases. Checked validation is a useful library contract, but also adds a pass. The native solution relies on the official color promise. [1,2,0] and [1,0] catch the two common boundary bugs.

## Medium 2161, stability changes the answer

Length is 1..100000, values are between-1000000 and 1000000 and pivot occurs. Preserve original encounter order within less and greater groups. A category-correct unstable output can still be wrong. The [separate solution](../solutions/stable-pivot-scatter-2161.md) counts output boundaries, then scatters original values in encounter order.

<details><summary>Hint 1, check the output contract</summary>

Try distinguishable values inside the same group. Reversing two greater values is forbidden even when both remain after pivot.

</details>
<details><summary>Hint 2, reserve output ranges</summary>

Count how many values are less and equal. Those sizes determine three non-overlapping output intervals.

</details>
<details><summary>Hint 3, preserve encounter order by construction</summary>

Scan original input forward once more and write each value at its class's next cursor. Never scan a group backward.

</details>

This uses linear output storage. Calling it O(1) space without mentioning the returned array would hide the tradeoff. The [tagged example](../worked-examples/flag-tagged-stability.md) makes the distinction visible for records too.

## Hard 41, a recheck is not automatically DNF

The official task accepts 1..100000 full-int values and requires O(n) time with O(1) auxiliary space. The [existing original native placement solution](../../solutions/first-missing-positive-placement-41.md) stays unchanged. Its complete code and proof were inspected for this route, including the range-before-index and equal-resident guards. The separate [HashSet explanation](../../08-hashing/solutions/set-missing-41.md) is a space-using contrast, not the solution to the constant-space follow-up.

<details><summary>Hint 1, bound the answer</summary>

Among n items, the smallest missing positive lies in 1..n+1. Only values 1..n need array homes.

</details>
<details><summary>Hint 2, guard before indexing</summary>

Value v belongs at v-1 only after checking 1<=v<=n. If that home already contains v, do not swap duplicates forever.

</details>
<details><summary>Hint 3, use a different potential</summary>

Each successful swap permanently fixes a new home. There are at most n homes. Rechecking a cursor is charged to those homes, not to DNF's unknown length.

</details>

For [3,4,-1,1], place 3 at 2, 4 at 3 and 1 at 0. The final first mismatching home is index 1, so answer 2. HashSet membership uses linear extra space; sorting violates the linear-time requirement. A three-class partition alone says nothing about which small positive values are absent. The [comparison](../comparisons/three-class-order-and-stability.md) separates the recognition clues.

![Diagram: flag boundary practice](../diagrams/flag-boundary-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph A["Binary grouping"]
 A1["Easy905"] --> A2["Even prefix and scanned odd region"]
 end
 subgraph B["Promised three colors"]
 B1["Medium75"] --> B2["Low-mid-high unknown potential"]
 end
 subgraph C["Stable groups"]
 C1["Medium2161"] --> C2["Count intervals then scatter in encounter order"]
 end
 subgraph D["Missing bounded candidate"]
 D1["Hard41"] --> D2["Safe value homes and duplicate guard"]
 end
 A2 ~~~ B1
 B2 ~~~ C1
 C2 ~~~ D1
```

</details>

[Editable diagram](../diagrams/flag-boundary-practice.mmd) | [SVG](../diagrams/flag-boundary-practice.svg)
