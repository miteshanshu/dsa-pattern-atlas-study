[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 134. Gas Station

## The statement

A circular route has a gas station at every point, with a given amount of gas at each and a given cost to drive from it to the next. Starting with an empty tank at one station, return the station that lets the car drive round the circuit once, or minus one when no station does. The answer is unique when it exists.

## Hints

1. What matters at each station is the net, the gas there minus the cost of the road after it.
2. Keep the balance of the nets from the current candidate start, and restart at the next station when it goes negative.
3. The total of the nets decides whether any start works at all.

## The solution

```java
package atlas.greedy;

/** LeetCode 134. Gas Station. */
public final class Q134 {

    private Q134() {
    }

    /**
     * Returns the station to start from to drive round the circuit once, or minus one.
     *
     * @param gas the gas available at every station
     * @param cost the gas spent driving from every station to the next
     * @return the starting station, or minus one when the circuit cannot be closed
     */
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int balance = 0;
        int total = 0;
        int start = 0;
        for (int at = 0; at < gas.length; at++) {
            int net = gas[at] - cost[at];
            balance += net;
            total += net;
            if (balance < 0) {
                start = at + 1;
                balance = 0;
            }
        }
        return total >= 0 ? start % gas.length : -1;
    }
}
```

## What it costs

One pass over the stations and two counters, so the stations once and no extra space. The circuit is never driven twice.

## On the official examples

- Gas 1, 2, 3, 4, 5 against cost 3, 4, 5, 1, 2: the nets are -2, -2, -2, 3 and 3, the reading restarts at each of the first three stations, and station 3 closes the circuit.
- Gas 2, 3, 4 against cost 3, 4, 3: the nets are -1, -1 and 1, the total is negative, and no start works.

## Why the answer is unique

Two starts that both worked would each survive the whole circuit, but the restart argument says every start inside a stretch that failed also fails. So at most one start can survive, and the last restart is it. That is also why the reading can return the last candidate without testing it again.

![Diagram: Add the net, restart on a negative balance, answer the last start](../diagrams/gsn-solution-134.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Add the net at every station] --> B[Restart when the balance goes negative]
  B[Restart when the balance goes negative] --> C[Answer the last start when the total holds]
```

</details>

## Where to read next

- [Running Balance + Greedy Restart](../../patterns/running-balance-restart.md)
- [Minimum Number of Refueling Stops](minimum-number-of-refueling-stops-871.md)
- [The row that teaches the reading](../notes/09-gas-station.md)
