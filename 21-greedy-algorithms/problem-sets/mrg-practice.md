# Practice

The row's own problem is Insert / Merge Intervals, which the row teaches through its own class and demo. The practice below is the same reading on the two problems that carry its name.

## 56 Merge Intervals

Given a list of intervals, merge every pair that overlaps and return the merged list.

1. Sort on the left end, so intervals that could join are next to each other.
2. Carry the current interval and grow its end when the next one starts at or before that end.
3. Finish the current interval when the next one starts after it.

This is the row's own reading on the official contract, and the check is the point grid, which marks covered half steps and reads the runs back.

[Hints and the solution](../solutions/merge-intervals-56.md)

## 57 Insert Interval

Given a sorted list of non-overlapping intervals and one new interval, insert it and merge whatever it touches.

1. Copy every interval that ends before the new one starts.
2. Absorb every interval that starts before the growing end, taking the minimum on the left and the maximum on the right.
3. Copy the rest.

This is the row's second reading: no sort at all, because the list is already sorted, and three stretches found in one pass.

[Hints and the solution](../solutions/insert-interval-57.md)

## What the two add

Both are one sorted scan over a list that is already in order. Both are checked against a second reading: the merge against the point grid, and the insert against appending the interval and merging the whole list again.

![Diagram: the practice route](../diagrams/mrg-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One sorted scan] --> B[56 merges the whole list]
    B --> C[57 inserts one interval]
    C --> D[Both checked by a second reading]
```

</details>
