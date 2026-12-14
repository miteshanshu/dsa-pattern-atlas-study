[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap, tournament or a sort

## The three ways to one merged array

| Way | Extra space | Work |
| --- | --- | --- |
| sort every value again | the whole input | the count times the logarithm of the count |
| merge pairs round by round | one array per round | the count times the logarithm of the arrays |
| one heap of cursors | one entry per array | the count times the logarithm of the arrays |

The sort throws away the fact that every array is already sorted. The other two use it, and the tournament is the cheaper of the two when everything is in memory.

## When each reading is the right one

A sort is right when the arrays are not sorted, or when nothing else is known about them. A tournament is right when every array is in memory, may be copied, and the count is known in advance. A heap of cursors is right when the arrays arrive one at a time, when they are read from somewhere slow, or when copying them is not allowed.

| Question | Reading |
| --- | --- |
| eight sorted arrays in memory | a tournament |
| sorted streams arriving one at a time | a heap of cursors |
| one merged array with no second copy | a heap of cursors |
| unsorted values | a sort |

## The number of arrays decides the constant

Both readings cost the values times the logarithm of the number of arrays, so neither wins on the bound. The heap pays a repair on every value and the tournament pays a copy on every round, and which of those is dearer depends on the machine and on whether the input may be copied.

On the lesson run of a thousand values in eight arrays the tournament made 2985 comparisons and the heap 3948, so on arrays in memory the pairs are ahead.

![Diagram: three ways to one merged array](../diagrams/ma-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort every value again] --> B[Merge two arrays at a time, in order]
  B --> C[Merge pairs round by round]
  C --> D[Keep one cursor per array in a min heap]
  D --> E[Streams and many arrays favour the heap]
  E --> F[Arrays in memory favour the pairs]
```

</details>

## Where to read next

- [One cursor per array](../explanations/ma-heap.md)
- [The tournament of pairs](../explanations/ma-tournament.md)
- [The row that teaches the reading](../notes/12-merge-k-sorted-arrays.md)
