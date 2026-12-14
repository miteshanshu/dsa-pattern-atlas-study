[Patterns](../README.md) | [Repository root](../README.md)

# Bounded Max Heap

![Diagram: keep the k smallest of a key](diagrams/bounded-max-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep exactly k items in a max heap] --> B[The root is the largest keeper]
  B --> C[A larger key is dropped in one comparison]
  C --> D[A smaller key takes the root and walks down]
  D --> E[The heap holds the k smallest of the key]
```

</details>

## Central idea and why it works

A question that asks for the k nearest, the k smallest or the k best is a question about the k smallest values of some key. A heap of exactly k items holds those, and the item that has to leave when something better arrives is the worst of them, so the root has to be the worst keeper: a max heap when the key is smaller-is-better.

That single comparison against the root is what makes the reading cheap. Every item that cannot belong to the answer costs one comparison and nothing else, so the work is the count times the logarithm of k rather than the count times the logarithm of the count.

## Complexity and when to choose it

The reading costs the count times the logarithm of k and holds k items, so it is the reading for a small k, for a stream, and for input that does not fit in memory. On a thousand random points with a k of ten the heap made 1270 comparisons against 1451 for a partition of the same points.

The key does not have to be a distance. The practice problems of this row use a climb between two buildings and the length of a course, and the reading is unchanged: only the comparison differs. When the whole order of the key is wanted instead of the best k, a sort or a partition is the better reading.

## Template implementation

```java
                comparisons++;
                if (distance >= heapDistance[0]) {
                    continue;
                }
                heapIndex[0] = i;
                heapDistance[0] = distance;
```

## Pitfalls

- Building a min heap, whose root would be the best keeper and not the worst one that has to leave.
- Comparing the items instead of the key, which orders by the wrong thing.
- Dropping an item whose key equals the root, when equal keys count separately.
- Losing the place or the index of an item when the answer has to name it.
- Keeping the key recomputed on every comparison instead of once per item.
- Using a bounded heap when the whole order is wanted, which the heap cannot give.

## Where to read next

- [Kth Largest Selection](kth-largest-selection.md) is the same reading for one answer rather than k items.
- [Max Heap of Size K](max-heap-of-size-k.md) is the mirror case where the k largest are kept.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/10-k-closest-points.md)
