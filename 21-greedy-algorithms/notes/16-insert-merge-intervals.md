# 16. Insert / Merge Intervals

## The problem in one line

Join every pair of intervals that overlap or touch into one interval, and insert a single interval into a list that is already sorted and merged.

## The two readings

The first reading sorts on the left end and scans once. It carries the current interval, and when the next interval starts at or before the current end the two join: the end becomes the larger of the two. Otherwise the current interval is finished and the next one becomes current.

The boundary rule is the one thing that differs from the previous row. There, touching intervals were kept apart, because the question was how many fit without overlapping. Here [1, 2] and [2, 3] share the point 2, their union is the single interval [1, 3], and a reading that kept them apart would answer with two intervals where the union has one.

The second reading is the same scan with one interval held aside. Everything that ends before the new interval starts is copied through, everything that starts before the growing end is absorbed, and everything after is copied through. It is the merge read backwards, because an insert into a sorted list only has to find the three stretches.

## On the lesson runs

The lesson is [1, 3], [2, 6], [8, 10] and [15, 18]. Sorted on the left end it is already in order, [1, 3] and [2, 6] join because 2 is at most 3, the end grows to 6, and 8 and 15 are past it, so the answer is [1, 6], [8, 10] and [15, 18].

The touching pair [1, 2] and [2, 3] merges to [1, 3]. A nested interval disappears: [1, 4] with [2, 3] inside it leaves [1, 4]. Intervals with a real gap stay apart: [1, 2] and [5, 6] are two intervals, and so are [0, 6] and [7, 9], which is the case that separates the merge from a reading that only marks integer points.

A single interval is its own answer, and an empty list has nothing to merge.

Two hundred random sets agree with the point-grid search, and a hundred generated intervals merge to 17.

Inserting [2, 5] into [1, 3] and [6, 9] gives [1, 5] and [6, 9], because 5 is before 6 so the gap survives. Inserting [4, 8] gives [1, 3] and [4, 9], because 4 touches 3, so the new interval takes 3 with it.

## The code

The merge, which is the reading the row is built around:

```java
    /** Merges overlapping and touching intervals, sorted on the left end. */
    public static int[][] merge(int[][] intervals) {
        if (intervals.length == 0) {
            return new int[0][];
        }
        int[][] sorted = byStart(intervals);
        List<int[]> out = new ArrayList<>();
        int[] current = {sorted[0][0], sorted[0][1]};
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= current[1]) {
                current[1] = Math.max(current[1], sorted[i][1]);
            } else {
                out.add(current);
                current = new int[] {sorted[i][0], sorted[i][1]};
            }
        }
        out.add(current);
        return out.toArray(new int[0][]);
    }
```

## What it costs

One sort on the left end and one pass, so the time is that of the sort and the extra space is the output list plus the copy the sort is made on. The insert needs no sort at all when the list is already sorted: it is a single pass and the same output list.

## Where to read next

- [Why touching intervals merge here and not there](../explanations/mrg-touching-rule.md)
- [The insert as one pass](../explanations/mrg-insert-one-pass.md)
- [The readings side by side](../comparisons/mrg-forms.md)
- [The ledger](../worked-examples/mrg-ledger.md)
- [Practice](../problem-sets/mrg-practice.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md), the guide for this reading
- [Chapter 21](../README.md)

![Diagram: insert and merge intervals](../diagrams/16-insert-merge-intervals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[Carry the current interval]
    B --> C[Next starts at or before the end]
    C --> D[Grow the end and carry on]
    D --> E[Otherwise finish it and start again]
    E --> F[The merged list]
```

</details>
