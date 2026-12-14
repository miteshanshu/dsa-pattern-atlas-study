# Practice

The row's own problem is Non-Overlapping Intervals, which the row teaches through its own class and demo. The practice below is the same reading checked on two problems where the sorting decides the answer.

## 1288 Remove Covered Intervals

An interval is covered when another interval starts at or before it and ends at or after it. The question is how many intervals are left after the covered ones are removed.

1. Sort on the left end ascending, and on the right end descending for equal left ends, so a covering interval is always handled before the one it covers.
2. Carry the largest right end seen so far.
3. Count an interval as kept when its right end is larger than that maximum, and raise the maximum.

This is the row's reading with the comparison on the other side: instead of keeping what ends soonest, it keeps what reaches furthest.

[Hints and the solution](../solutions/remove-covered-intervals-1288.md)

## 757 Set Intersection Size At Least Two

Every interval must hold at least two chosen points, and the question is how few points will do.

1. Sort on the right end, so each interval is handled after every interval that ends before it.
2. Count how many chosen points already fall inside the current interval.
3. Add the largest points still needed, which are the interval's own right end and the values just below it.

This is the same reading again, with the state widened from one point to two, and the choice made from the right end because that is the end that helps the intervals that come later.

[Hints and the solution](../solutions/set-intersection-size-at-least-two-757.md)

## What the two add

Both are one sorted scan with a small state: a maximum right end in the first, the last two chosen points in the second. Both are checked against a second implementation: the count against a pairwise comparison, and the points against a subset search over the candidate points.

![Diagram: the practice route](../diagrams/nov-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One sorted scan] --> B[1288 keeps the furthest]
    B --> C[757 picks two points]
    C --> D[Both checked by a second reading]
```

</details>
