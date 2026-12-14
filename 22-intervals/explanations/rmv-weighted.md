# When the intervals carry weights

## The rule

The sort still decides the order, but the choice stops being greedy. A heavy interval may be worth more than the two light intervals that fit around it, so the program has to compare keeping it with skipping it, and that comparison is a dynamic program over the end order.

The state is the best total up to each position in the end order. For the interval at position i, the program looks for the last interval that finishes before this one starts, and compares skipping it against taking it plus the best total up to that earlier position.

```java
        int[] best = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int[] interval = intervals[order[i - 1]];
            int previous = lastIndexEndingBefore(ends, interval[0], touchingAllowed, i - 1);
            best[i] = Math.max(best[i - 1], weight[order[i - 1]] + best[previous + 1]);
        }
        return best[n];
```

## Why the search is a binary search

The ends are already sorted, so the last interval that finishes before a given start is found by bisecting the sorted ends rather than by walking back. The walk back is the quadratic reading the row keeps as its check, and the two agree on every random collection.

## The boundary is a parameter

Whether an interval may start exactly when the previous one ends decides the answer, so the row passes it in rather than assuming it. The demo prints both readings for the same four weighted intervals: ten when touching is not allowed, fourteen when it is. The taxi practice problem is half-open and the events practice problem is closed, and they differ by exactly that flag.

## The budget version

The at-most-k reading keeps a second dimension, the number of intervals used so far, and fills it the same way. With a budget of one it answers the single heaviest interval; with a budget as large as the list it answers the unbudgeted problem, which the tests check.

## What it costs

The binary-search version costs a sort plus a logarithm for each interval; the quadratic scan costs the square of the count. The at-most-k version costs the count times the budget.

![Diagram: the weighted reading](../diagrams/rmv-weighted.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the right end] --> B[Find the last end before this start]
    B --> C[Skip it or take it]
    C --> D[Best total at each position]
```

</details>
