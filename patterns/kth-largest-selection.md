[Patterns](../README.md) | [Repository root](../README.md)

# Kth Largest Selection

![Diagram: keep k values, or partition the range](diagrams/kth-largest-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The kth largest is the smallest of the k largest] --> B[Keep a min heap of exactly k values]
  B --> C[Its root answers in one read]
  C --> D[Or partition around a pivot]
  D --> E[Keep the side that holds the place]
  E --> F[Stop when the place is the pivot]
```

</details>

## Central idea and why it works

The kth largest value is the smallest of the k largest values, so a heap that holds exactly those k values has the answer at its root. That is why the heap is a min heap: the smallest kept value is the one that decides who stays, and one comparison against it drops every value that cannot belong.

The other reading does not keep anything. A partition puts a pivot where it would sit in sorted order, and that place is a fact about the array rather than about the pivot alone. If the place is the wanted one, the pivot is the answer; if not, only one side can hold the answer, and the same reasoning runs again on that side.

## Complexity and when to choose it

The heap reading costs the count times the logarithm of k and holds k values, which is the reading to use when k is small or the values arrive over time. The partition reading costs about twice the count on average, holds nothing, and rearranges the array it is given, which is the reading to use for one answer from an array already in memory.

On a thousand random values with a k of ten the heap made 1194 comparisons and 83 swaps against 2574 and 997 for the partition, so a tiny k favours the heap. On the six-value lesson array the heap made 7 comparisons and the partition 12.

## Template implementation

```java
                comparisons++;
                if (value <= heap[0]) {
                    continue;
                }
                heap[0] = value;
```

## Pitfalls

- Building a max heap of size k, whose root would be the largest kept value rather than the answer.
- Reading the kth largest as the value at index k of the sorted array, when the places run from zero.
- Dropping a value equal to the root, when the count of equal values is what decides the answer.
- Losing the place of a value when the answer has to keep the array's order.
- Forgetting that a partition changes the caller's array.
- Choosing the last value as the pivot on an array that is already sorted, which costs the count squared.
- Reading the centre of a k strongest problem as the middle place of an even count, which is the upper of the two middle values.

## Where to read next

- [Sift Down](sift-down.md) is the repair the bounded heap uses when a larger value takes the root.
- [Quick Pivot Selection](quick-pivot-selection.md) is the pivot rule the partition reading borrows.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/07-kth-largest-element.md)
