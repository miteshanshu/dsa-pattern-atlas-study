[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# How a partition finds the place

## One round of a partition

A partition takes a pivot value and rearranges the interval so that every value smaller than the pivot sits to its left and every value larger sits to its right. The pivot then stands in the place it would hold if the whole interval were sorted, which is a fact about that place and not about the order of the rest.

That single fact is enough to search. If the wanted place is the pivot's place, the answer is the pivot. If the wanted place is to the left, nothing on the right can matter, and the same reasoning runs again on the left alone.

| After a round | What is known |
| --- | --- |
| the pivot's place is the target | the pivot is the answer |
| the pivot's place is left of the target | the answer is on the right |
| the pivot's place is right of the target | the answer is on the left |

## Why it does not sort

A sort partitions both sides and keeps going until every interval has one value. A selection partitions one side and stops as soon as the pivot lands on the wanted place, so about half the work of a sort is dropped on the first round, then half of the rest, and the total is about twice the count.

## The pivot choice matters

The row picks the median of the first, middle and last values of the interval, which costs two or three comparisons and keeps a sorted array from producing the worst case. A pivot that is always the last value would take the count squared on an array that is already sorted.

On the lesson array 3, 2, 1, 5, 6, 4 with a k of two, the wanted place is the fourth of six in ascending order, and the partition reached it in twelve comparisons and seven swaps.

![Diagram: one side is kept](../diagrams/kl-partition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Pick a pivot from the interval] --> B[Move smaller values to its left]
  B --> C[The pivot now sits in its sorted place]
  C --> D[Compare that place with the target]
  D --> E[Keep only the side that holds the target]
```

</details>

## Where to read next

- [Why a min heap of size k](kl-heap.md)
- [Heap, partition or a full sort](../comparisons/kl-forms.md)
- [The ledger of this row](../worked-examples/kl-ledger.md)
