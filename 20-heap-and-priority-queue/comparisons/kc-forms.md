[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap, partition or a full sort

## The three ways to the k nearest

| Way | Extra space | Work |
| --- | --- | --- |
| sort every distance | a copy of the points | the count times the logarithm |
| max heap of size k | k points | the count times the logarithm of k |
| partition | none | about twice the count on average |

All three answer the same question, and the choice follows the same rule as the two rows before this one.

## When each reading is the right one

A full sort is right when the whole order of distances is wanted, or when the points must not be moved. A heap of size k is right when k is small, when the points arrive over time, or when the input does not fit in memory. A partition is right when the points are already in memory, may be rearranged, and only one answer is wanted.

| Question | Reading |
| --- | --- |
| the nearest k of a stream | a heap of size k |
| the whole order by distance | a sort |
| one answer from points in memory | a partition |
| the nearest k of a huge file | a heap of size k |

## The key does not have to be a distance

Nothing in the reading depends on the key being a distance. The bounded max heap keeps the k smallest of any key, and the practice problems of this row use two other keys: the climb between two buildings and the length of a course. The reading is the same; only the comparison changes.

On a thousand random points with a k of ten, the heap made 1270 comparisons and the partition 1451, so a tiny k is where the heap is the better reading.

![Diagram: three ways to the k nearest](../diagrams/kc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort every distance] --> B[Read the first k and stop]
  B --> C[Keep a max heap of k points]
  C --> D[Its root is the furthest keeper]
  D --> E[Partition and keep the near side]
  E --> F[A small k favours the heap]
```

</details>

## Where to read next

- [Why a max heap of the k nearest](../explanations/kc-heap.md)
- [How a partition keeps the near side](../explanations/kc-partition.md)
- [The row that teaches the reading](../notes/10-k-closest-points.md)
