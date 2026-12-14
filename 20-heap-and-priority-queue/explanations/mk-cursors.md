[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# One cursor per list

## The front of each list is all the heap needs

Every list is sorted, so the smallest value not yet taken from a list is its front. The smallest value of the whole merge is therefore the smallest of the fronts, and nothing behind a front can be smaller than that front.

So the heap holds one entry per list and never a value behind a front. Each entry carries the value, which list it belongs to, and how far that list has been read.

## What happens to each value

| Moment | What happens | What it costs |
| --- | --- | --- |
| the heap is filled | the first value of every list is pushed | one walk up each |
| a value is taken | the root is written to the answer | nothing |
| that list has more | its next value replaces the root | one walk down |
| that list is finished | the last cursor fills the hole | one walk down |

The heap never holds more entries than there are lists, so the walk down is bounded by the logarithm of the number of lists and not by the number of values.

## The lesson lists by hand

The fronts are 1, 2 and 3, so the root is 1 and the first list moves on to 4. Then the fronts are 4, 2 and 3, the root is 2, and the second list moves on to 5. Nine values are taken, so nine values enter the heap in all, and the merge makes fifteen comparisons to place them.

![Diagram: the heap of cursors](../diagrams/mk-cursors.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One cursor per list] --> B[The cursor points at the untaken front]
  B --> C[A min heap holds the fronts]
  C --> D[The root is the smallest front]
  D --> E[Take it and advance its cursor]
  E --> F[Repair down over the fronts]
  F --> G[A finished list leaves the heap]
```

</details>

## Where to read next

- [Why merging two at a time costs more](mk-pairwise.md)
- [Heap, pair merge or a sort](../comparisons/mk-forms.md)
- [The row that teaches the reading](../notes/11-merge-k-sorted-lists.md)
