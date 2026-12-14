[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The fewest points that touch every interval

## The question

A second problem uses the same intervals and asks something else: the fewest points that every interval contains. Each interval is closed, so a point at its start or at its end is inside it, and one point may serve many intervals at once if they all contain it.

## Why the earliest end is safe again

Sort the intervals by their end and place a point at the end of the first one. That point is inside the first interval, because an interval contains its own end. Every interval that comes later ends at or after it, so an interval is served exactly when it starts at or before the point: if it starts after, the point is behind it and it needs its own.

So the pass is one comparison per interval: `start > lastPoint` means place a point at this interval's end, and otherwise the last point already covers it. Nothing else changes, and the reading is again one sort and one remembered value.

## Why placing the point at the end is the right choice

A point that serves an interval can be anywhere inside it. Placing it at the interval's end is the choice that reaches furthest to the right, so it serves every interval that starts before it and ends after it, which is the largest set any single point could serve at that moment. Placing it earlier would serve strictly fewer of the intervals still to come, never more. That is the same exchange argument as the previous page with the direction made explicit: the rule's choice can replace any other choice without losing an interval.

## The boundary runs the other way here

This problem's boundary is the opposite of the removal problem's. The removal problem says intervals that only touch are not overlapping, so a shared endpoint lets both stay. This one says an arrow inside the interval bursts it, and an interval contains its own endpoints, so an arrow at a shared endpoint bursts both: the pair `[1, 2]` and `[2, 3]` takes one point here and keeps both intervals there.

The two verdicts are not a contradiction. They are the same sort with two different questions asked of it, and each question fixes its own comparison. The arrow problem uses `start > lastPoint`, which is strict; the removal problem uses `start >= lastEnd`, which is not. Writing either comparison the other way round gives a wrong count on a list of intervals that touch.

## On the lesson runs

The lesson balloons are `[10, 16]`, `[2, 8]`, `[1, 6]` and `[7, 12]`. Sorted by their ends they are `[1, 6]`, `[7, 12]`, `[2, 8]` and `[10, 16]`. The first places a point at 6, `[7, 12]` starts after it and places one at 12, `[2, 8]` starts before 12 and is already covered, and `[10, 16]` starts before 12 and is covered too, so the answer is 2.

Four balloons that do not touch at all need four points, one each, and four balloons that chain end to start, `[1, 2]`, `[2, 3]`, `[3, 4]` and `[4, 5]`, need two, because the first point at 2 serves the first two and the next point at 4 serves the last two. A thousand intervals take 340 points in 1000 steps, one look each.

![Diagram: A point at each end the last point misses](../diagrams/mno-stabbing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the intervals by their end] --> B[Place a point at the first end]
  B[Place a point at the first end] --> C[A start past the point needs its own]
  C[A start past the point needs its own] --> D[The point goes at that end]
  D[The point goes at that end] --> E[Count the points placed]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/03-maximum-non-overlapping-intervals.md)
- [Why the removal count is a subtraction](mno-removals.md)
- [The three questions and the boundary](../comparisons/mno-forms.md)
- [Minimum Number of Arrows to Burst Balloons](../solutions/minimum-number-of-arrows-to-burst-balloons-452.md)
- [Sort by Ending Time](../../patterns/sort-by-ending-time.md)
