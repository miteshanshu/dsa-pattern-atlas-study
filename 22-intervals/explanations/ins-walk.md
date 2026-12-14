# Why three stretches cover every case

## The rule

The list is sorted and merged, so the pieces fall into three groups with no overlap between them: those that end before the new interval starts, those that start no later than the new interval ends, and those that start after it ends. The first group is decided by one comparison per piece, the second is absorbed into the new interval, and the third is copied as it stands.

Every piece belongs to exactly one group, which is why one walk is enough: the pieces are visited in order, and the boundary between the first and second group is passed once, as is the boundary between the second and third.

```java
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
```

## Why the absorbed stretch keeps growing

The carried end only grows, so a piece that starts inside the absorbed stretch may reach further than the new interval does. That is why the second loop tests the growing end and not the interval's own end: inserting 4 to 8 into a list that holds 3 to 5 and 8 to 10 must absorb 8 to 10 as well, and it does, because the carried end is already 8 when 8 to 10 is read.

## Why nothing is searched

A search would be needed only if the position of the new interval were unknown. It is not: the first comparison that fails in the first loop is the position, so the walk finds it while it copies. That is the difference between this row and a binary search over a sorted list, which pays a logarithm because it cannot copy while it looks.

## What the walk does not cover

The walk assumes the list is merged. On a list that holds 1 to 2, 2 to 3 and 6 to 7 the insert copies the first two pieces and the new interval, and the result carries 1 to 2 and 2 to 3 as separate pieces even though they touch. A merge afterwards would repair it, which is why the append-and-merge reading is the check on this one.

## What the row checks

The walk is compared with the append-and-merge reading on the official cases and on two hundred random inserts into merged lists, and the harness repeats it on three hundred.

![Diagram: the ordered walk](../diagrams/ins-walk.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort is already done] --> B[Three stretches]
    B --> C[Nothing is searched]
    C --> D[One pass keeps the order]
```

</details>
