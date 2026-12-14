[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1094. Car Pooling

## The statement

A car with a given number of seats drives east, and every trip picks up some passengers at one place and drops them at another further east. Passengers are dropped off before new ones are picked up at the same place, and the car must never carry more than its capacity. Return whether every trip can be carried.

## Hints

1. The trips are met in the order they start, so sorting by pick-up place fixes the order in which the car's load has to be checked.
2. A min heap keyed by drop-off place and then by the number of passengers holds the trips still on board.
3. Before a trip boards, every trip whose drop-off is at or before its pick-up has left, so those passengers come off the load first.

## The solution

```java
package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 1094. Car Pooling. */
public final class Q1094 {

    private Q1094() {
    }

    /**
     * Returns whether every trip can be carried when passengers are dropped off before new ones are
     * picked up at the same place.
     *
     * <p>The reading is the row's: the trips are sorted by where they start, and a min heap keyed by
     * the place a trip ends and then by its count holds the trips still on board. Every trip that
     * ends at or before the next start is taken off the heap and its passengers leave the car before
     * the new ones are counted.</p>
     */
    public static boolean carPooling(int[][] trips, int capacity) {
        int[][] byStart = trips.clone();
        Arrays.sort(byStart, (one, other) -> Integer.compare(one[1], other[1]));
        PriorityQueue<int[]> onBoard = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        int load = 0;
        for (int[] trip : byStart) {
            int from = trip[1];
            while (!onBoard.isEmpty() && onBoard.peek()[0] <= from) {
                load -= onBoard.poll()[1];
            }
            load += trip[0];
            if (load > capacity) {
                return false;
            }
            onBoard.add(new int[] {trip[2], trip[0]});
        }
        return true;
    }
}
```

## What it costs

The sort costs the trips times the logarithm of the trips, and every trip is pushed once and popped at most once, so the heap work is the trips times the logarithm of the trips. The load is one number, and the reading stops at the first trip that would take it past the capacity.

## On the official examples

- The trips of 2 passengers from 1 to 5 and 3 passengers from 3 to 7 with a capacity of 4 cannot all be carried, because the car holds 5 at place 3.
- The same trips with a capacity of 5 can all be carried.

## Why the drop-off is compared with the pick-up

The rule is that passengers leave before new ones board at the same place, so a trip that ends where another starts is off the car by then. That is why the comparison frees every drop-off at or before the new pick-up, which is the same rule that lets two meetings that share a boundary share a room.

![Diagram: sort by pick-up, drop before boarding](../diagrams/room-solution-1094.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the trips by pick-up] --> B[Drop every trip that ends by now]
  B[Drop every trip that ends by now] --> C[Board the trip and add its count]
  C[Board the trip and add its count] --> D[Refuse if the load passes the seats]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/min-heap-interval-sorting.md)
- [Minimum Interval to Include Each Query](minimum-interval-to-include-each-query-1851.md)
- [The row that teaches the reading](../notes/21-meeting-rooms-ii.md)
