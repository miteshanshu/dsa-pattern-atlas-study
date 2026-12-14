[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# One cursor per array

## The front of each array is all the heap needs

Every array is sorted, so the smallest value not yet taken from an array is its front, and nothing behind a front can be smaller than that front. The smallest value of the whole merge is therefore the smallest of the fronts.

So the heap holds one entry per array and never a value behind a front. Each entry carries the front value, the array it belongs to, and how far that array has been read, which is the same cursor the previous row used for lists.

## What happens to each value

| Moment | What happens | What it costs |
| --- | --- | --- |
| the heap is filled | the first value of every array is pushed | one walk up each |
| a value is taken | the root is written into the answer | nothing |
| that array has more | its next value replaces the root | one walk down |
| that array is finished | the last cursor fills the hole | one walk down |

The heap never holds more entries than there are arrays, so the walk down is bounded by the logarithm of the number of arrays and not by the number of values.

## The lesson arrays by hand

The fronts are 1, 2 and 3, so the root is 1 and the first array moves on to 4. Then the fronts are 4, 2 and 3, the root is 2, and the second array moves on to 5. Nine values are taken, so nine values enter the heap, and the merge makes fifteen comparisons to place them.

![Diagram: the heap of cursors](../diagrams/ma-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One cursor per array] --> B[The cursor names the array and the place]
  B --> C[A min heap holds the fronts]
  C --> D[Take the root and advance that cursor]
  D --> E[Write the value into the answer]
  E --> F[A finished array leaves the heap]
```

</details>

## Where to read next

- [The tournament of pairs](ma-tournament.md)
- [Heap, tournament or a sort](../comparisons/ma-forms.md)
- [The row that teaches the reading](../notes/12-merge-k-sorted-arrays.md)
