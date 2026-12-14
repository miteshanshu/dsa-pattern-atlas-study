[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: a matrix read as a stream, and a median meeting point

The first problem keeps a max heap of size k over values that arrive row by row. The second selects a median and then adds distances to it.

## 378. Kth Smallest Element in a Sorted Matrix

Medium. The matrix is read as one stream of values, and a max heap of size k keeps the k smallest seen so far, so the root is the answer at the end and the heap never holds more than k values.

- Answer the three by three matrix with a k of eight, where the answer is 13 and appears twice.
- Then the single value matrix with a k of one.
- Then say why the sorted rows and columns are not needed for this reading, and what they would be needed for.

## 462. Minimum Moves to Equal Array Elements II

Medium. Moving every value to a target costs the sum of the distances to it, and that sum is smallest at the median, which is the middle place of the sorted order.

- Answer 1, 2, 3, where the median is 2 and the cost is two moves.
- Then 1, 10, 2, 9, where the median is 2 and the cost is sixteen.
- Then say why a target at either end costs more than the median.

## The order to try them

1. Read [why a max heap of size k](../explanations/ks-maxheap.md) and write the reading from memory.
2. Solve 378, then say what the heap holds and why its root is the answer.
3. Read [the median is a selection](../explanations/ks-median.md) and solve 462.
4. Come back to [the row](../notes/08-kth-smallest-element.md) and say which comparison decides whether a question belongs to this row or the one before it.

![Diagram: the practice route](../diagrams/ks-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[378 reads the matrix row by row] --> B[A max heap of k keeps the smallest]
  B --> C[462 selects the median]
  C --> D[And adds the distances to it]
  D --> E[Both read one place, not the whole order]
```

</details>

## Where to read next

- [Kth Smallest Element in a Sorted Matrix](../solutions/kth-smallest-element-in-a-sorted-matrix-378.md)
- [Minimum Moves to Equal Array Elements II](../solutions/minimum-moves-to-equal-array-elements-ii-462.md)
- [The guide this row writes](../../patterns/max-heap-of-size-k.md)
