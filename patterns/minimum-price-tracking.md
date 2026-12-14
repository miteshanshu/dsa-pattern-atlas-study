# Minimum Price Tracking

[Source note](../04-arrays/notes/22-stock-buy-and-sell.md) | [Root](../README.md)

If I can finish at most one trade, I only need the cheapest legal buy before each sale. A low price that appears after a sale cannot help that sale.

## Recognition and conditions

Use this when the answer is one later value minus one earlier value, with an optional empty answer. Prices stay in chronological order. There is no fee, short sale, second transaction or required negative trade in this contract. If the question permits repeated trading, a single minimum is not enough to compute its total profit.

## From pairs to a running minimum

The pair baseline tries n(n-1)/2 earlier-buy/later-sale pairs. Fix a sale day. Among all earlier buys, the smallest price maximizes that day's profit. Reusing that minimum removes an entire inner loop.

Before processing sale i, `minimumDay` is the earliest index of the minimum price in `[0,i)`. `best` is the best positive trade with sale before i, with first sale then earliest buy as tie order. The candidate covers every trade ending at i. A strict improvement changes best. Updating the minimum afterward establishes the next prefix invariant. Induction covers every legal sale and the no-trade choice.

![Diagram: minimum price tracking](diagrams/minimum-price-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Day 0 price 7: minimum 7] --> B[Day 1 price 1: gain -6 then minimum 1]
    B --> C[Day 2 price 5: gain 4, best 4]
    C --> D[Day 3 price 3: gain 2, keep best 4]
    D --> E[Day 4 price 6: gain 5, best 5]
    E --> F[Day 5 price 4: gain 3, answer 5]
```

</details>

[Editable diagram](diagrams/minimum-price-tracking.mmd).

## Template implementation

```java
public static Trade oneMinimum(int[] prices) {
    validate(prices);
    Trade best = new Trade(-1, -1, 0);
    int minimumDay = 0;
    for (int sell = 1; sell < prices.length; sell++) {
      long gain = (long) prices[sell] - prices[minimumDay];
      if (gain > best.profit()) best = new Trade(minimumDay, sell, gain);
      if (prices[sell] < prices[minimumDay]) minimumDay = sell;
    }
    return best;
  }
```

This is the exact method in [StockTrading](../04-arrays/src/main/java/atlas/arrays/StockTrading.java), with the shared price validation and Trade record there. The full class is the runnable source; this method alone is not a standalone judge class.

## Dry run with a changing minimum

For `[5,2,2,6,1,5]`, sale 1 has gain -3 and changes minimum to day 1. Sale 2 has gain 0 and retains day 1. Sale 3 gives 4, so best is `(1,3,4)`. Sale 4 gives -1 and then changes minimum to day 4. Sale 5 gives 4, a tie, so the first sale remains 3. Choosing `<=` when updating the minimum would change the documented earliest-buy tie rule.

## Cost and boundaries

The scan is Theta(n), including validation, and O(1) live auxiliary space. Empty and one-day arrays do not enter the sale loop. `minimumDay=0` is never dereferenced for empty input. Differences are long before subtraction. Prices are nonnegative; negatives reject before the scan.

The pair baseline and linear scan return identical full Trade records in tests. That tests dates and ties, not just profit. A no-profit array returns `(-1,-1,0)`, never an invalid buy/sell pair with an invented loss.

## Variants, failures and alternatives

A required transaction needs a different initial best and a policy for fewer than two days. It can have a negative answer. Unlimited no-fee trades need [positive rises](stock-positive-rises-greedy.md). Fees, cooldowns or transaction limits need a suitable [state model](stock-cash-hold-state-dp.md). A fixed buy/sell distance needs a window-aware structure, not an unrestricted prefix minimum.

For revision, ask: which prior values are legal, and why does only their minimum matter? Practice 121 and its [hints/solution](../problem-sets/stock-trading-contracts.md). This is also a useful way to recognize maximum gain over ordered events outside stock wording, provided the same one-pair contract holds.
