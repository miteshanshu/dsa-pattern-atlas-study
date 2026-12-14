# Magnitude and distance practice

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Practice contracts

These are verified current official problems, not invented identifiers. Easy 977 directly matches the source technique. Medium 658 uses a related endpoint-elimination proof. Hard 719 is a contrast: forward pair counting inside answer search. The Hard exercise does not pretend that endpoint square selection solves pair ranks.

| Problem | Difficulty | Why it belongs | Explanation |
| --- | --- | --- | --- |
| [977 Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/) | Easy | Endpoint maximum transformed by square | Existing native linked below |
| [658 Find K Closest Elements](https://leetcode.com/problems/find-k-closest-elements/) | Medium | Compare endpoint distances, remove worst | [Closest window](../solutions/closest-window-658.md) |
| [719 Find K-th Smallest Pair Distance](https://leetcode.com/problems/find-k-th-smallest-pair-distance/) | Hard | Boundary case requiring pair-count state | [Pair-distance rank](../solutions/pair-distance-719.md) |

## Easy 977

Given sorted ints within the official range, return every square in nondecreasing order. The [existing original native](../../07-sorting-algorithms/judge/squares-sorted-977/Solution.java) stays unchanged. This row adds a full-domain long library and a separate pattern lesson, not a duplicate native solution. Under official bounds, int squares fit. This does not extend to every possible int input.

<details><summary>Hint 1: where can the largest square come from?</summary>

The unresolved input is sorted. Compare distance from zero at the two ends; an interior value cannot exceed both magnitudes.

</details>

<details><summary>Hint 2: which output slot is ready?</summary>

You found the largest remaining square, so write at the last free slot. Fill backwards.

</details>

<details><summary>Hint 3: preserve multiplicity</summary>

Retire exactly one endpoint per write. Equal squares still represent separate input occurrences. A set loses them. The [notes](../notes/13-sorted-squares.md) give the proof, code routes, trace and costs.

</details>

## Medium 658

Sorted input, target x, keep k closest values. If distances tie, the smaller value wins. Return the result sorted. Current second official example includes duplicate 1 values, so do not deduplicate.

<details><summary>Hint 1: remove instead of emitting</summary>

You need k survivors, not an ordered list of all distances. The worst remaining value lies at an endpoint.

</details>

<details><summary>Hint 2: decide a distance tie</summary>

The right endpoint is at least as large. Remove it on equal distances to preserve the smaller value.

</details>

<details><summary>Hint 3: finish and account for copying</summary>

Stop when the interval length is k, then copy its values. n-k removals plus k outputs is linear total work. See the [solution](../solutions/closest-window-658.md).

</details>

## Hard 719

Input need not be sorted. Rank counts every index pair i<j, including equal distances and equal values. Do not confuse distance between two values with their individual squares.

<details><summary>Hint 1: avoid listing all pairs at full size</summary>

Ask how many pairs have distance at most d. This count never decreases as d grows.

</details>

<details><summary>Hint 2: count after sorting</summary>

For a fixed right endpoint, valid earlier partners form a contiguous window. Keep left moving only forward and add right-left.

</details>

<details><summary>Hint 3: search the first passing threshold</summary>

Keep mid when its count reaches k. Otherwise move low to mid+1. The [solution](../solutions/pair-distance-719.md) proves that the threshold is a real pair distance.

</details>

No online acceptance or personal solve is claimed. Native classes compile separately because each uses Solution. Exact package/outer-name adapters are tested in Maven. The existing 977 class remains independently owned by its earlier checkpoint. Current practice metadata/starters and all official examples were checked before writing.

## Diagram

![Diagram: Magnitude and distance practice](../diagrams/magnitude-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 subgraph A["977 Easy"]
 A1["Every square"] --> A2["Endpoint maximum<br/>emit to suffix"]
 end
 subgraph B["658 Medium"]
 B1["k nearest survivors"] --> B2["Farthest endpoint<br/>remove, do not emit"]
 end
 subgraph C["719 Hard"]
 C1["kth pair distance"] --> C2["Count pairs within d<br/>search distance value"]
 end
 A ~~~ B
 B ~~~ C
```

</details>

[Diagram source](../diagrams/magnitude-practice.mmd) | [Practice](../problem-sets/magnitude-practice.md)
