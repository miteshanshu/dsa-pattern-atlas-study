# 18. Interval Stabbing

![Diagram: stabbing every interval with the fewest points](../diagrams/18-interval-stabbing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Every interval must contain a point] --> B[Sort by the end]
    B[Sort by the end] --> C[The first end frees the most room]
    C[The first end frees the most room] --> D[Place a point at that end]
    D[Place a point at that end] --> E[It stabs every interval starting no later]
    E[It stabs every interval starting no later] --> F[Repeat on what is left]
    F[Repeat on what is left] --> G[The count is the fewest points]
```

</details>

## The problem in one line

A list of closed intervals and the fewest points so that every interval contains at least one of them. One pass over the intervals sorted by their right end answers it.

## The convention first

Intervals are closed here, so an interval contains both of its ends, and a point placed at an end stabs every interval that starts at or before that end and has not already ended. Two intervals that meet at a point share it, so one point stabs both.

## The rule

Sort by the right end. Take the first interval, place a point at its right end, and drop every interval that contains that point. Repeat on what is left.

```java
    /** The points the greedy places, each at the end of the first interval it still has to stab. */
    public static int[] pointsUsed(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0];
        }
        int[][] sorted = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            sorted[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[1]));
        List<Integer> points = new ArrayList<>();
        int placed = Integer.MIN_VALUE;
        boolean any = false;
        for (int[] interval : sorted) {
            if (!any || interval[0] > placed) {
                placed = interval[1];
                any = true;
                points.add(placed);
            }
        }
        int[] out = new int[points.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = points.get(i);
        }
        return out;
    }
```

## Why the first end is the right place

Any answer has to hit the interval that ends first, and a point that hits it cannot lie to the right of its end. Moving the answer's point to that end therefore keeps everything the point already hit and can only gain intervals, because nothing that contains the old point starts later than the end. So a best answer exists that places a point at the first end, and the argument repeats on the intervals left.

## On the lesson runs

The four intervals 1 to 4, 2 to 5, 5 to 9 and 7 to 10 take two points, at 4 and 9. The touching pair 1 to 2 and 2 to 3 takes one point at 2, the pair 1 to 2 and 5 to 6 takes two, and the nested set 1 to 10 with 2 to 3 and 4 to 5 takes two, at 3 and 5. An empty list takes none.

## What it costs

The sort dominates: one pass after it reads each interval once and places at most one point per interval. The points themselves can be returned instead of the count at no extra cost.

## Where to read next

- [The rule and why it is exact](../explanations/isb-points.md)
- [The exchange argument](../explanations/isb-greedy.md)
- [The three questions side by side](../comparisons/isb-forms.md)
- [Interval stabbing with a greedy shot](../../patterns/interval-stabbing.md)
