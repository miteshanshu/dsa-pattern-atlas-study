# 21. Stock Profit With Unlimited Transactions

## The problem in one line

Given one price per day, one share held at most, and any number of fee-free trades, find the largest profit possible.

## The two readings

A trade from day a to day b earns the price at b minus the price at a, which is the same as adding up every day-to-day change inside that stretch. A strategy that holds at most one share can collect each day's change at most once, so no strategy can earn more than the sum of all the positive changes. Buying at the start of every rising stretch and selling at its end earns exactly that sum, so the bound and the construction meet and the answer is the sum of the positive changes.

The second reading walks the curve instead of the changes. Find a valley, buy there, follow the price up to the next peak, sell there, and repeat. It collects the same rises and, unlike the sum, it names the days.

The two readings agree on every case the row checks, which is the point: one states the answer as an accounting identity and the other shows the trades that realise it.

## On the lesson runs

The lesson is 7, 1, 5, 3, 6, 4. The changes are minus six, plus four, minus two, plus three and minus two, so the positive changes add to 7. The peak walk buys on day 1 at 1 and sells on day 2 at 5 for 4, then buys on day 3 at 3 and sells on day 4 at 6 for 3, which is 7 as well, and the trades are 1-2 and 3-4.

Flat prices, 3, 3, 3, earn nothing because no change is positive. Falling prices, 5, 4, 3, earn nothing for the same reason. A single rise from 1 to 5 earns 4 and needs exactly one trade, which is why the number of trades can be smaller than the number of positive changes. A single day earns nothing, and so does an empty series.

Two hundred random series agree with a search that tries buying, selling and waiting on every day.

## The code

The sum reading, which is the one the row is built around:

```java
    /** The largest profit from unlimited fee-free trades, from the sum of the positive daily changes. */
    public static int maxProfit(int[] prices) {
        int profit = 0;
        for (int day = 1; day < prices.length; day++) {
            if (prices[day] > prices[day - 1]) {
                profit += prices[day] - prices[day - 1];
            }
        }
        return profit;
    }
```

## What it costs

One pass over the prices and one number, so the time is linear and the extra space is constant. The peak reading is also one pass, and it keeps the buy and sell days instead of only the total.

## Where to read next

- [Why the sum is the answer](../explanations/stp-sum.md)
- [The valley and peak walk](../explanations/stp-peaks.md)
- [The readings side by side](../comparisons/stp-forms.md)
- [The ledger](../worked-examples/stp-ledger.md)
- [Practice](../problem-sets/stp-practice.md)
- [Greedy by positive daily rises](../../patterns/stock-positive-rises-greedy.md), the guide this row reuses
- [Chapter 21](../README.md)

![Diagram: stock profit with unlimited transactions](../diagrams/21-stock-profit-with-unlimited-transactions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Write down the daily price changes] --> B[Keep every positive change]
    B --> C[Drop every negative change]
    C --> D[The kept changes add to the best profit]
    D --> E[The peak walk names the trades]
```

</details>
