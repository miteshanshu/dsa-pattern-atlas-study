[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 1029. Two City Scheduling

## The statement

There are twice as many people as places in each of two cities, and every person has a cost for each city. Send exactly half the people to each city and return the smallest total cost.

## Hints

1. Sending a person to the second city instead of the first changes the total by the difference of the two costs, so the difference is what the choice turns on.
2. Sorting by that difference puts the people who gain most from the first city first.
3. Taking the first half for the first city and the rest for the second keeps both halves even and is never worse than any other split.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/** LeetCode 1029. Two City Scheduling. */
public final class Q1029 {

    private Q1029() {
    }

    /**
     * Returns the smallest cost of flying half the people to each city.
     *
     * <p>The reading is the row's exchange argument: the cost of sending a person to the second city
     * instead of the first is the difference of the two costs, so sorting by that difference and
     * sending the first half to the first city puts the people who gain most from the first city
     * there. Swapping any two people across the halves never lowers the total once the order is by
     * the difference, which is what makes the sort safe.</p>
     */
    public static int twoCitySchedCost(int[][] costs) {
        int n = costs.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(costs[one][0] - costs[one][1],
                costs[other][0] - costs[other][1]));
        int total = 0;
        for (int place = 0; place < n; place++) {
            total += place < n / 2 ? costs[order[place]][0] : costs[order[place]][1];
        }
        return total;
    }
}
```

## What it costs

The sort costs the people times the logarithm of the people, and the total is one pass after it, so the reading is the sort and nothing else. The costs are added into an int because the statement keeps them small, and the comparison uses the difference of two costs, which is what the sort key is.

## On the official examples

- The four pairs 10 and 20, 30 and 200, 400 and 50, 30 and 20 cost 110.
- The six pairs in the second example cost 1859.

## Why the split is safe

Take any plan that sends two people to the cities the other way round from the sorted order. Swapping them keeps one person in each city, so the plan is still valid, and the change in the total is the difference of their two differences, which the sorted order makes non-negative. So the swap never costs anything, and by repeating it every plan can be turned into the sorted one without a loss.

![Diagram: sort by the difference and split](../diagrams/gfd-solution-1029.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The key is the difference of the two costs] --> B[Sort by the difference]
  B[Sort by the difference] --> C[The first half goes to the first city]
  C[The first half goes to the first city] --> D[The swap never costs anything]
```

</details>

## Where to read next

- [Exchange Argument](../../patterns/exchange-argument.md)
- [Lemonade Change](lemonade-change-860.md)
- [The row that teaches the reading](../notes/01-greedy-fundamentals.md)
