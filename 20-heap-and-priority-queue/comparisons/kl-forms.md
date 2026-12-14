[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap, partition or a full sort

## The three ways to the kth largest

| Way | Extra space | Work |
| --- | --- | --- |
| sort the array | a copy or none | the count times the logarithm |
| min heap of size k | k values | the count times the logarithm of k |
| partition | none | about twice the count on average |

All three give the same answer, and the choice is about what is already true of the input and what else is wanted.

## When each reading is the right one

A full sort is right when the whole order is wanted anyway, or when the array must not change. A heap of size k is right when k is small and the values arrive one at a time, which is the streaming case the chapter keeps returning to. A partition is right when the array is already in memory and can be rearranged, and when the answer is wanted once.

| Question | Reading |
| --- | --- |
| the whole order is wanted | a sort |
| values arrive over time | a heap of size k |
| one answer from an array in memory | a partition |
| the k smallest as well | a heap of size k |

## What each one gives up

The heap reading gives up the ability to answer anything else: it holds only k values, so it cannot report the second answer without being told to keep k plus one. The partition reading rearranges the array, which is a change the caller has to accept, and its bound is only on average, because a bad pivot sequence costs the count squared. The sort gives up time for order.

On a thousand random values with a k of ten, the heap made 1194 comparisons and the partition 2574, so a tiny k is where the heap is clearly the better reading.

![Diagram: three ways to the same value](../diagrams/kl-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the whole array] --> B[Read the place and stop]
  B --> C[Keep a min heap of k values]
  C --> D[Its root is the answer]
  D --> E[Partition and keep one side]
  E --> F[A small k favours the heap]
```

</details>

## Where to read next

- [Why a min heap of size k](../explanations/kl-heap.md)
- [How a partition finds the place](../explanations/kl-partition.md)
- [The row that teaches the selection](../notes/07-kth-largest-element.md)
