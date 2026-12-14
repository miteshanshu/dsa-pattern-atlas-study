# 6. Meeting Rooms I

## The problem in one line

Sort the meetings on the left end and check each one against the one before it: a meeting that starts no later than the previous one ends means the room cannot take them all.

## The test

Sorting puts every meeting that could share a point with the current one next to it, so one comparison per neighbour decides the whole question. Nothing further has to be compared, because the list is sorted: a meeting that does not reach back to its neighbour cannot reach back past it either.

The row uses closed intervals, so two meetings that meet at one point cannot both use the room.

## On the lesson runs

The lesson is 0 to 30, 5 to 10 and 15 to 20. Sorted on the left end they are already in order. The first pair shares a point because 5 is not past 30, so the answer is that they overlap; the count of sharing pairs is two, because 15 to 20 also sits inside 0 to 30, and the depth at any point is two.

Meetings 7 to 10 and 2 to 4 do not overlap once sorted, and their depth is one. Meetings 1 to 5 and 5 to 8 share the point 5, so under the closed convention they overlap and the depth there is two. Three copies of 1 to 3 share every point, which is three pairs and a depth of three. An empty list overlaps nowhere and has depth zero.

## The code

```java
    /** Whether any two closed intervals in the list share a point. */
    public static boolean anyOverlap(int[][] intervals) {
        int[][] sorted = sortedByStart(intervals);
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= sorted[i - 1][1]) {
                return true;
            }
        }
        return false;
    }
```

## What it costs

The sort dominates, so the time is that of sorting the list and the check after it is one pass. The extra space is the sorted copy, and the input list is left alone.

## What the test does not answer

The test says whether anything overlaps, not how deep the sharing goes. Depth is a different reading: it changes only where an interval opens or closes, so it is a sweep over the boundaries rather than a walk over the intervals. The row keeps both, and the slot totals show the sweep written as a difference array.

## Where to read next

- [Practice](../problem-sets/ovl-practice.md)
- [The ledger](../worked-examples/ovl-ledger.md)
- [Sorted overlap detection](../../patterns/sorted-overlap-detection.md), the guide this row writes
- [Chapter 22](../README.md)

![Diagram: Meeting Rooms I](../diagrams/06-meeting-rooms-i.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[Compare with the one before]
    B --> C[Starts no later than it ends]
    C --> D[The room cannot take them all]
```

</details>
