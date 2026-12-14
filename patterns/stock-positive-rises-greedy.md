# Greedy by Positive Daily Rises

[Stock note](../04-arrays/notes/22-stock-buy-and-sell.md) | [Root](../README.md)

With unlimited fee-free trades, I can avoid every falling stretch and keep every rising stretch. The output here is total profit, not a reconstructed list of trades.

## Recognition and preconditions

There is one price per day, at most one share held, no fee, no cooldown, no transaction cap and no required trade. Same-day sell/rebuy does not change the value because it contributes zero. Consecutive rises can always be combined into one held interval.

## Upper bound and construction

A trade from a through b earns `p[b]-p[a]`, which telescopes to the daily changes inside that interval. If a strategy holds at most one share, it can collect a daily change at most once. Dropping negative contributions bounds its profit by the sum of all positive changes. Buy at each rising run's start and sell at its end. This achieves exactly that sum, so the upper bound is optimal.

![Diagram: stock positive rises greedy](diagrams/stock-positive-rises-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[7 to 1: skip fall] --> B[1 to 5: gain 4]
    B --> C[5 to 3: skip fall]
    C --> D[3 to 6: gain 3]
    D --> E[6 to 4: skip fall]
    E --> F[Unlimited fee-free total 7]
```

</details>

[Editable source](diagrams/stock-positive-rises-greedy.mmd).

## Template implementation

```java
public static long unlimitedGreedy(int[] prices) {
    validate(prices);
    long profit = 0;
    for (int day = 1; day < prices.length; day++) {
      profit += Math.max(0L, (long) prices[day] - prices[day - 1]);
    }
    return profit;
  }
```

The method belongs to [StockTrading](../04-arrays/src/main/java/atlas/arrays/StockTrading.java); shared validation is in that class. Cast the current price to long before subtracting the previous price. The running sum may exceed int even when each individual rise fits.

## Dry run and trade reconstruction limits

For `[1,2,3,2,2,5]`, differences are `+1,+1,-1,0,+3`. The running answer is 1,2,2,2,5. An achieving schedule buys day 0 and sells day 2 for 2, then buys day 4 and sells day 5 for 3. There can be many optimal schedules on plateaus. The implementation deliberately promises only value, not any particular schedule.

## Baseline and cost

The baseline enumerates all legal daily actions and discards unfinished holdings. It explores exponentially many histories without memoization. The greedy scan reads each adjacent pair once, Theta(n) time and O(1) auxiliary space. The input-validation pass is also linear. The [DP guide](stock-cash-hold-state-dp.md) computes the same value with a more general state model.

## Where it fails

One allowed trade: `[1,3,2,5]` has greedy sum 5 but best single profit 4. Fee 2: `[1,3,2,4]` has raw positive sum 4 but optimum net 1. Subtracting the fee from every daily rise is wrong too: it gives 0 here, while one longer trade gives 1. Cooldown: `[1,2,3,0,2]` gives 4 without waiting but only 3 with a one-day cooldown. These are contract failures, not implementation bugs in the valid no-fee method.

## Edge cases and mistakes

Empty, one day, equal prices and falling prices give 0. Never sort the array or count negative differences as recoverable losses. No buy can happen while another share is held. The upper-bound proof uses that one-share condition. If short selling or multiple shares are allowed, derive a new model.

## Revision and practice

Prove an upper bound first, then show a legal schedule attaining it. That is stronger than saying the local choice looks good. Use official 122, currently Medium, and compare its [separate solution](../problem-sets/stock-trading-contracts.md) with 121 before trying 714. See [minimum tracking](minimum-price-tracking.md) for one trade and [state DP](stock-cash-hold-state-dp.md) for dependent decisions.
