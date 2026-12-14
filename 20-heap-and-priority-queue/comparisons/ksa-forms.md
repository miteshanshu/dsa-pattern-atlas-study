[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap, insertion or a full sort

## Three readings of the same order

| Reading | Keeps | Work |
| --- | --- | --- |
| a min heap of k plus one | the values that could still come next | values times log of k |
| a bounded insertion sort | the values already placed | values times k |
| a full sort | nothing about the input | values times log of values |

All three produce the sorted order, and all three were checked against a full sort on generated k-sorted arrays. What differs is what they charge and what they assume.

## When each one wins

The heap is the one to reach for when the values arrive over time and the order has to be produced as they arrive, because the window is exactly the state a stream needs.

The bounded insertion sort is the one to reach for when the whole array is in hand and k is tiny, because k steps per value is less work than a heap operation per value.

The full sort is the one to reach for when the input is not known to be k-sorted at all. It ignores the assumption, which is wasteful when the assumption holds and correct when it does not.

## What they cost on the lesson runs

On the values 3, 4, 2, 6, 5, 8 with a k of two the heap held three values and made six pops, and the insertion reading made seven comparisons and three swaps. On the already sorted values 1 to 5 the insertion reading made four comparisons and no swap, which is the cheapest any of the three can be.

![Diagram: three readings, one order](../diagrams/ksa-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The heap holds the window] --> B[Insertion walks back at most k]
  B[Insertion walks back at most k] --> C[A full sort ignores the assumption]
  C[A full sort ignores the assumption] --> D[All three give the sorted order]
```

</details>

## Where to read next

- [Why the window is k plus one](../explanations/ksa-window.md)
- [The reading without a heap](../explanations/ksa-insertion.md)
- [The row that teaches the reading](../notes/18-sort-k-sorted-array.md)
