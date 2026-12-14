# Practice

## What the row practises

The row's own problem is a timetable count, and the two practice problems carry its structure in another setting: two sorted sequences walked with one pointer each, filling an answer from the end so nothing still to be read is overwritten.

## 88. Merge Sorted Array

Two sorted arrays, with the first holding room for both, merged in place.

Hints:

1. Writing from the front overwrites values still to be read.
2. The largest value still unplaced is at one of the two ends.
3. Fill from the back, taking the larger end each time.

[The solution](../solutions/merge-sorted-array-88.md)

## 977. Squares of a Sorted Array

A sorted array of integers, returned as the sorted squares of its values.

Hints:

1. Squaring loses the order, because a large negative becomes a large positive.
2. The largest square is at one of the two ends.
3. Fill the answer from the back, taking the larger square each time.

[The solution](../solutions/squares-of-a-sorted-array-977.md)

## What the two share with the row

Both walk two positions with one pointer each and never rescan, which is the pointer reading of this row with the two ends of one array standing in for the arrivals and the departures.

## Where to read next

- [The lesson](../notes/08-minimum-platforms.md)
- [The ledger](../worked-examples/plt-ledger.md)

![Diagram: the practice](../diagrams/plt-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[88: fill from the back] --> B[977: fill from the back]
    B[977: fill from the back] --> C[One pointer at each end]
    C[One pointer at each end] --> D[Nothing is overwritten]
```

</details>
