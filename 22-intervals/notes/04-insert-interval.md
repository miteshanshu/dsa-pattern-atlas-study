# 4. Insert Interval

## The problem in one line

A list that is already sorted and merged takes one more interval in a single walk: copy what ends before it, absorb what it touches, add it, copy the rest.

## The walk

Nothing is searched, because the list is already in order, and nothing is sorted again, because absorbing keeps the order. The walk has three stretches and each one is decided by a single comparison: a piece is copied untouched when it ends before the new interval starts, it is absorbed when it starts no later than the carried end, and everything after the absorbed stretch is copied as it stands.

The row uses closed intervals, so a piece that ends exactly where the new interval starts is absorbed rather than copied.

## On the lesson runs

The first official case inserts 2 to 5 into 1 to 3 and 6 to 9 and gives 1 to 5 and 6 to 9. The piece 1 to 3 ends at 3, which is past 1, so it is absorbed rather than copied; the piece 6 to 9 starts at 6, past 5, so it is copied after.

The second official case inserts 4 to 8 into 1 to 2, 3 to 5, 6 to 7, 8 to 10 and 12 to 16 and gives 1 to 2, 3 to 10 and 12 to 16. The first piece ends at 2, before 4, so it is copied; three pieces are absorbed because each starts no later than the current end; and 12 to 16 is copied after.

Inserting 2 to 4 into 1 to 2 and 4 to 5 gives one piece, because both ends touch the new interval. Inserting 4 to 5 into 1 to 10 changes nothing. Inserting 1 to 2 before 5 to 6 and 8 to 9 puts it first, and inserting into an empty list gives the interval alone.

## The code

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

## What it costs

The time is the length of the list, because each piece is visited once, and the extra space is the output list. Appending the interval and merging the whole list again is the reading the walk is checked against, and it costs a sort.

## What the walk needs

The walk assumes the list has no piece that could join another. On an unmerged list it still copies everything, but the result can carry pieces that touch, so the insert would need a merge afterwards. That assumption is the whole reason the two rows are taught together.

## Where to read next

- [Practice](../problem-sets/ins-practice.md)
- [The ledger](../worked-examples/ins-ledger.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md), the guide this row reuses
- [Chapter 22](../README.md)

![Diagram: insert interval](../diagrams/04-insert-interval.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Walk what ends before] --> B[Absorb what it touches]
    B --> C[Add the new piece]
    C --> D[Copy the rest]
```

</details>
