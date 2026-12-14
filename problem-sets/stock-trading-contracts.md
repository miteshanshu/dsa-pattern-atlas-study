# Stock Trading Contracts: Practice and Solutions

[Source note](../04-arrays/notes/22-stock-buy-and-sell.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)

These problems look similar because they all contain prices. Their trading rules choose the algorithm. The hints stop before the solution so I can check the contract myself.


![Diagram: stock trading contracts](diagrams/stock-trading-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[121: one transaction] --> B[Earlier minimum, profit 5 on common prices]
    B -. compare next contract .-> C[122: unlimited no fee] --> D[Daily rises or states, profit 7 on common prices]
    D -. add fee .-> E[714: a fee per transaction] --> F[Cash and hold, charge once at sale]
    F -. cooldown instead .-> G[309: wait after sale] --> H[Ready, hold and sold, no immediate rebuy]
```

</details>

[Editable comparison](diagrams/stock-trading-contracts.mmd). Common prices are `[7,1,5,3,6,4]`.

## Easy: 121. Best Time to Buy and Sell Stock

[Official free problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/). At most one transaction, buy before a different future sale day. n 1..100000, prices 0..10000. Answer 0 if no profit. Required concepts: traversal and prefix minimum. [Adapter](../04-arrays/src/main/java/atlas/arrays/adapters/stockone/Solution.java).

Hint 1: fix the sale day. Which earlier buy is best?

Hint 2: updating an earlier minimum avoids searching the whole prefix again.

Hint 3: evaluate today's sale before changing the prefix minimum.

### Separate solution

Enumerate legal pairs for the O(n squared) baseline. For each sale, replace the inner buy loop with the minimum among earlier days. Keep best 0 so a falling array makes no trade. This is [Minimum Price Tracking](../patterns/minimum-price-tracking.md), Theta(n) time including checked validation and O(1) auxiliary space. The library also returns dates and a deterministic tie rule; the official adapter returns only profit.

Official examples: `[7,1,5,3,6,4]` gives 5, `[7,6,4,3,1]` gives 0. The finite official bound is 10000, so the long library result converts safely to int. No sort is allowed because days carry meaning.

## Medium: 122. Best Time to Buy and Sell Stock II

[Official free problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/). Unlimited transactions, at most one share held, same-day sell/rebuy permitted. n 1..30000, prices 0..10000. Current official difficulty is Medium. [Adapter](../04-arrays/src/main/java/atlas/arrays/adapters/stockmany/Solution.java).

Hint 1: write profit over one interval as adjacent differences.

Hint 2: can any strategy collect a daily rise twice with one share?

Hint 3: prove an upper bound, then combine adjacent rises into legal held intervals.

### Separate solution

[Greedy](../patterns/stock-positive-rises-greedy.md) adds every positive daily difference. The telescoping upper bound and rising-run construction prove optimality. Alternatively use [cash/hold DP](../patterns/stock-cash-hold-state-dp.md), which the adapter does to make its relation to 714 explicit. Both are Theta(n) time and O(1) auxiliary space; the teaching full-table version uses Theta(n) space.

Official examples: `[7,1,5,3,6,4]` gives 7; `[1,2,3,4,5]` gives 4; `[7,6,4,3,1]` gives 0. At most 15000 positive trades of gain 10000 are needed, so 150000000 is a safe finite output bound. A larger int-price library input can exceed int and stays long.

## Medium: 714. Best Time to Buy and Sell Stock with Transaction Fee

[Official free problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/). Unlimited transactions, no simultaneous holdings, one fee per buy-sale pair. n 1..50000, prices 1..49999, fee 0..49999. [Adapter](../04-arrays/src/main/java/atlas/arrays/adapters/stockfee/Solution.java).

Hint 1: the smallest dip may not justify a second fee.

Hint 2: identify the two possible holding statuses after a day.

Hint 3: sell from yesterday's hold and subtract the fee exactly once.

### Separate solution

Use newCash=max(oldCash,oldHold+price-fee) and newHold=max(oldHold,oldCash-price). Start with reachable day 0 states `cash=0` and `hold=-prices[0]`. The state-dominance argument in the [DP guide](../patterns/stock-cash-hold-state-dp.md) proves correctness. Theta(n) time, O(1) auxiliary space. Returning cash rejects unfinished holdings.

Official examples: `[1,3,2,8,4,9]`,fee 2 gives 8; `[1,3,7,5,10,3]`,fee 3 gives 6. At most 25000 gains of 49998 give 1249950000 before fees, so int output fits. Intermediate library values remain long. Negative fee is not a rebate contract here and is rejected.

## Medium: 309. Best Time to Buy and Sell Stock with Cooldown

[Official free problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/). Cannot buy the day after selling. n 1..5000, prices 0..1000. [Adapter](../04-arrays/src/main/java/atlas/arrays/adapters/stockcooldown/Solution.java).

Hint 1: two empty histories can have different permissions tomorrow.

Hint 2: separate ready from sold-today.

Hint 3: only yesterdayReady can fund today's buy.

### Separate solution

Track ready,hold,sold using the legal arrows in the [worked example](../worked-examples/stock-cooldown-ready-sold.md). A sale feeds tomorrow's ready, not tomorrow's hold. Return the best final empty state. Theta(n) time, O(1) auxiliary space. A generous bound ignoring cooldown is 2500*1000=2500000, so the official int output is safe.

Official examples: `[1,2,3,0,2]` gives 3; `[1]` gives 0. There is no need to force a Hard problem into this set. A finite transaction cap is a different extension with its own state count, not covered merely by these four adapters.

## Verification and next questions

All four complete official statements, free access metadata and exact Java signatures checked 23 November 2026. The nine official examples pass through local adapters. Additional tests enumerate 9841 price arrays through length 8 over 0,1,2 and 500 seeded arrays against an independent legal-schedule oracle; they test wide arithmetic, fees, cooldown, ties, no mutation and invalid input. This is not a judge submission claim or a claim of personal solved history.

Can you explain why unlimited no-fee trading has a greedy proof while fees need a different argument? Can you give a counterexample before changing the recurrence? Those questions test recognition more than memorizing a method name.
