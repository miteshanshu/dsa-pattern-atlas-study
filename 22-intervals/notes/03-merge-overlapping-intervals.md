# 3. Merge Overlapping Intervals

## The problem in one line

Sort on the left end and one pass turns a list of intervals into the fewest intervals that cover the same points: carry the open piece and absorb whatever starts before it ends.

## The scan

Sorting puts every interval that could join the current piece next to it, so the scan only compares the next start with the carried end. Absorbing costs nothing, because the union of two intervals that share a point is one interval and no later choice needs them apart. When the next start is past the carried end, no later interval can bridge the gap either, since the list is sorted, so the piece is finished and the next one begins.

The row uses closed intervals, so two intervals that meet at one point are one piece.

## On the lesson runs

The lesson is the intervals 1 to 3, 2 to 6, 8 to 10 and 15 to 18. Sorted on the left end they are already in order. The scan takes 1 to 3, absorbs 2 to 6 because 2 is not past 3 and extends the piece to 1 to 6, then closes it when 8 starts past 6. The union is three pieces, 1 to 6, 8 to 10 and 15 to 18, covering thirteen points.

Intervals 1 to 2, 2 to 3 and 4 to 5 give two pieces, because the first two meet at 2 and 4 starts past 3. Nested intervals 1 to 10, 2 to 3 and 4 to 5 collapse into one piece. Intervals 1 to 2, 4 to 5 and 7 to 8 stay three, and no intervals give none. Two hundred random collections agree with the repair reading.

## The code

```java
    /** The union as the fewest closed intervals, sorted on the left end and absorbed in one scan. */
    public static int[][] merge(int[][] intervals) {
        int[][] sorted = sortedByStart(intervals);
        List<int[]> out = new ArrayList<>();
        int[] current = null;
        for (int[] interval : sorted) {
            if (current == null) {
                current = new int[] {interval[0], interval[1]};
            } else if (interval[0] <= current[1]) {
                current[1] = Math.max(current[1], interval[1]);
            } else {
                out.add(current);
                current = new int[] {interval[0], interval[1]};
            }
        }
        if (current != null) {
            out.add(current);
        }
        return out.toArray(new int[0][]);
    }
```

## What it costs

The sort dominates, so the time is that of sorting the list, and the scan after it is linear. The extra space is the output list; the input list is left alone because the sort is made on a copy.

## What the scan does not do

The scan answers the union and nothing else. It does not answer how many intervals fit without sharing a point, which needs the right end instead, and it does not count how deep the overlaps go, which needs a depth reading.

Marking every covered point is not a check on a merge. Intervals 2 to 3 and 4 to 10 cover 2 through 10 between them and share no point, so a point marking sees one run of covered integers where the union is two pieces. The row checks the scan against the repair reading instead.

## Where to read next

- [Practice](../problem-sets/mrg-practice.md)
- [The ledger](../worked-examples/mrg-ledger.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md), the guide this row reuses
- [Chapter 22](../README.md)

![Diagram: merge overlapping intervals](../diagrams/03-merge-overlapping-intervals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[Carry the open piece]
    B --> C[Absorb what it touches]
    C --> D[Close it on a real gap]
    D --> E[One pass is enough]
```

</details>
