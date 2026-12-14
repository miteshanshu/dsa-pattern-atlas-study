# Where the two ends of the range come from

## The floor

The floor is the largest single element. An element cannot be split between two pieces, so a limit below it can never place that element, whatever the number of pieces. The row starts its search there rather than at zero, because every limit below it is impossible for a reason the search does not need to rediscover.

## The ceiling

The ceiling is the total sum. One piece can always take everything at that limit, so the search never needs to look above it. At the floor the pieces equal the number of elements, and at the ceiling they equal one.

## The impossible case

More pieces than elements has no cut at all, because every piece must hold at least one element. The row refuses that case before the search starts rather than letting the walk return a limit that no cut reaches.

## The middle

The middle is the low end plus half the difference, which cannot overflow where the sum of the ends could. The search keeps the last passing limit while it moves down and one step past the bottom as its sentinel, so the answer is the smallest feasible limit rather than the first one the walk happens to test.

![Diagram: the two bounds](../diagrams/sp-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two ends] --> B[Floor: largest element]
    B --> C[Ceiling: total sum]
    C --> D[Middle: low plus half the gap]
    D --> E[Keep the last one that passes]
    E --> F[Sentinel one step below]
    F --> G[The smallest feasible limit]
```

</details>

## Where to read next

- [Why the piece count is exact](sp-pieces.md)
- [Three readings of one monotone test](../comparisons/sp-forms.md)
- [The practice route](../problem-sets/sp-practice.md)
- [Chapter 23](../README.md)
