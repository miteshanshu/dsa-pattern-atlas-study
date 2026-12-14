[Patterns](../README.md) | [Repository root](../README.md)

# Max Heap of Size K

![Diagram: keep the k smallest](diagrams/max-heap-of-size-k.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The kth smallest is the largest of the k smallest] --> B[Keep a max heap of exactly k values]
  B --> C[Its root is the largest keeper]
  C --> D[A larger value is dropped in one comparison]
  D --> E[A smaller value takes the root and walks down]
```

</details>

## Central idea and why it works

The kth smallest value is the largest of the k smallest values, so a heap that holds exactly those k values has the answer at its root. The root has to be the largest keeper, which is why the heap is a max heap: the value that must leave when something smaller arrives is the largest of the values kept, and one comparison against the root decides it.

That is the mirror of the min heap of size k, which answers the kth largest. The two rows are one comparison apart, and the mistake worth avoiding is building the heap in the wrong direction, which keeps the k largest values and answers a different question.

## Complexity and when to choose it

The reading costs the count times the logarithm of k and holds k values, so it is the reading to use when k is small, when the values arrive over time, or when the whole collection does not fit in memory and can only be streamed. On a thousand random values with a k of ten the heap made 1214 comparisons and 101 swaps against 2571 and 1546 for a partition.

Choose a partition instead when the array is already in memory, may be rearranged, and only one answer is wanted.

## Template implementation

```java
                comparisons++;
                if (value >= heap[0]) {
                    continue;
                }
                heap[0] = value;
```

## Pitfalls

- Building a min heap, which keeps the k largest values and answers the wrong question.
- Dropping a value equal to the root, when equal values count separately.
- Reading the kth smallest as the value at index k of the sorted array, when the places run from zero.
- Keeping k values in a sorted array instead of a heap, which costs a shift per value rather than a walk.
- Using this reading when the answer has to keep the array's order, which needs the places kept beside the values.

## Where to read next

- [Kth Largest Selection](kth-largest-selection.md) is the mirror reading for the kth largest value.
- [Sift Down](sift-down.md) is the repair a smaller value makes when it takes the root.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/08-kth-smallest-element.md)
