# The insert is the same scan

## The rule

An insert into a list that is already sorted and merged is the merge read from the other side. The list is walked once in three stretches: the pieces that end before the new interval starts are copied out untouched, the pieces that touch the new interval are absorbed into it, and the rest are copied after it.

Nothing is searched, because the list is already in order, and nothing is sorted again, because absorbing keeps the order.

```java
    /** Inserts one closed interval into a list that is already sorted and merged, in one pass. */
    public static int[][] insert(int[][] merged, int[] added) {
        List<int[]> out = new ArrayList<>();
        int i = 0;
        while (i < merged.length && merged[i][1] < added[0]) {
            out.add(new int[] {merged[i][0], merged[i][1]});
            i++;
        }
        int start = added[0];
        int end = added[1];
        while (i < merged.length && merged[i][0] <= end) {
            start = Math.min(start, merged[i][0]);
            end = Math.max(end, merged[i][1]);
            i++;
        }
        out.add(new int[] {start, end});
        while (i < merged.length) {
            out.add(new int[] {merged[i][0], merged[i][1]});
            i++;
        }
        return out.toArray(new int[0][]);
    }
```

## On the lesson runs

Inserting 2 to 5 into the merged list 1 to 3 and 6 to 9 gives 1 to 5 and 6 to 9. The first piece ends at 3, which is past 1, so it is absorbed rather than copied; the piece 6 to 9 starts at 6, past 5, so it is copied after.

Inserting 4 to 8 into 1 to 2, 3 to 5, 6 to 7, 8 to 10 and 12 to 16 gives 1 to 2, 3 to 10 and 12 to 16. The piece 1 to 2 ends at 2, before 4, so it is copied; the three pieces from 3 to 10 are absorbed, because each starts no later than the current end; and 12 to 16 is copied after.

## Why the list must already be merged

The three-stretch walk assumes the list has no piece that could join another. On an unmerged list the walk still copies everything, but the result can carry pieces that touch, so the insert would need a merge afterwards. That is why the two are taught together: the insert is the merge given that the list is already the union.

## What it costs

The time is the length of the list, because each piece is visited once, and the extra space is the output list.

![Diagram: the insert](../diagrams/mrg-insert.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Walk what ends before] --> B[Absorb what it touches]
    B --> C[Add the new piece]
    C --> D[Copy the rest]
```

</details>
