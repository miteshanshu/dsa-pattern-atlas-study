[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 435. Non-overlapping Intervals

## The statement

Every interval has a start and an end with the start smaller. Return the fewest intervals to remove so that the rest do not overlap, where intervals that only touch at a point are not overlapping, so `[1, 2]` and `[2, 3]` may both stay.

## Hints

1. Every interval either stays or goes, so the fewest removals is the list minus the largest set that can stay.
2. The largest set that can stay is found by sorting on the end and keeping every interval that starts at or after the last kept end.
3. The comparison is at or after, because the statement says a shared endpoint is not an overlap.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/** LeetCode 435. Non-overlapping Intervals. */
public final class Q435 {

    private Q435() {
    }

    /**
     * Returns the fewest intervals to remove so the rest do not overlap.
     *
     * @param intervals pairs of a start and an end, where intervals that only touch do not overlap
     * @return the number of intervals to remove
     */
    public static int eraseOverlapIntervals(int[][] intervals) {
        int[][] byEnd = intervals.clone();
        Arrays.sort(byEnd, (one, other) -> Integer.compare(one[1], other[1]));
        long lastEnd = Long.MIN_VALUE;
        int kept = 0;
        for (int[] interval : byEnd) {
            if (interval[0] >= lastEnd) {
                kept++;
                lastEnd = interval[1];
            }
        }
        return intervals.length - kept;
    }
}
```

## What it costs

The sort costs the intervals times the logarithm of the intervals, and the pass after it is one look per interval, so the reading is the sort. One end is remembered and one count is kept, and the input is copied before sorting so the caller's array is left as it was.

## On the official examples

- `[1, 2]`, `[2, 3]`, `[3, 4]` and `[1, 3]` keep the first three and remove `[1, 3]`, so the answer is 1.
- Three copies of `[1, 2]` keep one and remove two, so the answer is 2.
- `[1, 2]` and `[2, 3]` touch at 2, which the statement says is not an overlap, so nothing is removed and the answer is 0.

## Why the comparison is not strict

The whole answer to the third example is the comparison. With `start > lastEnd` instead of `start >= lastEnd`, the touching pair would remove one interval and report 1, which the statement says is wrong. The same list of intervals is a different problem on the chain of the previous row, where a pair follows only when it starts strictly past the other's end; there the touching pair counts as one. The rule is the same rule and the boundary belongs to the problem.

![Diagram: Sort by the end and subtract the kept](../diagrams/mno-solution-435.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the intervals by their end] --> B[Keep what starts at or after the last end]
  B[Keep what starts at or after the last end] --> C[The comparison is not strict]
  C[The comparison is not strict] --> D[The rest is the removal count]
```

</details>

## Where to read next

- [Sort by Ending Time](../../patterns/sort-by-ending-time.md)
- [Minimum Number of Arrows to Burst Balloons](minimum-number-of-arrows-to-burst-balloons-452.md)
- [The row that teaches the reading](../notes/03-maximum-non-overlapping-intervals.md)
