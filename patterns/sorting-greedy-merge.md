# Sorting with a greedy merge

## Central idea and why it works

A merge problem over intervals becomes a single scan once the list is sorted on the left end. Sorting puts every interval that could join the current one next to it, so the scan only has to compare the next start with the current end.

The greedy part is the decision to absorb rather than to search. When the next interval starts at or before the current end, joining it cannot cost anything: the union of the two is one interval, and no later choice could need them apart. When it starts after the end, no later interval can bridge the gap either, because the list is sorted, so the current interval is finished. That is why one pass is enough.

The same shape answers the insert: a sorted list only has to be walked once to find the three stretches before, inside and after the new interval.

## Complexity and when to choose it

The merge sorts, so the time is that of the sort, and the insert is linear because the list is already sorted. The extra space is the output list.

Reach for it when the answer is a set of merged intervals or a count that follows from them. When the question is how many intervals fit without overlapping, the boundary rule flips and the choice is to keep rather than absorb. When the intervals carry weights, the same sort becomes the outer loop of a dynamic program.

## Template implementation

```java
    /** Inserts one interval into a list that is already sorted and merged, in a single pass. */
    public static int[][] insert(int[][] sorted, int[] added) {
        List<int[]> out = new ArrayList<>();
        int i = 0;
        while (i < sorted.length && sorted[i][1] < added[0]) {
            out.add(new int[] {sorted[i][0], sorted[i][1]});
            i++;
        }
        int start = added[0];
        int end = added[1];
        while (i < sorted.length && sorted[i][0] <= end) {
            start = Math.min(start, sorted[i][0]);
            end = Math.max(end, sorted[i][1]);
            i++;
        }
        out.add(new int[] {start, end});
        while (i < sorted.length) {
            out.add(new int[] {sorted[i][0], sorted[i][1]});
            i++;
        }
        return out.toArray(new int[0][]);
    }
```

## The ordered walk the insert makes

The insert is the same technique with the sort already done, and it is worth stating on its own because the three labels that point at this page all lean on it. The list is sorted and merged, so the pieces fall into three stretches with nothing shared between them: those that end before the new interval starts, those that start no later than the new interval ends, and those that start after it. The first stretch is copied untouched, the second is absorbed into the new interval, and the third is copied as it stands. Every piece belongs to exactly one stretch, which is why one walk covers the list.

Nothing is searched, because the first comparison that fails in the copy stretch is the position the new interval belongs in: the walk finds it while it copies. That is also why the insert is linear where the merge is dominated by its sort.

The carried end grows during the absorb stretch, so it is the carried end that the loop tests and not the new interval's own end. Inserting 4 to 8 into a list holding 3 to 5 and 8 to 10 absorbs 8 to 10 as well, because by then the carried end is already 8.

The walk assumes the list is merged. On a list holding 1 to 2, 2 to 3 and 6 to 7 it copies the first two pieces and adds the new interval, and the result still carries 1 to 2 and 2 to 3 apart even though they touch, so a merge afterwards would be needed. That assumption is the difference between this page's two shapes: the merge sorts because it cannot assume order, and the insert walks because it can.

## Pitfalls

- The boundary rule has to match the question. Sharing an endpoint merges for a union and excludes the pair when the question is fitting.
- The right end takes a maximum, not the last value seen, or an outer interval that came first loses its far end.
- A search that marks whole points cannot see a gap of one. [0, 6] and [7, 9] are disjoint, and only half steps tell them apart.

## Where to read next

- [Insert / Merge Intervals](../21-greedy-algorithms/notes/16-insert-merge-intervals.md)
- [Why touching intervals merge here and not there](../21-greedy-algorithms/explanations/mrg-touching-rule.md)
- [The insert as one pass](../21-greedy-algorithms/explanations/mrg-insert-one-pass.md)
- [Chapter 21](../21-greedy-algorithms/README.md)

![Diagram: sorting with a greedy merge](diagrams/sorting-greedy-merge.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[Walk the list once]
    B --> C[Absorb what touches]
    C --> D[Finish what does not]
    D --> E[One merged list]
```

</details>
