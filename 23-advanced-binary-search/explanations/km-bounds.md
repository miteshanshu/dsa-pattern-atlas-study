# Where the search can start and stop

## The range is two corners

The answer is one value of the matrix, so the smallest candidate worth testing is the top left corner, which is the smallest value of the matrix, and the largest is the bottom right corner, which is the largest. Every row rises to the right and every column rises downwards, so those two cells really are the extremes.

Starting at the corners rather than at zero and a large constant is what keeps the search short and what keeps the answer inside the matrix. A range that started below the smallest value would test candidates that no cell can hold, and the count at such a candidate is zero, which the search would then have to rule out one halving at a time.

## Both ends are values

The two ends of the range are values the matrix holds, and the answer is one of them or something between, so the search never needs a sentinel. That is the difference from the two rows before this one: a cut or a partition needed sentinels because a cut of zero had no value at all, while here every candidate is a number the search is willing to return.

## The two directions

The search keeps the smallest candidate whose count reaches k. When the count reaches k the candidate is at least the answer, so the search moves down and keeps the middle; when the count is short the candidate is below the answer, so the search moves up past it. The loop ends when the two ends meet, and the value they meet on is the answer.

Because the search keeps the middle when the count reaches k, it cannot pass the answer and then come back: the answer is always inside the range, and the range halves each time.

## A k that cannot be answered

A k of zero or a k larger than the number of cells has no answer, and the row refuses it before the search rather than returning a corner. The refusal matters because the count is monotone and a search for an impossible k would run to the top of the range and return the largest value, which would look like an answer.

![Diagram: Where the search can start and stop](../diagrams/km-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Top left corner] --> B[Guess a value]
    B --> C{Count reaches k?}
    C -->|yes| D[Keep it, search lower]
    C -->|no| E[Search higher]
    D --> F[Two ends meet]
    E --> F
```

</details>

## Where to read next

- [Kth smallest in a sorted matrix](../notes/16-kth-smallest-in-sorted-matrix.md)
- [The staircase count](km-walk.md)
- [Three shapes of one count](../comparisons/km-forms.md)
- [Chapter 23](../README.md)
