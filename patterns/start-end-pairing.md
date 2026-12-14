# Pairing a Start With an End

[Interval note](../22-intervals/notes/01-interval-representation.md) | [Practice](../22-intervals/problem-sets/sep-practice.md)

An interval is two numbers, a start and an end, and almost every question about intervals is a comparison of two of those numbers. This guide is the representation itself: how to read a pair, how to compare two pairs, and how to answer a collection's questions by sorting the starts and the ends apart.

![Diagram: pairing a start with an end](diagrams/start-end-pairing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Write each interval as a start and an end] --> B[Compare two pairs]
    B --> C[Sort starts and ends apart]
    C --> D[Pair them by position]
    D --> E[Read totals or pieces off the pairing]
```

</details>

[Editable source](diagrams/start-end-pairing.mmd).

## Recognition and preconditions

Use this representation when the input is genuinely a set of intervals: a start and an end with everything between them included. It does not fit a task with a start time and a duration, which has to be turned into an end first, and it does not fit a pair of unrelated numbers.

Decide the convention before writing any code. Closed intervals include both ends, so 1 to 3 and 3 to 5 meet at 3; half-open intervals include the start and exclude the end, so they do not meet. Every comparison in this guide is written for closed intervals, and the changes for the other convention are stated where they occur.

## The comparisons

Two intervals share a point exactly when the later start is not past the earlier end. The shared length is the earlier end minus the later start plus one, floored at zero, and the plus one is the closed convention. One interval contains another when its start is at most the other's start and its end is at least the other's end.

The three comparisons are not interchangeable. Overlap is implied by containment but does not imply it, and a program that tests containment where it meant overlap is right on the nested cases and wrong on the crossing ones.

## Template implementation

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

The method belongs to [IntervalPairs](../22-intervals/src/main/java/atlas/intervals/IntervalPairs.java); the overlap, containment and shared-length comparisons and the marking check live beside it, and the row's tests keep them equal.

## Cost

Sorting the starts and sorting the ends is O(n log n), and the pass that follows is O(n). The extra space is the two arrays. Marking every point costs time proportional to the range and is the check, not the reading.

## When it fails

A task with a duration rather than an end needs the end computed first. Intervals with weights, or with a maximum count of overlaps allowed, need more than the representation: they need a sweep or a table. And a problem that asks which piece covers a point needs the merged pieces, not just their total.

## Edge cases and mistakes

An interval of one point is still an interval, and its size is one. Two intervals that meet at a point overlap under the closed convention. A collection with no intervals covers nothing, and a collection of one covers its own size. The mistake to watch for is a shared length that goes negative when the intervals are apart, which then subtracts from a total and inflates an answer.

## Revision and practice

Say the convention first, then the comparison, then the cost. Use the row's [note](../22-intervals/notes/01-interval-representation.md) for the worked collections and the [practice page](../22-intervals/problem-sets/sep-practice.md) for a free-day count and a two-event conflict.
