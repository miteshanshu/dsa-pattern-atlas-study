# The stabbing rule: a point at the first end

![Diagram: the point placed at the first end](../diagrams/isb-points.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Closed intervals share an end point] --> B[Sort by the right end]
    B[Sort by the right end] --> C[Take the first interval's end]
    C[Take the first interval's end] --> D[A point there stabs it]
    D[A point there stabs it] --> E[Skip every interval that contains it]
    E[Skip every interval that contains it] --> F[Place the next point at the next end]
```

</details>

## The rule

Sort the intervals by their right end. The first interval still uncovered must contain a point, and the best place for it is that interval's right end: nothing that contains the end starts later, so the point hits at least as much as any point further left.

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

## Why the intervals it stabs are dropped

Every interval that contains the placed point is already stabbed, so it can never make the answer worse by being ignored. Dropping them is what makes the pass a single walk instead of a search.

## Why the point is placed at the end and not the start

A point at the start of the first interval hits only the intervals that begin before it, while a point at its end hits every interval that has not ended yet. The end is the position that is furthest right while still inside the interval, which is why it can only help.

## Why the closed reading decides the boundary

With closed intervals a point at an end stabs both intervals that share it, so the touching pair needs one point. Reading the same numbers as half-open intervals would need two, and the row states which reading it uses before it counts anything.

## Where to read next

- [The exchange argument](isb-greedy.md)
- [The ledger of cases](../worked-examples/isb-ledger.md)
- [Interval stabbing with a greedy shot](../../patterns/interval-stabbing.md)
