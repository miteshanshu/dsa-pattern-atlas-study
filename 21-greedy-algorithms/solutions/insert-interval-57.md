# 57. Insert Interval

## The statement

Given a list of non-overlapping intervals sorted on the left end and one new interval, insert it and merge whatever it touches, and return the result.

## Hints

1. Copy every interval that ends before the new one starts.
2. Absorb every interval that starts before the growing end, taking the minimum on the left and the maximum on the right.
3. Push the new interval and copy the rest.

## The solution

```java
    /** The list after the insertion, merged. */
    public static int[][] insert(int[][] intervals, int[] added) {
        return MergeIntervals.insert(intervals, added);
    }
```

## What it costs

One pass over the list and one output list, with no sort, because the list is already sorted. The second reading sorts again, which is why it is the check rather than the solution.

## On the official examples

- Inserting [2, 5] into [1, 3] and [6, 9] gives [1, 5] and [6, 9], because 5 is before 6.
- Inserting [4, 8] into [1, 2], [3, 5], [6, 7], [8, 10] and [12, 16] gives [1, 2], [3, 10] and [12, 16], because the new interval reaches from 3 to 10.

## Why the left end moves

An absorbed interval may start before the new one does, so the left end is a minimum as well as the right end being a maximum. That is the only part of the insert that the merge reading gets for free.

![Diagram: inserting an interval](../diagrams/mrg-solution-57.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Copy what ends before it] --> B[Absorb what starts before the end]
    B --> C[Left end takes the minimum]
    C --> D[Right end takes the maximum]
    D --> E[Push it and copy the rest]
```

</details>
