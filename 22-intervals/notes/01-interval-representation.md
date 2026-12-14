# 1. Interval Representation

## The problem in one line

Read an interval as a pair, a start and an end, and answer the questions that only those two numbers decide.

## The representation

An interval is two numbers, not a shape. Once it is written that way, every question about it is a comparison of two numbers: two intervals share a point when the later start is not past the earlier end, one interval sits inside another when both of its numbers do, and the number of points two intervals share is the earlier end minus the later start, floored at zero.

The convention matters more than it looks. The row uses closed intervals, where both ends are part of the interval, so 1 to 3 and 3 to 5 share the point 3 and are not separate. Under a half-open convention, 1 to 3 and 3 to 5 would be separate and the shared length would be zero. The tests in the row state which convention is in force by checking exactly that pair, because a program that mixes the two conventions is wrong on the boundary and right everywhere else, which is the hardest kind of wrong to notice.

A whole collection is handled by pairing the sorted starts with the sorted ends. Sort the starts, sort the ends, and the k-th smallest start with the k-th smallest end describe the k-th piece of the union: a run closes when the next start is past the current end, and the run's size is its end minus its start plus one. No merging into a list is needed to know how much the collection covers.

## On the lesson runs

The lesson is the intervals 1 to 3, 2 to 6 and 8 to 10. The first two overlap and cover 1 to 6, which is six points, and the third covers 8 to 10, which is three, so the union is nine points. Ten days minus nine covered days leaves one free day.

The pair 1 to 3 and 2 to 6 overlaps and shares two points, 2 and 3, and the first does not contain the second. The pair 2 to 6 and 6 to 8 touches at 6, so it overlaps and shares one point. The pair 2 to 6 and 7 to 9 has a gap, so it overlaps on nothing and shares nothing. Nested intervals 1 to 10, 2 to 4 and 5 to 6 cover ten points, not fifteen, because the small ones add nothing. No intervals cover nothing and leave every day free.

Two hundred random collections agree with marking every covered point.

## The code

The union size, which is the row's pairing rule:

```java
    /** How many points the whole collection covers, pairing the sorted starts with the sorted ends. */
    public static long unionLength(int[][] intervals) {
        int n = intervals.length;
        if (n == 0) {
            return 0L;
        }
        long[] starts = new long[n];
        long[] ends = new long[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        long total = 0;
        long runStart = starts[0];
        for (int i = 0; i < n; i++) {
            boolean last = i == n - 1;
            if (last || starts[i + 1] > ends[i]) {
                total += ends[i] - runStart + 1;
                if (!last) {
                    runStart = starts[i + 1];
                }
            }
        }
        return total;
    }
```

## What it costs

Sorting the starts and sorting the ends is O(n log n) for n intervals, and the single pass after that is O(n). The extra space is the two arrays of ends and starts. Marking every point costs time proportional to the number of points, which is only usable on small coordinates, and that is exactly why it is the check rather than the shipped reading.

## Where to read next

- [The overlap rules](../explanations/sep-overlap.md)
- [The union size by pairing](../explanations/sep-union.md)
- [The readings side by side](../comparisons/sep-forms.md)
- [The ledger](../worked-examples/sep-ledger.md)
- [Practice](../problem-sets/sep-practice.md)
- [Pairing a start with an end](../../patterns/start-end-pairing.md), this row's guide
- [Chapter 22](../README.md)

![Diagram: interval representation](../diagrams/01-interval-representation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Write the interval as two numbers] --> B[Compare starts and ends]
    B --> C[Overlap if the later start is not past the earlier end]
    C --> D[Sort starts and ends apart]
    D --> E[Pair them by position for the union]
```

</details>
