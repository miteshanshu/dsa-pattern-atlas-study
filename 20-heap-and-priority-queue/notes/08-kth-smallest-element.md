[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 8. Kth Smallest Element

## The problem in one line

The kth smallest value is the largest of the k smallest values, so a max heap of exactly k values answers it, and a partition answers it without a heap at all.

## The two readings

| Reading | What it keeps | Work |
| --- | --- | --- |
| Max heap of size k | the k smallest values read so far | the count times the logarithm of k |
| Partition | one interval that must hold the place | about twice the count |

This is the row before this one with every comparison turned round. There the answer was the smallest of the k largest and the heap was a min heap; here the answer is the largest of the k smallest and the heap is a max heap. The partition reading does not change at all, because it searches for a place rather than keeping values.

## On the lesson array

The lesson array is 3, 2, 1, 5, 6, 4 and the answer for k of two is 2.

| Reading | Answer | Comparisons | Swaps |
| --- | --- | --- | --- |
| Max heap of size 2 | 2 | 6 | 1 |
| Partition | 2 | 11 | 7 |

With a k of one the answer is 1, which the heap reaches in five comparisons and no swap, because the smallest value only ever replaces the root and never moves down. With a k of six the answer is 6, and the heap is filled before it can drop anything.

## The code

```java
                comparisons++;
                if (value >= heap[0]) {
                    continue;
                }
                heap[0] = value;
```

The heap reading pushes the first k values, then compares every later value with the root: a value no smaller than the root cannot belong to the answer, and a smaller one takes the root's place and is repaired down. The partition reading picks a pivot, moves the smaller values to its left, and then keeps only the side that holds the wanted place.

## What it costs

On a thousand random values with a k of ten, the heap made 1214 comparisons and 101 swaps and the partition made 2571 comparisons and 1546 swaps. The heap wins here because k is tiny, and the partition pays about two comparisons per value whatever k is.

![Diagram: keep k values, or partition the range](../diagrams/08-kth-smallest-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The kth smallest is the largest of the k smallest] --> B[Keep a max heap of exactly k values]
  B --> C[Its root is the answer when the array ends]
  C --> D[Or partition around a pivot]
  D --> E[Keep only the side that holds the place]
  E --> F[Stop when the place is the pivot]
```

</details>

## Where to read next

- [Why a max heap of size k](../explanations/ks-maxheap.md)
- [The median is a selection](../explanations/ks-median.md)
- [Heap, partition or a full sort](../comparisons/ks-forms.md)
- [The ledger of this row](../worked-examples/ks-ledger.md)
- [Practice route](../problem-sets/ks-practice.md)
- [The guide this row writes](../../patterns/max-heap-of-size-k.md)
