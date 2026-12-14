[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 2406. Divide Intervals Into Minimum Number of Groups

## The statement

Given a list of closed intervals, split them into the fewest groups so that no two intervals in a group overlap.

## Hints

1. Sorting by the left end means each interval arrives after every interval that could share its group.
2. A group is free for a new interval exactly when its last interval ended before the new one starts.
3. A min heap of the end times says which group frees up first.

## The solution

```java
import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 2406. Divide Intervals Into Minimum Number of Groups. */
public final class Q2406 {

    private Q2406() {
    }

    /**
     * The fewest groups the intervals can be split into so that no two in a group overlap.
     *
     * <p>Sorting by the left end means each interval arrives after every interval that could share
     * its group. A min heap of the right ends says which group frees up first: if that end is before
     * the new left end, the group can be reused, and otherwise the interval needs a new one.</p>
     */
    public static int minGroups(int[][] intervals) {
        Arrays.sort(intervals, (x, y) -> x[0] != y[0] ? x[0] - y[0] : x[1] - y[1]);
        PriorityQueue<Integer> ends = new PriorityQueue<>();
        for (int[] interval : intervals) {
            if (!ends.isEmpty() && ends.peek() < interval[0]) {
                ends.poll();
            }
            ends.add(interval[1]);
        }
        return ends.size();
    }
}
```

## What it costs

One sort of the intervals and one heap of the end times, so the work is the sort plus one heap step per interval.

## On the official examples

- The five intervals 5 to 10, 6 to 8, 1 to 5, 2 to 3 and 1 to 10 need three groups.
- The four intervals 1 to 3, 5 to 6, 8 to 10 and 11 to 13 need one, because each starts after the last ended.

## Why the heap holds the ends

The group that frees up first is the one whose last interval ends earliest, which is the smallest end time. A min heap keeps that end at the front, so one comparison says whether the new interval can reuse a group or needs a new one. The size of the heap at the end is the number of groups.

![Diagram: the groups and their end times](../diagrams/bh-solution-2406.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the intervals by their left end] --> B[Keep a heap of the right ends]
  B --> C[If the earliest end is before the new start, reuse that group]
  C --> D[Otherwise the interval needs a new group]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/bottom-up-heapify.md)
- [The barcodes that may not touch](distant-barcodes-1054.md)
- [The row that teaches the build](../notes/05-build-heap.md)
