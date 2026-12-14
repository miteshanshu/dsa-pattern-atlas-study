[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: barcodes that may not touch, and intervals that may not share

Both problems build a heap once and then read its front repeatedly. The first builds a heap of counts, the second a heap of end times.

## 1054. Distant Barcodes

Medium. The barcode with the most copies left is the one most likely to collide with itself, so the counts go into a max heap. Two of the most frequent are taken at a time and written next to each other, which guarantees they differ, and both go back with one fewer copy.

- Answer 1, 1, 1, 2, 2, 2 and check that no two neighbours are equal.
- Then 1, 1, 1, 1, 2, 2, 3, 3.
- Then say what has to be true of the counts for an arrangement to exist at all.

## 2406. Divide Intervals Into Minimum Number of Groups

Medium. Sorting by the left end means each interval arrives after every interval that could share its group, and a min heap of the right ends says which group frees up first.

- Answer five intervals and check three groups.
- Then four intervals that do not touch, which need one group.
- Then two intervals that share an end, which need two, because the intervals are closed.

## The order to try them

1. Read [why the bottom half is already done](../explanations/bh-half.md) and write the build from memory.
2. Solve 1054, then say what the heap is ordered by and why two are taken at a time.
3. Solve 2406, then say what the heap holds and when a group is reused.
4. Come back to [the row](../notes/05-build-heap.md) and write the first index of the build for an array of nine values.

![Diagram: the practice route](../diagrams/bh-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[1054 builds a heap of the counts] --> B[Two of the most frequent go out together]
  B --> C[2406 builds a heap of the end times]
  C --> D[Both read the front and put a value back]
```

</details>

## Where to read next

- [Distant Barcodes](../solutions/distant-barcodes-1054.md)
- [Divide Intervals Into Minimum Number of Groups](../solutions/divide-intervals-into-minimum-number-of-groups-2406.md)
- [The guide this row writes](../../patterns/bottom-up-heapify.md)
