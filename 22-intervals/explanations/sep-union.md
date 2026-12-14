# The union size by pairing

## The rule

Sort the starts on their own, sort the ends on their own, and read the union off the two sorted lists. The k-th smallest start and the k-th smallest end describe the k-th piece of the union: a piece closes when the next start is past the current end, and the piece's size is its end minus the start of the piece plus one.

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

## Why the pairing works

Sorting the ends separately is not the same as sorting the intervals, and that is the point. After both sorts, the end at position k is the end that closes the k-th piece, because an end that comes earlier in the sorted order cannot belong to a piece that starts later. Walking the starts in order, each start either falls inside the piece that is open, in which case it extends nothing, or it falls past the open piece's end, in which case the piece closes and a new one opens at that start.

Containment needs no special case. An interval that sits inside another contributes a start that lands inside the open piece and an end that lands before the open piece's end, so both are absorbed.

## What it buys

The union is computed without building a merged list, so the memory is two arrays and the time is the two sorts. That matters when the question is only how much is covered, as in a free-day count or a total length, and not which pieces the union has. When the pieces themselves are needed, a merge into a list is the right reading, and that is the next row's subject.

## The half-open version

With half-open intervals the piece size is its end minus its start with no plus one, and a start equal to the open end closes nothing, because the point belongs to the second interval only. The pairing is the same; the arithmetic and the boundary test are what change.

## What the row checks

The union is compared with marking every covered point, on every small collection the tests build and on two hundred random collections, and the harness repeats the comparison on three hundred more. The marking reading is quadratic in the coordinate range and exact, which is what a check needs.

![Diagram: the union size by pairing](../diagrams/sep-union.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the starts alone] --> B[Sort the ends alone]
    B --> C[Walk the starts in order]
    C --> D[Close a piece when the next start passes the end]
    D --> E[Add end minus start plus one]
```

</details>
