[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The median is a selection

## A question about one place

The median of an array is the value at the middle place in sorted order, which is a selection and not a sort. For an odd count it is one value; for an even count the place in the middle of the sorted order is the upper of the two middle values, and the problems of this chapter say which of the two they mean.

That makes the median the cheapest example of the row's partition reading: nothing about the order of the other values matters, so the partition can stop as soon as the middle place is found.

## Why the median is the cheapest meeting point

Moving every value to a target costs the sum of the distances to it, and that sum is smallest at the median. A target one place to the left costs the same for the values on one side and more for the values on the other, so any move away from the median adds work.

| Target | Cost on 1, 2, 9, 10 |
| --- | --- |
| the smallest value, 1 | 0 + 1 + 8 + 9 |
| the median, 2 | 1 + 0 + 7 + 8 |
| the largest value, 10 | 9 + 8 + 1 + 0 |

The two ends cost nineteen and the median costs sixteen, which is the answer the practice problem asks for.

## Why a partition is enough

The middle place is known before anything is selected: it is half the count. A partition that lands a pivot on that place is finished, and one that lands beside it keeps only the side that holds the place, so the work is about twice the count rather than the count times the logarithm.

![Diagram: the middle place is the answer](../diagrams/ks-median.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The median is the value at the middle place] --> B[So it is a selection, not a sort]
  B --> C[Partition until the middle place is found]
  C --> D[The median is the cheapest meeting point]
  D --> E[One pass adds the distances to it]
```

</details>

## Where to read next

- [Why a max heap of size k](ks-maxheap.md)
- [Heap, partition or a full sort](../comparisons/ks-forms.md)
- [The ledger of this row](../worked-examples/ks-ledger.md)
