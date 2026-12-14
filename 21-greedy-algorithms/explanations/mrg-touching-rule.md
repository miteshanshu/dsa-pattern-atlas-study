# Why touching intervals merge here and not there

## The two rules

The previous row asked how many intervals fit without overlapping, and there a start equal to the last end was clear, so [1, 2] and [2, 3] both stayed. This row asks for the union of the intervals, and the union of two closed intervals that share an endpoint is one interval, so the same pair becomes [1, 3].

The comparison differs by one character and the answer differs by an interval. In the fitting row the kept interval was allowed to start at the last end; here the new interval is absorbed when it starts at or before the current end.

## Why the rule belongs to the question

An interval problem is a statement about a set of points, and the rule has to match the set the question names. Fitting counts intervals that do not share a point, so sharing one point is enough to exclude the pair. Merging builds the union, so sharing one point is enough to join the pair.

Neither rule is more correct than the other. Choosing the wrong one gives an answer that looks right on every case without a shared endpoint, which is why the row tests the touching case explicitly in both directions.

## What it changes in the scan

Absorbing on a shared endpoint means the end can only grow, and it grows to the larger of the two ends, because an interval that starts inside the current one may reach further right. That is why the scan takes a maximum rather than the last value it saw.

The lesson shows both halves: [1, 3] with [2, 6] grows to 6, and [1, 4] with [2, 3] stays at 4 because the inner interval reaches less far.

## The gap of one

Two intervals that are one apart, such as [0, 6] and [7, 9], are disjoint, and the merge keeps them apart. A reading that only marks whole points cannot see that gap, because 6 and 7 are adjacent integers, which is why the row's search marks half steps instead.

![Diagram: the touching rule](../diagrams/mrg-touching-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Start at or before the end] --> B[The two intervals share a point]
    B --> C[Their union is one interval]
    C --> D[So the end grows to the larger]
    D --> E[A gap of one keeps them apart]
```

</details>
