# Where the two ends of the range come from

## The floor

The floor is the longest single board. A board is indivisible, so no candidate below it can finish that board, and every candidate below it is infeasible for a reason that no split can repair. Starting the range there skips the halvings that would otherwise be spent on candidates that cannot work, which is the same reason the sixth row starts at the heaviest book rather than at zero.

## The ceiling

The ceiling is the total of the row, because one painter can always take everything and finish by then. Both ends come out of one pass over the input, so finding the range costs nothing beyond the scan the search already needs.

## The middle

The middle is the low end plus half the difference, not the average of the two ends. The difference is what fits in the type when the ends are large, so this form cannot overflow where the sum of the ends would. The row keeps the last passing candidate while it moves down and one step past the bottom as its sentinel, so the answer is the smallest feasible time rather than the first one the walk happens to test.

## The impossible case

More painters than boards has no split at all, because no painter may be skipped and every painter takes at least one board. The row refuses that case before the search starts rather than letting the search return a number that no split reaches. The same shape appears in the second practice problem, where the trains cannot leave before the hour is up: there the refusal is a comparison of the number of rides with the hours available, and it also happens before any search.

## The two rate problems

The first practice problem searches a time, so its floor is one unit of time and its ceiling is the fastest bus's single trip multiplied by the trips required, which is a product of two numbers that both fit in an int but not their product. The second searches a speed, so its floor is one kilometre per hour and its ceiling is the largest answer the statement allows. Both keep the same halving walk; only the test and the range change.

![Diagram: the two bounds](../diagrams/pp-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two ends] --> B[Floor: the longest board]
    B --> C[Ceiling: the whole row]
    C --> D[Middle: low plus half the gap]
    D --> E[Keep the last one that passes]
    E --> F[Sentinel one step below]
    F --> G[The smallest feasible time]
```

</details>

## Where to read next

- [Why the greedy run is exact](pp-pass.md)
- [Three readings of one monotone test](../comparisons/pp-forms.md)
- [The practice route](../problem-sets/pp-practice.md)
- [Chapter 23](../README.md)
