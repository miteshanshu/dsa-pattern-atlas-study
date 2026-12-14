[Patterns](../README.md) | [Repository root](../README.md)

# Running Balance + Greedy Restart

![Diagram: keep the running balance and restart when it turns negative](diagrams/running-balance-restart.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep the running balance of what comes in and what goes out] --> B[When it turns negative, the current start fails]
  B[When it turns negative, the current start fails] --> C[So does every start up to that point]
  C[So does every start up to that point] --> D[Restart at the next point]
  D[Restart at the next point] --> E[The total decides whether any start works]
```

</details>

## Central idea and why it works

Some problems walk a fixed order of points, each adding something and taking something away, and ask where to begin so that the running balance never goes negative. The reading keeps that balance and, the moment it turns negative, throws the current start away and begins again at the next point.

The throw is safe, and that is the whole proof. Between the current start and the point where the balance failed, every prefix was affordable. Any later start inside that stretch would arrive at the failing point having driven a suffix of it, so its balance there is the first one's minus a non-negative prefix, which is at most as large and therefore also negative. So every start in the failed stretch is out, and the next point is the only candidate left.

Whether any start works at all is a separate question, answered by the total: the sum of what comes in must be at least the sum of what goes out, because the walk spends exactly the total of the costs and takes exactly the total of the gains. When the total is short, no start can work.

## Complexity and when to choose it

One pass and two counters: the points once, no extra space. Choose it when the order is fixed and the only decision is where to begin, which is what makes a single balance enough.

It is not enough when the walk may choose where to top up. Then the balance still says whether the walk can move, but the choice needs a record of what was passed, usually a heap keyed by what each point offers. The row's practice pairs the two cases for exactly that reason.

## Template implementation

```java
    /** Keeps the running balance and restarts at the next station whenever it goes negative. */
    public static Run start(int[] gas, int[] cost) {
        int balance = 0;
        int total = 0;
        int start = 0;
        int restarts = 0;
        int steps = 0;
        for (int at = 0; at < gas.length; at++) {
            steps++;
            int net = gas[at] - cost[at];
            balance += net;
            total += net;
            if (balance < 0) {
                restarts++;
                start = at + 1;
                balance = 0;
            }
        }
        return new Run(total >= 0 && gas.length > 0 ? start % gas.length : -1, restarts, steps);
    }
```

## Pitfalls

- Restarting at the failing point instead of the one after it, which counts that point twice.
- Returning the candidate start without checking the total, which reports a start on a circuit that cannot be closed.
- Treating the total as the answer. It decides whether a start exists, not which one.
- Assuming the argument survives a choice. When the walk may skip a point, the balance no longer describes the state, and a heap or a table is needed.
- Reading the walk twice when one pass is enough, which turns a linear reading into a quadratic one.

## Where to read next

- [Gas Station](../21-greedy-algorithms/notes/09-gas-station.md)
- [Why the restart is safe](../21-greedy-algorithms/explanations/gsn-restart.md)
- [The total, and where the restart stops working](../21-greedy-algorithms/explanations/gsn-total.md)
- [Gas Station](../21-greedy-algorithms/solutions/gas-station-134.md)
- [Minimum Number of Refueling Stops](../21-greedy-algorithms/solutions/minimum-number-of-refueling-stops-871.md)
- [Kadane](../patterns/kadane.md)
