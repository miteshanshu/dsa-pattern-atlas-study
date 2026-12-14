# Where the two ends of the range come from

## The floor

The search starts at the earliest bloom day in the garden. Nothing can be picked before the first flower opens, so no smaller day can be the answer, and starting below it would only add days that are impossible for a reason the statement already gives.

The floor is not zero and it is not one: the bloom days are given and the first of them is the first day anything can happen.

## The ceiling

The search ends at the latest bloom day, when every position in the garden is open. That day is always feasible when the garden is large enough, because the whole garden is then one run and it holds the length divided by the bouquet size, which is the most the garden can ever give.

A ceiling that is known to work is what lets the walk return a real day instead of a sentinel: if the latest day failed, the answer would not exist.

## The refusal that comes before the range

If the bouquets asked for need more flowers than the garden holds, every day fails and the walk would return the ceiling as if it worked. So the row multiplies the bouquets by the bouquet size first, in a long, and answers minus one when the product passes the garden's length.

That check is also the only place the two numbers are multiplied, and a million bouquets of a hundred thousand flowers each is a product an int cannot hold.

## The same two ends in the second practice problem

The grid problem searches an effort instead of a day, and its range runs from zero to the tallest height in the grid. Zero is the floor because a route whose steps are all level has no effort at all, and the tallest height is the ceiling because no step can be larger than the difference between two heights in the grid.

The refusal has no counterpart there: a grid always has a path from one corner to the other when every step is allowed, so the ceiling always passes. The row's own problem needs the refusal because a garden can simply be too small.

![Diagram: the two ends of the range](../diagrams/mb-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Floor: first bloom] --> B[Ceiling: last bloom]
    B --> C{Enough flowers?}
    C -->|no| D[Answer minus one]
    C -->|yes| E[Search the days]
    E --> F[The fewest day that fits]
```

</details>

## Where to read next

- [Why the run count is exact](mb-runs.md)
- [Three readings of one monotone test](../comparisons/mb-forms.md)
- [Minimum days to make bouquets](../notes/11-minimum-days-to-make-bouquets.md)
- [Chapter 23](../README.md)
