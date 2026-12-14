# 2008. Maximum Earnings From Taxi

## The statement

A driver works a road of n points and is offered rides given as start, end and tip. A ride pays its length plus its tip, and the driver may take rides one after another. Return the best total earnings.

## Hints

1. A ride is an interval whose weight is its length plus its tip.
2. The sort on the right end still decides the order.
3. A ride that starts when another ends is allowed, so the boundary is half-open.

## The solution

```java
    /** The best total earnings from rides given as start, end and tip. */
    public static long maxTaxiEarnings(int n, int[][] rides) {
        int[] weight = new int[rides.length];
        int[][] intervals = new int[rides.length][];
        for (int i = 0; i < rides.length; i++) {
            intervals[i] = new int[] {rides[i][0], rides[i][1]};
            weight[i] = rides[i][1] - rides[i][0] + rides[i][2];
        }
        return IntervalRemove.maxWeight(intervals, weight, true);
    }
```

## What it costs

The sort dominates, so the time is that of sorting the rides plus a logarithm for each one to find the last ride that finishes in time, and the extra space is the sorted order and one best total per ride.

## On the official examples

The single ride 2 to 5 with a tip of 4 pays 3 plus 4, which is 7. The six rides on a twenty-point road answer 20, which the program reaches by taking the rides that fit together rather than the longest one.

## Why the boundary is half-open

A ride that ends at 2 frees the car at 2, so a ride that starts at 2 can follow it. That is the half-open reading, and it is the reason this problem's answer can be larger than the closed reading of the same rides.

## Where to read next

- [Practice](../problem-sets/rmv-practice.md)
- [The ledger](../worked-examples/rmv-ledger.md)
- [Sort by ending time](../../patterns/sort-by-ending-time.md)
- [Chapter 22](../README.md)

![Diagram: Maximum Earnings From Taxi](../diagrams/rmv-solution-2008.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Weigh each ride] --> B[Sort on the right end]
    B --> C[Find the last ride that fits]
    C --> D[Skip it or take it]
```

</details>
