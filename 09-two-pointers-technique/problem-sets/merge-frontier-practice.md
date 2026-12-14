# Merge-frontier practice, output, overlap and rendezvous

[Chapter](../README.md) | [Repository](../../README.md)

These are current official titles and difficulty labels, not personal solve claims. Read each input promise before borrowing the merge loop. Every problem has separate hints and a separate explanation.

## Easy 88 Merge Sorted Array

[Official problem](https://leetcode.com/problems/merge-sorted-array/) | [Existing original solution](../../solutions/merge-sorted-array-backward-88.md)

The first array has spare tail slots and meaningful prefix length m. The second has n values. Final output must be stored in the first array. That ownership requirement chooses backward movement. Existing arrays/sorting native code is reused unchanged, not counted again as new source coverage.

<details><summary>Hint 1, which values are meaningful?</summary>

Only the first m and n keys. Spare zeros are not data and meaningful zeros are not empty markers.

</details>

<details><summary>Hint 2, which output position is safest?</summary>

The spare space is on the right. Put the larger unread tail into the last unwritten position.

</details>

<details><summary>Hint 3, what prevents overwrite?</summary>

With i,j as last unread indices and k as last output index, k-i=j+1 while right input remains. A positive gap protects unread left values. Stop when right is exhausted.

</details>

## Medium 986 Interval List Intersections

[Official problem](https://leetcode.com/problems/interval-list-intersections/) | [Separate proof and native Java](../solutions/interval-overlap-986.md)

Each list is sorted and internally disjoint. This is a frontier-expiration problem, not full value merging. Closed endpoints make a one-point overlap valid.

<details><summary>Hint 1, how do two intervals overlap?</summary>

The intersection starts at the later start and ends at the earlier end. Emit it when start<=end.

</details>

<details><summary>Hint 2, which interval is finished?</summary>

The one ending first cannot overlap any later interval in the other list. Their starts lie beyond the just-processed other end.

</details>

<details><summary>Hint 3, what if both ends tie?</summary>

Both current intervals are expired. Advancing both is safe under internal disjointness. Output consists of fresh two-int rows, not aliased input intervals.

</details>

## Hard 1537 Get the Maximum Score

[Official problem](https://leetcode.com/problems/get-the-maximum-score/) | [Separate proof and native Java](../solutions/rendezvous-score-1537.md)

Both arrays are strictly increasing and positive. A path chooses an input and can switch only at a common key. The common key counts once.

<details><summary>Hint 1, can different keys connect paths?</summary>

No. Smaller keys advance only their own candidate history until the next shared value.

</details>

<details><summary>Hint 2, what changes at an equal key?</summary>

Both histories can reach it. Either outgoing path can use the better previous score and add the common key once.

</details>

<details><summary>Hint 3, when is modulo safe?</summary>

Not before comparing scores. Remainders do not preserve order. Keep exact long totals, synchronize at common keys, then reduce the final maximum.

</details>

## Revision check

Explain which values are final after each pointer movement, what can be overwritten and which comparisons depend on input promises. A merge-shaped loop is not a correctness proof. [Main note](../notes/12-merge-two-sorted-arrays.md) and [comparison](../comparisons/merge-frontiers-versus-other-pointers.md) explain the boundaries. No online accepted verdict is claimed.


## Diagram

![Diagram: merge-frontier-practice](../diagrams/merge-frontier-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph E["Easy 88"]
 E1["Supplied spare tail"] --> E2["Backward merge<br/>Protect unread prefix"]
 end
 subgraph M["Medium 986"]
 M1["Sorted disjoint intervals"] --> M2["Emit overlap<br/>Expire earlier end"]
 end
 subgraph H["Hard 1537"]
 H1["Strictly increasing paths"] --> H2["Join best histories<br/>At equal keys only"]
 end
 E2 ~~~ M1
 M2 ~~~ H1
```

</details>
