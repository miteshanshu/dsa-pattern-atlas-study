# Choose the state before choosing two pointers

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## What is actually becoming final?

Two indices do not identify a single pattern. Ask whether a step emits one output, removes one impossible candidate, or counts many pairs. Sorted squares emit a maximum into a completed suffix. Closest-elements trimming removes the worst remaining value. Pair-distance counting adds every valid earlier partner for one right endpoint. Reusing the same movement just because two variables are named left and right is not a proof.

### Square then sort

No input ordering is required. Sort the transformed values. Time is O(n log(n+1)); storage includes n results plus sorting workspace.

### Endpoint squares

Nondecreasing input gives the maximum remaining square at an endpoint. Fill the output back. Time is Theta(n), with n result cells and constant workspace beyond them.

### Split square merge

Nondecreasing input gives two increasing square streams around zero. Emit their next minimum at the front. Time is Theta(n), with n result cells and constant workspace beyond them.

### Closest trim

Sorted values and a distance/value rank let us remove the worst endpoint. Total time including copied output is Theta(n). Storage includes k results and constant workspace.

### Pair-distance rank

Sort a private copy and narrow a distance threshold with a monotone count. Time is O(n log(n+1)+n log(W+1)). Storage includes the n-element copy and sorting workspace.

W is the nonnegative spread of values. Zero spread ends the distance search immediately, after validation and sorting/copying work. Output storage is not free merely because the problem asks for it. The sort baseline's implementation workspace must also be counted when making a concrete memory promise.

## Preconditions change the decision

If input is unsorted and only squares are needed, square-and-sort is a direct baseline. Sorting signed input first and then applying endpoints also works but does not make the whole process linear. If already-sorted data is reused, the linear endpoint method uses that ordering.

If only k closest values are needed, do not first square and sort everything unless a baseline is intended. Distance from a target falls then rises along sorted values. Remove the worse of the ends, keeping the smaller value when distances tie. The core trim loop takes n-k steps, but validation and materializing k values make the checked API Theta(n).

A binary search for the start of a k-window can reduce the search part to O(log(n-k+1)), with O(k) output copying, when the sorted-input promise is trusted. It needs its own boundary proof and tie rule. This chapter's new native 658 solution uses simpler endpoint trimming; it does not claim that trimming is the fastest possible selection when k is close to n or sortedness comes guaranteed.

## Why pair-distance rank is different

For 719 we need a rank among all pairs, not all transformed individual values. There can be quadratically many distances. After sorting a private copy, a fixed threshold makes valid earlier partners for right form a contiguous window. Add right-left, then binary search the first threshold reaching rank. This is binary search on answer plus a forward counting sweep, not endpoint-maximum selection.

The [Hard solution](../solutions/pair-distance-719.md) is included as a boundary exercise. It does not complete later PDF rows for windows or answer search. Practice can connect techniques without silently changing source coverage.

## Choosing without slogans

Use the implementation whose preconditions and output contract fit. Do not call every two-pointer method constant-space without saying whether output is excluded. Do not label a nested loop quadratic if its left boundary advances at most nsteps in total. Do not omit the repeated count scans from the pair-rank cost. Work counters and exhaustive checks here support correctness and operation claims, not machine-specific speed rankings.

## Diagram

![Diagram: Choose the state before choosing two pointers](../diagrams/magnitude-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 subgraph S["Squares"]
 A["Sorted input"] --> B["Compare endpoint magnitudes<br/>write maximum at back"]
 end
 subgraph K["Closest values"]
 C["Keep k values"] --> D["Discard farthest endpoint<br/>tie discards right"]
 end
 subgraph P["Pair rank"]
 E["Rank among pair distances"] --> F["Sort copy, count within d<br/>binary search threshold"]
 end
 S ~~~ K
 K ~~~ P
```

</details>

[Diagram source](../diagrams/magnitude-choice.mmd) | [Practice](../problem-sets/magnitude-practice.md)
