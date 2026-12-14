# 1751. Maximum Number of Events That Can Be Attended II

## The statement

Events are given as start, end and value. At most k of them can be attended, and two events cannot both be attended if one starts before the other ends. Return the largest total value.

## Hints

1. Events are weighted intervals and the budget is a second dimension.
2. Sort on the right end, as the removal row does.
3. The state is the best total up to a position with a given number of events used.

## The solution

```java
    /** The largest total value of at most k events given as start, end and value. */
    public static int maxValue(int[][] events, int k) {
        int[] weight = new int[events.length];
        int[][] intervals = new int[events.length][];
        for (int i = 0; i < events.length; i++) {
            intervals[i] = new int[] {events[i][0], events[i][1]};
            weight[i] = events[i][2];
        }
        return IntervalRemove.maxWeightAtMost(intervals, weight, k);
    }
```

## What it costs

The time is the count times the budget, because each position fills one row of the budget, plus the sort. The extra space is the same table.

## On the official examples

The three events 1 to 2 with value 4, 3 to 4 with value 3 and 2 to 3 with value 1 answer 7 with a budget of two: the first and the second fit together, and the third cannot join either. The same three with the middle event worth 10 answer 10, because the heavy event alone beats the pair. Four one-day events worth 1, 2, 3 and 4 with a budget of three answer 9, the three heaviest.

## Why the boundary is closed

An event that ends at 2 does not free the day for an event that starts at 2 in this problem: the next event has to start strictly after the previous one ends. That is why the row's pair of touching events answers 4 rather than 7, and the tests state it.

## Why the budget has to be a dimension

Without the budget the answer is the unbudgeted program, which the tests check by passing a budget as large as the list. With a small budget the program must give up value it could otherwise take, so the budget cannot be folded into the sort or into a single best total.

## Where to read next

- [Practice](../problem-sets/rmv-practice.md)
- [The ledger](../worked-examples/rmv-ledger.md)
- [Sort by ending time](../../patterns/sort-by-ending-time.md)
- [Chapter 22](../README.md)

![Diagram: Maximum Number of Events II](../diagrams/rmv-solution-1751.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Weigh each event] --> B[Sort on the right end]
    B --> C[One row per budget]
    C --> D[Skip it or take it]
```

</details>
