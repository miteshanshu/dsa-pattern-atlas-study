[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 871. Minimum Number of Refueling Stops

## The statement

A car starts at position zero with a given amount of fuel and must reach a target some distance east. Stations along the way each hold a given amount of fuel, and the car may stop at any of them to take all of it. Return the fewest stops that reach the target, or minus one.

## Hints

1. The car's position only grows, so a station is available as soon as the car can reach it, and it stays available after that.
2. When the car cannot go further, the best station to have used is the one with the most fuel among those it has passed.
3. Keep those stations in a heap and take the largest each time the car runs out, counting one stop.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 871. Minimum Number of Refueling Stops. */
public final class Q871 {

    private Q871() {
    }

    /**
     * Returns the fewest refuelling stops that reach the target, or minus one.
     *
     * @param target how far the destination is
     * @param startFuel the fuel the car begins with
     * @param stations the position and the fuel of every station
     * @return the fewest stops, or minus one when the target cannot be reached
     */
    public static int minRefuelStops(int target, int startFuel, int[][] stations) {
        int[][] byPosition = stations.clone();
        Arrays.sort(byPosition, (one, other) -> Integer.compare(one[0], other[0]));
        PriorityQueue<Integer> reachable = new PriorityQueue<>((one, other) -> Integer.compare(other, one));
        int position = startFuel;
        int stops = 0;
        int at = 0;
        while (position < target) {
            while (at < byPosition.length && byPosition[at][0] <= position) {
                reachable.add(byPosition[at][1]);
                at++;
            }
            if (reachable.isEmpty()) {
                return -1;
            }
            position += reachable.poll();
            stops++;
        }
        return stops;
    }

    /** Tries every set of stations and keeps the smallest that reaches the target, for small inputs. */
    public static int brute(int target, int startFuel, int[][] stations) {
        int[][] byPosition = stations.clone();
        Arrays.sort(byPosition, (one, other) -> Integer.compare(one[0], other[0]));
        int best = -1;
        for (int mask = 0; mask < (1 << byPosition.length); mask++) {
            int fuel = startFuel;
            int position = 0;
            boolean possible = true;
            for (int i = 0; i < byPosition.length && possible; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                if (position + fuel < byPosition[i][0]) {
                    possible = false;
                    break;
                }
                fuel -= byPosition[i][0] - position;
                position = byPosition[i][0];
                fuel += byPosition[i][1];
            }
            if (possible && position + fuel >= target) {
                int used = Integer.bitCount(mask);
                if (best == -1 || used < best) {
                    best = used;
                }
            }
        }
        return best;
    }
}
```

## What it costs

A sort of the stations and one pass over them, with a heap that holds up to one entry per station, so the stations times a logarithm. The search in the same file tries every set of stations and costs two to the power of the stations.

## On the official examples

- A target of one mile with one litre and no stations needs no stop, because the fuel already covers the distance.
- A target of a hundred miles with one litre and a station ten miles away cannot be reached, because the car cannot even get to the station.
- A target of a hundred miles with ten litres and four stations takes two stops: the car drives to the first station, takes its sixty litres, drives on to the sixty-mile station and takes forty more.

## Why the largest fuel is right

When the car runs out, every station it has passed is available to it and its position is the same whichever one it takes, so taking the one with the most fuel leaves the car furthest ahead and cannot make any later choice worse. That is the exchange argument of this row applied to a choice instead of a start, and it is why the heap is enough.

## Why the row's balance is not

The circuit reading keeps one number because the order of the stations is fixed. Here the order is fixed but the stops are not, so the reading has to remember the stations it passed, and that is what the heap holds. The balance still says whether the car can move; the heap says where the next fuel comes from.

![Diagram: Keep the passed stations in a heap and take the largest](../diagrams/gsn-solution-871.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Collect the fuel of every station in reach] --> B[Take the largest when the car stops]
  B[Take the largest when the car stops] --> C[Count the stops]
  C[Count the stops] --> D[An empty heap means the target is out of reach]
```

</details>

## Where to read next

- [Running Balance + Greedy Restart](../../patterns/running-balance-restart.md)
- [Gas Station](gas-station-134.md)
- [The total, and where the restart stops working](../explanations/gsn-total.md)
- [The row that teaches the reading](../notes/09-gas-station.md)
