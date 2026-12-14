[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1851. Minimum Interval to Include Each Query

## The statement

Each interval has a left and a right end and covers every integer between them, so its size is the right end minus the left end plus one. For every query, return the size of the smallest interval that contains it, or minus one when no interval does.

## Hints

1. The answer for a query depends only on the intervals that have started and not ended, so answering the queries in increasing order keeps one pointer moving forward over the intervals sorted by left end.
2. A min heap keyed by size and then by right end holds the open intervals, so its front is the smallest one.
3. An interval that ends before the query is no longer open, so it comes off the heap before the answer is read.

## The solution

```java
package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 1851. Minimum Interval to Include Each Query. */
public final class Q1851 {

    private Q1851() {
    }

    /**
     * Returns, for every query, the size of the smallest interval that contains it, or minus one when
     * no interval does.
     *
     * <p>The reading is the row's: the intervals are sorted by their left end and the queries are
     * answered in increasing order, so a pointer pushes every interval whose left end has been
     * reached, and a min heap keyed by the interval's size and then by its right end holds the
     * intervals still open. Every interval that ends before the query is taken off the heap, which
     * leaves the smallest open interval at its front.</p>
     */
    public static int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int q = queries.length;
        int[][] byLeft = intervals.clone();
        Arrays.sort(byLeft, (one, other) -> Integer.compare(one[0], other[0]));
        Integer[] order = new Integer[q];
        for (int i = 0; i < q; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(queries[one], queries[other]));
        PriorityQueue<int[]> open = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        int[] answer = new int[q];
        int at = 0;
        for (int index : order) {
            int value = queries[index];
            while (at < n && byLeft[at][0] <= value) {
                open.add(new int[] {byLeft[at][1] - byLeft[at][0] + 1, byLeft[at][1]});
                at++;
            }
            while (!open.isEmpty() && open.peek()[1] < value) {
                open.poll();
            }
            answer[index] = open.isEmpty() ? -1 : open.peek()[0];
        }
        return answer;
    }
}
```

## What it costs

The intervals are sorted once and the queries are sorted once, which costs both counts times their logarithms, and every interval is pushed once and popped at most once, so the heap work is the intervals times the logarithm of the intervals. The answers are written back at the position of their own query, which is why the sorted order of the queries is kept apart from their places.

## On the official examples

- The intervals 1 to 4, 2 to 4, 3 to 6 and 4 to 4 with the queries 2, 3, 4 and 5 answer 3, 3, 1 and 4.
- The intervals 2 to 3, 2 to 5, 1 to 8 and 20 to 25 with the queries 2, 19, 5 and 22 answer 2, -1, 4 and 6.

## Why the size comes first in the heap

The question asks for the smallest interval, not the one that ends soonest, so the heap is keyed by size first. The right end is the second key only to make the order total, and the reading removes an interval by its right end, which is why the right end travels with the size rather than being recomputed.

![Diagram: sort, push what has started, drop what has ended](../diagrams/room-solution-1851.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort intervals by left end] --> B[Answer the queries in order]
  B[Answer the queries in order] --> C[Push every interval that has started]
  C[Push every interval that has started] --> D[Drop the ones that ended]
  D[Drop the ones that ended] --> E[The front is the smallest open one]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/min-heap-interval-sorting.md)
- [Car Pooling](car-pooling-1094.md)
- [The row that teaches the reading](../notes/21-meeting-rooms-ii.md)
