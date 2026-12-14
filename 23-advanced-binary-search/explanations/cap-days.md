# Why the greedy fill is exact

## The pass

A candidate capacity is tested by walking the packages once. Keep a running load for the current day, and when the next package would take it past the capacity, close the day and start a new one with that package. The count of days at the end is what the candidate needs.

## Why filling early is safe

The packages keep their order, so a day can only take a prefix of what is left. Filling each day as far as the capacity allows therefore pushes every later package as early as it can go, and no other split of the same packages can use fewer days: any split that works can be rewritten from the left into the greedy one without opening an extra day.

That is what makes the count a decision. It is not a lower bound or an estimate that happens to be tight; it is the fewest days any split needs, so comparing it with the days available settles the candidate.

## The package that does not fit

A package heavier than the candidate cannot be shipped at all, because it cannot be split across two days. The pass has to refuse it before it fills anything, otherwise it opens a day for that package and reports a count that looks feasible while no split exists.

## The comparison

The load is compared with the capacity including the next package, not against the capacity alone. A package that exactly fills a day closes it and the next package opens a new day, which is the same count either way, but writing the test as a strict greater than keeps the boundary from drifting.

![Diagram: the greedy fill](../diagrams/cap-days.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Walk the packages] --> B[Add to the day load]
    B --> C{Would it overflow?}
    C -->|no| D[Keep it in this day]
    C -->|yes| E[Close the day, start a new one]
    D --> F[Next package]
    E --> F
    F --> G[Count the days]
```

</details>

## Where to read next

- [Where the two ends of the range come from](cap-bounds.md)
- [Three readings of one monotone test](../comparisons/cap-forms.md)
- [The practice route](../problem-sets/cap-practice.md)
- [Chapter 23](../README.md)
