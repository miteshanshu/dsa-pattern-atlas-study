# 188. Best Time to Buy and Sell Stock IV

## The statement

Given a price series and a cap k, return the largest profit from at most k trades, where a trade buys one share and later sells it and no two trades overlap.

## Hints

1. With no cap the answer is the sum of the positive changes; a cap breaks that sum apart.
2. Carry two numbers per trade count: the best profit with that many trades finished, and the best profit with that many started and a share held.
3. Update the counts backwards so each day uses the previous day's state.

## The solution

```java
    /** The largest profit from at most k trades. */
    public static int maxProfit(int k, int[] prices) {
        int n = prices.length;
        if (n == 0 || k == 0) {
            return 0;
        }
        int limit = Math.min(k, n / 2);
        int[] cash = new int[limit + 1];
        int[] hold = new int[limit + 1];
        for (int j = 0; j <= limit; j++) {
            hold[j] = Integer.MIN_VALUE / 2;
        }
        for (int price : prices) {
            for (int j = limit; j >= 1; j--) {
                cash[j] = Math.max(cash[j], hold[j] + price);
                hold[j] = Math.max(hold[j], cash[j - 1] - price);
            }
        }
        int best = 0;
        for (int j = 0; j <= limit; j++) {
            best = Math.max(best, cash[j]);
        }
        return best;
    }
```

## What it costs

One pass over the prices and one pass over the trade counts for each day, so the time is the number of days times the smaller of k and half the days, and the extra space is two arrays of that size. The cap is clipped at half the days because no strategy can finish more trades than that.

## On the official examples

- Two trades on `3, 2, 6, 5, 0, 3` give 7: buy at 2 and sell at 6, then buy at 0 and sell at 3.
- One trade on `1, 2` gives 1.
- Two trades on `2, 4, 1` give 2: buy at 2 and sell at 4, and the last day offers nothing.

The demo prints these as `q188 first 7 brute 7`, `q188 second 1 brute 1` and `q188 third 2 brute 2`.

## Why the greedy sum is not enough

The row's own problem sums every positive change because each change can be collected once. A cap of k limits how many stretches can be held, so the sum has to be split into at most k stretches, and the best split depends on which rises are worth pairing.

The two-state table answers that. `cash[j]` is the best profit with j trades finished, `hold[j]` is the best with j trades started and a share held, and each day either keeps the state or moves between them by selling or buying. Iterating the counts backwards is what keeps each day from using a state it has already updated.

The tests check the table against a search that carries the trade count, and they check that a cap at or above half the days returns exactly the unlimited answer, which is the boundary where the greedy reading becomes right again.

## Where to read next

- [Practice](../problem-sets/stp-practice.md)
- [Why the sum is the answer](../explanations/stp-sum.md)
- [Greedy by positive daily rises](../../patterns/stock-positive-rises-greedy.md)
- [Chapter 21](../README.md)

![Diagram: at most k trades](../diagrams/stp-solution-188.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Two states per trade count] --> B[Cash is the best profit finished]
    B --> C[Hold is the best profit holding]
    C --> D[Each day sells or buys or waits]
    D --> E[Update the counts backwards]
```

</details>
