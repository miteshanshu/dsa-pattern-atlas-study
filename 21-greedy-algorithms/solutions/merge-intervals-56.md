# 56. Merge Intervals

## The statement

Given a list of intervals, merge every pair that overlaps and return the list of merged intervals.

## Hints

1. Sort on the left end, so an interval that could join the current one comes next.
2. Carry the current interval and grow its end when the next one starts at or before that end.
3. Push the current interval when the next one starts after it, and push the last one after the loop.

## The solution

```java
    /** The merged intervals, sorted on the left end. */
    public static int[][] merge(int[][] intervals) {
        return MergeIntervals.merge(intervals);
    }
```

## What it costs

One sort and one pass, so the time is that of the sort and the extra space is the output list.

## On the official examples

- [1, 3], [2, 6], [8, 10] and [15, 18] merge to [1, 6], [8, 10] and [15, 18].
- [1, 4] and [4, 5] merge to [1, 5], because 4 is shared.

## Why the end is a maximum

An interval that starts inside the current one may reach further right, so the end has to take the larger of the two. Taking the last value seen would lose the far end of an outer interval that came first.

![Diagram: merging intervals](../diagrams/mrg-solution-56.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[Carry the current interval]
    B --> C[Next starts at or before the end]
    C --> D[End becomes the larger]
    D --> E[Otherwise push and carry the next]
```

</details>
