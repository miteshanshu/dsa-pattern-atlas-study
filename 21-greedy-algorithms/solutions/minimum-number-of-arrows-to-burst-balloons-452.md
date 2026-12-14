[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 452. Minimum Number of Arrows to Burst Balloons

## The statement

Every balloon is a horizontal span with a start and an end, and an arrow shot straight up at a point bursts every balloon whose span contains that point, endpoints included. Return the fewest arrows that burst every balloon.

## Hints

1. One arrow serves every balloon that contains its point, so the answer is the fewest points that touch all of the spans.
2. Sorting on the end and placing a point at the end of the first balloon gives the point that reaches furthest to the right.
3. A balloon that starts exactly at the last point is already burst, so only a start past the point needs a new arrow.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/** LeetCode 452. Minimum Number of Arrows to Burst Balloons. */
public final class Q452 {

    private Q452() {
    }

    /**
     * Returns the fewest arrows that burst every balloon.
     *
     * @param points pairs of a start and an end, where an arrow inside the pair bursts it
     * @return the fewest arrows
     */
    public static int findMinArrowShots(int[][] points) {
        int[][] byEnd = points.clone();
        Arrays.sort(byEnd, (one, other) -> Integer.compare(one[1], other[1]));
        long lastPoint = Long.MIN_VALUE;
        int arrows = 0;
        for (int[] point : byEnd) {
            if (point[0] > lastPoint) {
                arrows++;
                lastPoint = point[1];
            }
        }
        return arrows;
    }
}
```

## What it costs

The sort costs the balloons times the logarithm of the balloons, and the pass after it is one look per balloon, so the reading is the sort. One point is remembered and one count is kept, and the point is held in a wider type because the coordinates reach the ends of the integer range.

## On the official examples

- `[10, 16]`, `[2, 8]`, `[1, 6]` and `[7, 12]` take two arrows: one at 6 bursts `[1, 6]` and `[2, 8]`, one at 12 bursts `[7, 12]` and `[10, 16]`.
- `[1, 2]`, `[3, 4]`, `[5, 6]` and `[7, 8]` do not touch, so they take four arrows.
- `[1, 2]`, `[2, 3]`, `[3, 4]` and `[4, 5]` take two: an arrow at 2 bursts the first two, an arrow at 4 bursts the last two.

## Why a shared endpoint counts once

The third example is the comparison. Each span contains its own endpoints, so an arrow at 2 is inside both `[1, 2]` and `[2, 3]`, and one arrow does the work of two. The comparison is `start > lastPoint`, which is strict, and writing it as at or after would place a needless arrow at every shared endpoint and report 4 where the answer is 2.

That is the mirror of the removal problem, where a shared endpoint lets both intervals stay. The two problems sort the same way and answer different questions, so they test the boundary differently, and a row that teaches one without the other leaves the reader to guess.

![Diagram: The fewest arrows from one pass](../diagrams/mno-solution-452.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the spans by their end] --> B[Place a point at the first end]
  B[Place a point at the first end] --> C[A span that starts past needs its own]
  C[A span that starts past needs its own] --> D[Count the points placed]
```

</details>

## Where to read next

- [Sort by Ending Time](../../patterns/sort-by-ending-time.md)
- [Non-overlapping Intervals](non-overlapping-intervals-435.md)
- [The row that teaches the reading](../notes/03-maximum-non-overlapping-intervals.md)
