[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 10. K Closest Points

## The problem in one line

The k nearest points are the k smallest distances, so a max heap of exactly k points answers them, and a partition answers them without a heap at all.

## The two readings

| Reading | What it keeps | Work |
| --- | --- | --- |
| Max heap of size k | the k nearest points seen so far | the count times the logarithm of k |
| Partition | one interval that must hold the k nearest | about twice the count |

Both readings compare distances rather than points, so the distance is computed once per point and then used as the key. The heap keeps the furthest keeper at its root; the partition moves the near side of a pivot to its left and keeps only that side.

## On the lesson points

The points are 1, 3 and minus 2, 2 and 5, 5, so the squared distances are 10, 8 and 50. The nearest point is the second one.

| Points | k | Answer | Heap | Partition |
| --- | --- | --- | --- | --- |
| three points | 1 | the second | 2 / 2 | 4 / 3 |
| three points | 2 | the first and second | 2 / 2 | 4 / 3 |
| four points with ties | 2 | the first and second | 3 / 2 | 9 / 4 |

Each pair is comparisons and swaps. The squared distance is used instead of the distance itself, because the square is a whole number and comparing squares orders the points the same way.

## The code

```java
                comparisons++;
                if (distance >= heapDistance[0]) {
                    continue;
                }
                heapIndex[0] = i;
                heapDistance[0] = distance;
```

The heap keeps the place of each point beside its distance, because the answer is a list of places and not of distances. A point further than the root cannot belong to the k nearest, so it costs one comparison and nothing else.

## What it costs

On a thousand random points with a k of ten, the heap made 1270 comparisons and 185 swaps and the partition made 1451 comparisons and 443 swaps. The heap wins here because k is tiny; the partition's advantage is that it needs no second structure at all.

![Diagram: keep the k nearest, or partition the near side](../diagrams/10-k-closest-points.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The k nearest points are the k smallest distances] --> B[Keep a max heap of exactly k points]
  B --> C[Its root is the furthest keeper]
  C --> D[Or partition the points by distance]
  D --> E[Keep only the near side of the pivot]
  E --> F[Stop when k places hold the nearest]
```

</details>

## Where to read next

- [Why a max heap of the k nearest](../explanations/kc-heap.md)
- [How a partition keeps the near side](../explanations/kc-partition.md)
- [Heap, partition or a full sort](../comparisons/kc-forms.md)
- [The ledger of this row](../worked-examples/kc-ledger.md)
- [Practice route](../problem-sets/kc-practice.md)
- [The guide this row writes](../../patterns/bounded-max-heap.md)
