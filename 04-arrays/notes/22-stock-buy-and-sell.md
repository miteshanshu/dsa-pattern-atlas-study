# Stock Buy & Sell

[Arrays](../README.md) | [Root](../../README.md)

A price array does not tell me how often I can trade. I read that rule before choosing an algorithm. The same prices `[7,1,5,3,6,4]` give profit 5 with one transaction and 7 with unlimited fee-free transactions. Both answers are correct under different contracts.

This source row maps **Minimum Price Tracking**, **Greedy** and **State-Based DP**. Each has its own guide below. This is an offline array problem with all prices known, not advice or a prediction about real markets.

## Why these approaches exist

Trying every earlier buy for every sale repeats work. For one transaction, only the cheapest earlier buy matters. With unlimited fee-free trades, the answer separates into independent daily rises. Fees or waiting rules couple the days again, so I keep the best balance for each legal state.

## Prerequisites

Know [array traversal](01-array-traversal.md), [minimum tracking](03-maximum-and-minimum-element.md) and [maximum subarray](12-maximum-subarray-sum.md). The later DP topic is a roadmap, not a claim that it is finished. The recurrence is derived here without requiring those later notes.

## Choose from the contract

| Trading rule | Method |
| --- | --- |
| One transaction | Earlier minimum |
| Unlimited, no fee or cooldown | Positive daily rises |
| Unlimited with fee | Cash/hold DP |
| One-day cooldown | Ready/hold/sold DP |

All four scans take Theta(n) time and O(1) auxiliary space.

The full unlimited DP table uses Theta(n) auxiliary space. Input validation adds one linear pass to each method, not a different asymptotic bound. A scan still reads falling input, so best-case time is linear too.

![Diagram: 22 stock buy and sell](../diagrams/22-stock-buy-and-sell.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read trade count, fee and waiting rules] --> B[One transaction: earlier minimum]
    B -. another contract .-> C[Unlimited, no fee or wait: positive daily rises]
    C -. another contract .-> D[Unlimited with fee: cash and hold]
    D -. another contract .-> E[One-day cooldown: ready, hold and sold]
    E --> F[Return only completed profit]
```

</details>

Editable [diagram](../diagrams/22-stock-buy-and-sell.mmd).

## Straightforward baselines

For one trade, enumerate every pair `buy < sell`, compute the difference, and keep a positive best. There are n(n-1)/2 pairs. `onePairScan` is Theta(n squared) time and O(1) live auxiliary space. It returns a trade record, not an array of all pairs. It allocates replacement records on improvements; those allocations do not mean all records stay live.

For repeated trading, enumerate legal daily actions: rest, buy when empty, sell when holding. Reject paths that finish holding a share. That search is exponential without memoization and has O(n) recursion depth. The test oracle uses it only on small arrays. Production uses iterative DP instead.

## One trade: remove repeated minimum searches

For sale day i, the best buy is the minimum over days 0 through i-1. All earlier choices lose to that minimum for the same sale price. Compare today's sale against the saved minimum before allowing today's price to become a future buy. Keep the best profit over all sale days.

| Day | Price | Min before | Gain | Best |
| --- | --- | --- | --- | --- |
| 0 | 7 | none | none | 0 |
| 1 | 1 | 7 | -6 | 0 |
| 2 | 5 | 1 at day 1 | 4 | 4 |
| 3 | 3 | 1 at day 1 | 2 | 4 |
| 4 | 6 | 1 at day 1 | 5 | 5 |
| 5 | 4 | 1 at day 1 | 3 | 5 |

Result is buy 1, sell 4, profit 5. For `[9,7,2]`, global maximum minus global minimum is 7, but that would sell before buying. The legal answer is 0.

See [Minimum Price Tracking](../../patterns/minimum-price-tracking.md) for the proof, exact tie rule and implementation.

## Unlimited trading: separate the rises

The daily differences are `-6,+4,-2,+3,-2`. Collect 4 and 3, giving 7. An interval's profit is the sum of its daily differences. No strategy can collect more than every positive difference, and buying at each rising run's start and selling at its end reaches that bound.

This argument needs unlimited transactions, one share at most, no fee and no cooldown. With `[1,3,2,4]` and fee 2, summing rises gives 4 before fees, but the best legal net profit is 1 from holding 1 to 4. Splitting into two trades pays two fees and gets 0. See [positive-rises Greedy](../../patterns/stock-positive-rises-greedy.md).

## State-Based DP: remember what changes tomorrow

`cash` is the best balance after a day with no share. `hold` is the best balance after a day with one share, excluding that share's liquidation value. They represent different possible histories, not two simultaneous holdings.

For unlimited no-fee trades:

- `newCash = max(oldCash, oldHold + price)`.
- `newHold = max(oldHold, oldCash - price)`.

Each transition is rest, sell or buy. Keep yesterday's values until both new values are computed. Initialize day 0 as cash 0 and hold-price 0. Return cash, because an unfinished holding is not completed profit.

| Day | Price | Cash | Hold |
| --- | --- | --- | --- |
| 0 | 7 | 0 | -7 |
| 1 | 1 | 0 | -1 |
| 2 | 5 | 4 | -1 |
| 3 | 3 | 4 | 1 |
| 4 | 6 | 7 | 1 |
| 5 | 4 | 7 | 3 |

A positive hold balance is possible after earlier completed trades. It is not itself the answer. See [cash/hold DP](../../patterns/stock-cash-hold-state-dp.md) and the [cooldown worked example](../../worked-examples/stock-cooldown-ready-sold.md).

## Runnable Java and contracts

[StockTrading.java](../src/main/java/atlas/arrays/StockTrading.java) contains pair enumeration, minimum tracking, greedy, full-table DP, compressed DP, fee DP and cooldown DP. [StockTradingDemo.java](../src/main/java/atlas/arrays/StockTradingDemo.java) runs concrete examples. [Tests](../src/test/java/atlas/arrays/StockTradingTest.java) compare against independent legal-action enumeration, not only another optimized recurrence.

The checked library accepts non-negative int prices. Null throws. Empty or one day returns 0, and one-trade output uses `Trade(-1,-1,0)` when no positive trade exists. Inputs are never changed. Negative prices and negative fees throw. Fee validation applies even to empty input.

Profits are long. `[0,Integer.MAX_VALUE,0,Integer.MAX_VALUE]` has unlimited profit 4294967294. Cast before subtraction, not after an overflowing int expression. At most floor(n/2) positive trades suffice, each at most Integer.MAX_VALUE, so all balances fit long for any Java int-indexed array. The adapters use `Math.toIntExact` only under the official finite constraints.

## Edge cases and mistakes

- Do not sort prices. That destroys chronological order.
- A decreasing or flat array allows no trade and profit 0.
- Equal minima keep the earliest buy. Equal positive profits keep the first sale encountered.
- One-trade tracking must not buy again with a previous trade's profit.
- Fees are charged once per completed transaction, not once per day or twice per trade.
- A cooldown needs more history than unrestricted cash/hold.
- Never initialize a holding state to 0 for free stock.
- An integer minimum sentinel is not real negative infinity. Adding or subtracting from it can overflow. This implementation starts at a reachable day 0 state instead.

## Practice, hints and separate solutions

- Easy: [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/), earlier minimum and one trade.
- Medium: [122. Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/), Greedy versus two-state DP.
- Medium: [714. Best Time to Buy and Sell Stock with Transaction Fee](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/), a fee couples adjacent rises.
- Medium: [309. Best Time to Buy and Sell Stock with Cooldown](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/), sold yesterday cannot buy today.

All four official statements, current metadata and Java signatures were checked 23 November 2026. They are free. There is no forced Hard entry for a source row that these problems cover well. [Progressive hints and solutions](../../problem-sets/stock-trading-contracts.md) keep the reasoning separate. These are local adapter tests, not a claim of judge submission or personal solving history.

## Revision

First count allowed transactions. Then check fees, cooldown and holding limits. Prove that earlier history is summarized by a minimum or a state balance before dropping it. Return completed profit and keep arithmetic wide.

## Interview questions

1. Why is global max minus global min invalid? Give a decreasing example.
2. Prove the sum-of-positive-differences upper bound and an achieving strategy.
3. Why can hold be positive without representing completed profit?
4. Which transition changes for a fee? Which changes for a cooldown?
5. Why do two optimized algorithms agreeing not establish correctness by themselves?

## Related concepts

Stock profit with one trade is a maximum-subarray problem on adjacent differences when the empty choice is allowed. This is a relationship, not permission to use the unlimited greedy answer for one trade. Next source row is [Trapping Rain Water](../README.md), still roadmap-only. DP and Greedy are later topic indexes.
