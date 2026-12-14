[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap, pair merge or a sort

## The three ways to one merged run

| Way | Extra space | Work |
| --- | --- | --- |
| sort every value again | the whole input | the count times the logarithm of the count |
| merge two lists at a time | one growing list | the count times the logarithm of the lists |
| one heap of cursors | one entry per list | the count times the logarithm of the lists |

The sort throws away the fact that every list is already sorted. The other two use it, and the heap uses it with the smaller constant and without an intermediate copy.

## When each reading is the right one

A sort is right when the lists are not sorted, or when the values fit in memory and nothing else is known about them. A pair merge is right when there are two lists, or a handful of short ones, where a heap would only add bookkeeping. A heap of cursors is right when the lists are many, long, or read one at a time from somewhere slow.

| Question | Reading |
| --- | --- |
| two sorted lists | a pair merge |
| eight long sorted lists | a heap of cursors |
| lists read from disk one page at a time | a heap of cursors |
| unsorted values | a sort |

## The number of lists decides

The heap's repair walks the logarithm of the number of lists, so more lists cost more per step but the step count stays at one per value. The pair reading multiplies the value count by the number of rounds, so its total grows with the number of lists rather than with its logarithm.

On the lesson run of a thousand values in eight lists the heap made 4005 comparisons and the pair reading touched 4375 values, so the heap is ahead even at eight lists.

![Diagram: three ways to one merged run](../diagrams/mk-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort every value again] --> B[Merge two lists at a time]
  B --> C[Keep one cursor per list in a min heap]
  C --> D[A few short lists favour the pair merge]
  D --> E[Many long lists favour the heap]
```

</details>

## Where to read next

- [One cursor per list](../explanations/mk-cursors.md)
- [Why merging two at a time costs more](../explanations/mk-pairwise.md)
- [The row that teaches the reading](../notes/11-merge-k-sorted-lists.md)
