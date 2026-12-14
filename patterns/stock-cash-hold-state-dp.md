# Stock Cash/Hold State-Based DP

[Source note](../04-arrays/notes/22-stock-buy-and-sell.md) | [Root](../README.md)

I keep one best balance per legal ending state. Two histories that end on the same day with the same holding status have the same future options in the unlimited no-cooldown contract. The lower balance can never overtake the higher one under an identical future action sequence. That is why discarding it is safe.

## Recognition, state and conditions

Use this when choices today affect what I may do tomorrow. `cash[i]` is the maximum sales-minus-purchases balance after day i with no share. `hold[i]` is the maximum balance after day i with one share, not including any hypothetical final sale. There is at most one share held. Trades are optional. A nonnegative transaction fee can be included once per sale. A cooldown requires extra state, and a transaction cap requires a count as well.

## Derive the recurrence

To end empty today, either rest from yesterday's cash or sell yesterday's share. To end holding, either keep yesterday's share or buy using yesterday's cash. These alternatives cover all legal endings and are mutually exclusive as descriptions of today's last action. Take the maximum balance among the alternatives.

- `newCash = max(oldCash, oldHold + price - fee)`.
- `newHold = max(oldHold, oldCash - price)`.

At day 0, cash is 0 and hold is `-price[0]`. For empty input return 0 first. There is no invented free holding and no arithmetic on a fake negative-infinity sentinel. The result is final cash because the objective counts completed trades only.

![Diagram: stock cash hold state dp](diagrams/stock-cash-hold-state-dp.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Cash alternative 1: rest from old cash] -. or .-> B[Cash alternative 2: sell old hold plus price minus fee]
    B -. next state .-> C[Hold alternative 1: keep old hold]
    C -. or .-> D[Hold alternative 2: buy from old cash minus price]
```

</details>

[Editable diagram](diagrams/stock-cash-hold-state-dp.mmd). Dotted arrows order the alternatives for reading, not time. Take the maximum for each destination state using only yesterday's values.

## From exhaustive search to a table

A recursive baseline branches on rest, buy or sell when legal. Many branches reach the same day and holding status with worse balances. Storing only the best value gives two states per day. A full `long[n][2]` table costs Theta(n) space and time. Only the previous row is needed, so two rolling balances reduce auxiliary space to O(1) while keeping Theta(n) time.

[StockTrading.unlimitedTable](../04-arrays/src/main/java/atlas/arrays/StockTrading.java) keeps the complete no-fee table. `unlimitedStates` calls the fee implementation with 0. That shares the same recurrence deliberately; the independent test oracle enumerates action schedules instead of reusing it.

## Template implementation

```java
public static long withFee(int[] prices, int fee) {
    validate(prices);
    if (fee < 0) throw new IllegalArgumentException("negative fee");
    if (prices.length == 0) return 0;
    long cash = 0, hold = -(long) prices[0];
    for (int day = 1; day < prices.length; day++) {
      long nextCash = Math.max(cash, hold + prices[day] - fee);
      long nextHold = Math.max(hold, cash - prices[day]);
      cash = nextCash;
      hold = nextHold;
    }
    return cash;
  }
```

This method is part of the checked [StockTrading](../04-arrays/src/main/java/atlas/arrays/StockTrading.java) class. Shared validation rejects null, negative prices and negative fee. Empty prices with a negative fee still reject. Input is not changed.

`nextHold` uses old cash, not the newly assigned cash. In this narrow nonnegative-fee problem some same-day updates happen to preserve the answer, but preserving the actual previous-day recurrence is easier to prove and safer when the contract changes. Subtracting fee at buy instead of sale can also be correct, but the base holding value must then include that fee. Never mix the two conventions or charge twice.

## Fee dry run

For `[1,3,2,8,4,9]`, fee 2:

| Day | Price | Cash | Hold |
| --- | --- | --- | --- |
| 0 | 1 | 0 | -1 |
| 1 | 3 | 0 | -1 |
| 2 | 2 | 0 | -1 |
| 3 | 8 | 5 | -1 |
| 4 | 4 | 5 | 1 |
| 5 | 9 | 8 | 1 |

At day 4, buying from cash 5 leaves balance 1 while holding. At day 5, selling that holding adds 9 and pays 2, giving 8. Returning hold 1 would confuse cashflow while holding with completed profit. Buying at 1 and selling at 8 earns 5 after fee, then buying at 4 and selling at 9 earns 3.

## Why two states can fail

For one transaction, buying from unrestricted cash permits spending profit from an earlier completed trade, so it solves the wrong contract. A one-trade holding balance is instead the best `-price` seen, matching [minimum tracking](minimum-price-tracking.md). For a cooldown, empty yesterday is not enough information: was that emptiness from selling yesterday or from waiting? Split it into [ready and sold](../worked-examples/stock-cooldown-ready-sold.md).

A finite transaction cap similarly needs a count of started or completed trades. Either convention can work if definitions, initialization and transitions agree. It is not inherently wrong to count on sale. Finite-cap implementations belong to their later source rows, not this row's reviewed coverage.

## Boundaries, numeric safety and costs

A single price has cash 0, regardless of its value. All downward prices produce 0. The fee can exceed every possible trade gain, making no trade optimal. Price 0 is allowed by the library even though 714 excludes it. long handles accumulated profit beyond int. With nonnegative int prices and nonnegative fee, no optimal schedule needs more than floor(n/2) positive trades, so its balance remains safely below long bounds. There is no recursive stack in production.

The full table is useful for teaching, but do not use it when only the final value is required and memory is tight. Rolling DP still scans every price, so ordered or flat arrays do not make it sublinear.

## Practice and revision

Use 122 to compare DP with [Greedy](stock-positive-rises-greedy.md). Use 714 to see why states survive a fee. Use 309 to see why states must change for a cooldown. All have [separate hints and solutions](../problem-sets/stock-trading-contracts.md). Ask in an interview: what makes two histories equivalent for the future? If their future legal actions differ, they cannot share this state.
