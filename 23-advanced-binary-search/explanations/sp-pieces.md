# Why the piece count is exact

## The pass

A candidate limit is tested by walking the array once. Keep a running sum for the current piece, and when the next element would take it past the limit, close the piece and start a new one with that element. The number of pieces at the end is what the candidate needs.

## Why cutting early is safe

The array keeps its order, so a piece can only be a run of consecutive elements. Filling each piece as far as the limit allows therefore pushes every later element as early as it can go, and no other cut into the same number of pieces does better: any cut that keeps every piece within the limit can be rewritten from the left into the greedy one without opening an extra piece.

That is what makes the count a decision rather than a bound. It is the fewest pieces any cut needs at that limit, so comparing it with the number of pieces allowed settles the candidate.

## The element that does not fit

An element larger than the candidate cannot be placed at all, because an element cannot be split between two pieces. The pass has to refuse it before it fills anything, otherwise it opens a piece for that element and reports a count that looks feasible while no cut exists.

## The comparison

The running sum is compared with the limit including the next element, not against the limit alone. An element that exactly fills a piece closes it and the next one opens a new piece, which is the same count either way, but writing the test as a strict greater than keeps the boundary from drifting.

![Diagram: the piece count](../diagrams/sp-pieces.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Walk the array] --> B[Add to the piece sum]
    B --> C{Would it overflow?}
    C -->|no| D[Keep it in this piece]
    C -->|yes| E[Close the piece, start a new one]
    D --> F[Next element]
    E --> F
    F --> G[Count the pieces]
```

</details>

## Where to read next

- [Where the two ends of the range come from](sp-bounds.md)
- [Three readings of one monotone test](../comparisons/sp-forms.md)
- [The practice route](../problem-sets/sp-practice.md)
- [Chapter 23](../README.md)
