# Three questions about the same list

## One list, three readings

| Reading | What it answers |
| --- | --- |
| Sorted neighbour check | Whether anything overlaps at all |
| Pair count | How many pairs share a point |
| Boundary sweep | How deep the sharing goes |

The first is the row's technique. The second is the definition written out and is the check on the first. The third answers a different question, and the row keeps it because a booking system usually needs both: whether a request can be taken, and how many rooms would be needed.

## Why the neighbour check is not enough for depth

Depth is about how many intervals cover one point, not about which pairs share a point. Three intervals can be stacked at one point with only one sharing pair among neighbours, and two intervals can share a point with depth two. The neighbour check collapses both cases to "yes".

## Why the sweep is not enough for the neighbour check

The sweep returns a number, and a depth of two does not say which two overlap or whether the list is free of overlaps entirely. A depth of one means no overlap, but any larger number leaves the question of pairs open.

## The difference array

Reading the depth at every slot is the sweep written as additions rather than as events: one addition at the start of each interval and one subtraction past its end, followed by a prefix sum. The row's slot totals are that reading, and both practice problems are solved with it.

## What the row checks

The neighbour check is compared with the pair count on every triple from a small pool, on two hundred random collections in the tests and three hundred in the harness. The sweep is compared with a point-by-point count on the same collections, and the slot totals are compared with counting each slot directly.

![Diagram: three readings](../diagrams/ovl-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Neighbour check: is there overlap] --> B[Pair count: how many pairs]
    B --> C[Sweep: how deep]
    C --> D[Slot totals: the sweep as additions]
```

</details>
