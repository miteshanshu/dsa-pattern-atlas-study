[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 1943. Describe the Painting

## The statement

A long painting is given as segments, each a start, an end and a colour, where the segment covers the half-closed stretch from its start up to its end. Where segments overlap the colours mix, and the mixed colour is described by the sum of the colours there. Return the fewest non-overlapping half-closed pieces that describe the finished painting, each with its colour sum, leaving out the stretches nothing painted.

## Hints

1. Nothing changes between two endpoints, so the finished painting is decided by the endpoints alone.
2. A segment starting raises the colour sum and a segment ending lowers it, so one event per endpoint is enough to know the sum over the piece that follows.
3. Two pieces that share an endpoint are still two pieces when the colours mixed in them differ, even if their sums happen to be equal, so the answer cuts at every endpoint rather than wherever the sum changes.

## The solution

```java
package atlas.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** LeetCode 1943. Describe the Painting. */
public final class Q1943 {

    private Q1943() {
    }

    /**
     * Returns the finished painting as non-overlapping half-closed segments with their colour sums.
     *
     * @param segments the start, the end and the colour of every painted segment
     * @return one row per painted piece, in order along the number line
     */
    public static List<List<Long>> splitPainting(int[][] segments) {
        List<List<Long>> painting = new ArrayList<>();
        if (segments.length == 0) {
            return painting;
        }
        long[][] events = new long[segments.length * 2][2];
        for (int i = 0; i < segments.length; i++) {
            events[2 * i][0] = segments[i][0];
            events[2 * i][1] = segments[i][2];
            events[2 * i + 1][0] = segments[i][1];
            events[2 * i + 1][1] = -segments[i][2];
        }
        Arrays.sort(events, (one, other) -> Long.compare(one[0], other[0]));
        long sum = 0;
        long previous = events[0][0];
        int at = 0;
        while (at < events.length) {
            long time = events[at][0];
            if (time > previous && sum != 0) {
                painting.add(Arrays.asList(previous, time, sum));
            }
            while (at < events.length && events[at][0] == time) {
                sum += events[at][1];
                at++;
            }
            previous = time;
        }
        return painting;
    }
}
```

## What it costs

Two events per segment, a sort of the events, and one pass over them: the segments times the logarithm of the segments, with twice the segments of extra space. Every event is applied exactly once.

## On the official examples

- Segments 1 to 4 at 5, 4 to 7 at 7 and 1 to 7 at 9: the first piece is 1 to 4 at 14, because 5 and 9 cover it, and the second is 4 to 7 at 16, because 7 and 9 cover it.
- Segments 1 to 7 at 9, 6 to 8 at 15 and 8 to 10 at 7: the painting is 1 to 6 at 9, 6 to 7 at 24, 7 to 8 at 15 and 8 to 10 at 7.
- Segments 1 to 4 at 5 and at 7, then 4 to 7 at 1 and at 11: the painting is 1 to 4 at 12 and 4 to 7 at 12, two pieces rather than one, because the colours mixed on either side of 4 are different sets even though both sum to 12.

## Why the pieces stay apart

The statement asks for the fewest pieces that describe the painting, and a piece is a stretch with one mixed colour. The mixed colour is a set, and two stretches with the same sum can still hold different sets, which is exactly what the third example shows: 5 with 7 on one side of 4, and 1 with 11 on the other.

So the cut is at the endpoints, not at the sums. A reading that merged neighbouring pieces with equal sums would return a shorter answer and a wrong one, and the third example is the case that catches it.

## The tie inside the sweep

Every event at the same coordinate is applied before the next piece is written. That is the same discipline the row's platform sweep uses when an arrival and a departure fall at the same instant: the events at one coordinate are one group, and the piece between two coordinates is written from the sum after the earlier group and before the later one.

![Diagram: One event per endpoint, one piece per stretch](../diagrams/mnp-solution-1943.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One event per endpoint] --> B[Sort the events by time]
  B[Sort the events by time] --> C[Add every event at the same time]
  C[Add every event at the same time] --> D[The sum covers the piece before it]
  D[The sum covers the piece before it] --> E[Skip the pieces with no colour]
```

</details>

## Where to read next

- [Sorting + Two Pointers / Sweep Line](../../patterns/endpoint-sweep-counting.md)
- [Number of Flowers in Full Bloom](number-of-flowers-in-full-bloom-2251.md)
- [A departure at the arrival instant](../explanations/mnp-ties.md)
- [The row that teaches the reading](../notes/06-minimum-platforms.md)
