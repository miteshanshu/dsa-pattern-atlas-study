[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap, partition or a full sort

## The three ways to the kth smallest

| Way | Extra space | Work |
| --- | --- | --- |
| sort the array | a copy or none | the count times the logarithm |
| max heap of size k | k values | the count times the logarithm of k |
| partition | none | about twice the count on average |

All three give the same answer, and the choice is about what is already true of the input and what else is wanted.

## When each reading is the right one

A full sort is right when the whole order is wanted anyway, or when the array must not change. A heap of size k is right when k is small and the values arrive one at a time, which is the case a matrix read row by row or a stream gives. A partition is right when the array is already in memory, can be rearranged, and only one answer is wanted.

| Question | Reading |
| --- | --- |
| the whole order is wanted | a sort |
| values arrive over time | a heap of size k |
| one answer from an array in memory | a partition |
| a sorted matrix read as a stream | a heap of size k |

## What each one gives up

The heap reading gives up everything except the k values it keeps, so it cannot report a second answer without being told to keep more. The partition reading rearranges the array and its bound holds only on average, because a bad pivot sequence costs the count squared. The sort gives up time for order.

On a thousand random values with a k of ten, the heap made 1214 comparisons and the partition 2571, so a tiny k is where the heap is clearly the better reading. With a k near half the count the two are much closer, and the partition's advantage in space decides.

![Diagram: three ways to the same value](../diagrams/ks-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the whole array] --> B[Read the place and stop]
  B --> C[Keep a max heap of k values]
  C --> D[Its root is the answer]
  D --> E[Partition and keep one side]
  E --> F[A small k favours the heap]
```

</details>

## Where to read next

- [Why a max heap of size k](../explanations/ks-maxheap.md)
- [The median is a selection](../explanations/ks-median.md)
- [The row that teaches the selection](../notes/08-kth-smallest-element.md)
