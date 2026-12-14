[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 3. Maximum Non-Overlapping Intervals

## The problem in one line

Intervals that only touch do not overlap, so the most intervals a list can keep is the most that do not clash, and sorting by the time each one ends and keeping every interval whose start is at or after the last kept end answers it; the fewest intervals to remove is what is left over.

## The two readings

| Reading | Keeps | Work |
| --- | --- | --- |
| a sort and one end | the end of the last interval kept | intervals times log of intervals |
| a sort and one point | the point placed last | intervals times log of intervals |

The first reading sorts by the end and walks the list once, keeping an interval whenever its start is at or after the end of the last one kept. The second sorts by the same key and places a point at the end of every interval its last point misses, which is the fewest points that touch every interval.

## On the lesson runs

| Case | Kept | Removed |
| --- | --- | --- |
| the lesson intervals | 3 | 1 |
| a touching pair | 2 | 0 |
| three copies of one interval | 1 | 2 |
| a nested pair | 1 | 1 |

| Case | Steps |
| --- | --- |
| the lesson intervals | 4 |
| a touching pair | 2 |
| three copies of one interval | 3 |
| a nested pair | 2 |
| a thousand intervals | 1000 |

A step is one interval the reading looked at, so the steps are the intervals in the list. The lesson list is `[1, 2]`, `[2, 3]`, `[3, 4]` and `[1, 3]`: the first three touch end to start and all stay, and `[1, 3]` is the one that goes, because it runs through the first three.

The touching pair is the whole point of the row. `[1, 2]` and `[2, 3]` share the point 2, and the problem says intervals that only touch are not overlapping, so both stay and nothing is removed. A rule written with a strict comparison would remove one of them and be wrong here, which is why the comparison is written as at or after.

The nested pair is the other shape worth seeing: `[1, 10]` runs through `[2, 3]`, so only one of the two stays, and the one that stays is the smaller, because it ends earlier and leaves more room.

## The code

```java
    /** Sorts by the end and keeps every interval that starts at or after the last kept end. */
    public static Run keep(int[][] intervals) {
        int[][] byEnd = intervals.clone();
        Arrays.sort(byEnd, (one, other) -> Integer.compare(one[1], other[1]));
        long lastEnd = Long.MIN_VALUE;
        int kept = 0;
        int steps = 0;
        for (int[] interval : byEnd) {
            steps++;
            if (interval[0] >= lastEnd) {
                kept++;
                lastEnd = interval[1];
            }
        }
        return new Run(kept, steps);
    }

    /** How many intervals have to go so the rest do not overlap. */
    public static int removals(int[][] intervals) {
        return intervals.length - keep(intervals).value();
    }
```

## What it costs

The sort costs the intervals times the logarithm of the intervals, and the pass after it is one look per interval, so the whole reading is the sort. Nothing is allocated beyond a copy of the input, because the reading only remembers one end. The stabbing reading has exactly the same shape and the same cost: one sort, one point remembered, one look per interval.

![Diagram: Sort by the end and keep what fits](../diagrams/03-maximum-non-overlapping-intervals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the intervals by their end] --> B[Keep what starts at or after the last end]
  B[Keep what starts at or after the last end] --> C[Touching is not a clash]
  C[Touching is not a clash] --> D[The rest is the removal count]
```

</details>

## Where to read next

- [Why the removal count is a subtraction](../explanations/mno-removals.md)
- [The fewest points that touch every interval](../explanations/mno-stabbing.md)
- [The three questions and the boundary](../comparisons/mno-forms.md)
- [The ledger of this row](../worked-examples/mno-ledger.md)
- [Practice route: removals and arrows](../problem-sets/mno-practice.md)
- [Sort by Ending Time](../../patterns/sort-by-ending-time.md)
