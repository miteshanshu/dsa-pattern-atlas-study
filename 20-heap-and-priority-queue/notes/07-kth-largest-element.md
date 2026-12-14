[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 7. Kth Largest Element

## The problem in one line

The kth largest value is the smallest of the k largest values, so a min heap of exactly k values answers it, and a partition answers it without a heap at all.

## The two readings

| Reading | What it keeps | Work |
| --- | --- | --- |
| Min heap of size k | the k largest values read so far | the count times the logarithm of k |
| Partition | one interval that must hold the place | about twice the count |

The heap reading reads the array once and never holds more than k values. The partition reading moves values around until the wanted place is found, and it throws away half of what is left on every round.

## On the lesson array

The lesson array is 3, 2, 1, 5, 6, 4 and the answer for k of two is 5.

| Reading | Answer | Comparisons | Swaps |
| --- | --- | --- | --- |
| Min heap of size 2 | 5 | 7 | 3 |
| Partition | 5 | 12 | 7 |

With k of one the answer is 6, which the heap reaches in five comparisons and no swap, because the largest value only ever replaces the root and never moves down. With k of six the answer is 1, which is the smallest value, and the heap still compares five times.

## The code

```java
                comparisons++;
                if (value <= heap[0]) {
                    continue;
                }
                heap[0] = value;
```

The heap reading pushes the first k values, then compares every later value with the root: a value no larger than the root cannot belong to the answer, and a larger one takes the root's place and is repaired down. The partition reading picks a pivot, moves the smaller values to its left, and then keeps only the side that holds the wanted place.

## What it costs

On a thousand random values with a k of ten, the heap made 1194 comparisons and 83 swaps and the partition made 2574 comparisons and 997 swaps. The heap wins here because k is tiny: its work grows with the logarithm of k, while the partition pays about two comparisons per value whatever k is.

![Diagram: keep k values, or partition the range](../diagrams/07-kth-largest-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The kth largest is the smallest of the k largest] --> B[Keep a min heap of exactly k values]
  B --> C[Its root is the answer when the array ends]
  C --> D[Or partition around a pivot]
  D --> E[Keep only the side that holds the place]
  E --> F[Stop when the place is the pivot]
```

</details>

## Where to read next

- [Why a min heap of size k](../explanations/kl-heap.md)
- [How a partition finds the place](../explanations/kl-partition.md)
- [Heap, partition or a full sort](../comparisons/kl-forms.md)
- [The ledger of this row](../worked-examples/kl-ledger.md)
- [Practice route](../problem-sets/kl-practice.md)
- [The guide this row writes](../../patterns/kth-largest-selection.md)
