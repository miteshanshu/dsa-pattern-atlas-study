# Where the two ends of the range come from

## The floor

The floor is the heaviest single package. A package cannot be split between two days, so a capacity below it can never ship that package, whatever the days available. The row starts its search there rather than at one, because every capacity below it is impossible for a reason the search does not need to rediscover.

This is the opposite of the rate row before it, where the floor was one: there a pile could be eaten over several hours, so a small rate was only slow. Here the unit is indivisible, so the floor is set by the heaviest unit.

## The ceiling

The ceiling is the total weight. One day can always take everything at that capacity, so the search never needs to look above it. At the floor the days equal the number of packages, and at the ceiling they equal one.

## The impossible case

More days than packages has no capacity at all, because every day must carry at least one package. The row refuses that case before the search starts rather than letting the walk return a capacity that no schedule reaches.

## The middle

The middle is the low end plus half the difference, which cannot overflow where the sum of the ends could. The search keeps the last passing capacity while it moves down and one step past the bottom as its sentinel, so the answer is the smallest feasible capacity rather than the first one the walk happens to test.

![Diagram: the two bounds](../diagrams/cap-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two ends] --> B[Floor: heaviest package]
    B --> C[Ceiling: total weight]
    C --> D[Middle: low plus half the gap]
    D --> E[Keep the last one that passes]
    E --> F[Sentinel one step below]
    F --> G[The smallest feasible capacity]
```

</details>

## Where to read next

- [Why the greedy fill is exact](cap-days.md)
- [Three readings of one monotone test](../comparisons/cap-forms.md)
- [The practice route](../problem-sets/cap-practice.md)
- [Chapter 23](../README.md)
