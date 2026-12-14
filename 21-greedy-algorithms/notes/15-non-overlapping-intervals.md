# 15. Non-Overlapping Intervals

## The problem in one line

Given a list of intervals, remove the fewest so that the ones left do not overlap, where two intervals that only touch, such as [1, 2] and [2, 3], do not overlap.

## The two readings

The first reading sorts on the right end and keeps an interval whenever it starts at or after the end of the last one kept. That is exact: among all intervals that start at or after the current point, the one that ends first leaves the most room for what follows, so no other choice can keep more.

The second reading sorts on the left end and counts overlaps directly. It carries the end of the current kept interval, and when the next interval starts before that end the two overlap, so one of them has to go and the cheaper one to drop is the one with the larger end. Pulling the carried end in to the smaller of the two is that choice written down, and it is the same count from the other side.

Both readings answer with removals. Keeping the most intervals is the same number read the other way round, because every interval is either kept or removed.

## On the lesson runs

The lesson is four intervals: [1, 2], [2, 3], [3, 4] and [1, 3]. Sorted on the right end they are [1, 2], [2, 3], [3, 4] and [1, 3], the first three are kept because each starts where the last one ended or later, and [1, 3] starts before 4, so it is the one removed. One removal, three kept, and the exhaustive search over every subset agrees.

Three copies of [1, 2] keep one and remove two, because no two of them can both stay.

Two touching intervals, [1, 2] and [2, 3], remove nothing: the second starts exactly where the first ended, and the row treats that as clear.

A long interval over three short ones, [1, 10] with [2, 3], [4, 5] and [6, 7], costs exactly one removal: the three short intervals stay and the long one goes. Removing the long one is cheaper than removing three.

A single interval removes nothing, and an empty list removes nothing.

Two hundred random sets of two to eight intervals agree with the exhaustive search on every one of them, and on a hundred generated intervals the two readings both answer 36 removals.

## The code

The first reading, which is the one the row is built around:

```java
    /** The fewest intervals to remove, by keeping the interval that ends first each time. */
    public static int erase(int[][] intervals) {
        int[][] sorted = byEnd(intervals);
        int kept = 0;
        int lastEnd = 0;
        for (int[] interval : sorted) {
            if (kept == 0 || interval[0] >= lastEnd) {
                kept++;
                lastEnd = interval[1];
            }
        }
        return intervals.length - kept;
    }
```

## What it costs

One sort on the right end, which is the only superlinear step, and one pass over the sorted list. The time is that of the sort, and the extra space is the copy the sort is made on, because the input is not reordered.

## Where to read next

- [Why the count is the same from either side](../explanations/nov-removals.md)
- [The touching rule and equal ends](../explanations/nov-touching-rule.md)
- [The three readings side by side](../comparisons/nov-forms.md)
- [The ledger](../worked-examples/nov-ledger.md)
- [Practice](../problem-sets/nov-practice.md)
- [Interval sorting](../../patterns/interval-sorting.md), the guide for this reading
- [Chapter 21](../README.md)

![Diagram: non-overlapping intervals](../diagrams/15-non-overlapping-intervals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the right end] --> B[Keep the first]
    B --> C[Next starts after the kept end]
    C --> D[Keep it and move the end]
    D --> E[Else count a removal]
    E --> F[Every interval kept or removed]
```

</details>
