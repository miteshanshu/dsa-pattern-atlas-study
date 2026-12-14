# Where the two ends of the range come from

## The floor

The floor is one unit per hour. A rate below the largest pile is still a real candidate, because a pile can be eaten over several hours, so the only rates that cannot work are zero and below. This is the opposite of the packing rows, where the floor was the heaviest single item because an item could not be split; here nothing is split, the hours are, so the floor drops to one.

## The ceiling

The ceiling is the largest pile. At that rate every pile costs exactly one hour, so the whole row costs as many hours as there are piles, which is the least any rate can cost. A larger rate would finish no sooner, so the largest pile is where the range ends.

## The impossible case

Fewer hours than piles cannot be done at any rate, because every pile costs at least one hour. The row refuses that case before the search starts rather than letting the search return a rate that no schedule reaches. The same shape appears in the practice problems, where the number of units that must be produced sets a floor on the time before any search.

## The middle

The middle is the low end plus half the difference, which cannot overflow where the sum of the ends could. The search keeps the last passing rate while it moves down and one step past the bottom as its sentinel, so the answer is the smallest feasible rate rather than the first one the walk happens to test.

![Diagram: the two bounds](../diagrams/ke-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two ends] --> B[Floor: rate one]
    B --> C[Ceiling: the largest pile]
    C --> D[Middle: low plus half the gap]
    D --> E[Keep the last one that passes]
    E --> F[Sentinel one step below]
    F --> G[The smallest feasible rate]
```

</details>

## Where to read next

- [Why the ceiling count is exact](ke-hours.md)
- [Three readings of one monotone test](../comparisons/ke-forms.md)
- [The practice route](../problem-sets/ke-practice.md)
- [Chapter 23](../README.md)
