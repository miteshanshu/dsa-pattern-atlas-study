# Cooldown: Ready, Hold and Sold

[Stock source note](../04-arrays/notes/22-stock-buy-and-sell.md) | [DP guide](../patterns/stock-cash-hold-state-dp.md) | [Root](../README.md)

With a one-day cooldown, selling today blocks buying tomorrow. Keeping only cash and hold forgets whether an empty balance is ready to buy. I separate those histories.

## State meanings after each day

- `ready`: empty, and allowed to buy on the next day.
- `hold`: one share held, balance excludes its value.
- `sold`: a share was sold today, so tomorrow must not buy.

Today's hold can come from yesterday's hold or yesterday's ready minus price. It cannot come from yesterday's sold. Today's ready can come from yesterday's ready or yesterday's sold after waiting out this day. Today's sold comes only from yesterday's hold plus price.

![Diagram: stock cooldown ready sold](diagrams/stock-cooldown-ready-sold.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[New ready: max of old ready and old sold] -. next state .-> B[New hold: max of old hold and old ready minus price]
    B -. next state .-> C[New sold: old hold plus price]
    C -. restriction .-> D[Old sold cannot fund a new buy]
```

</details>

[Editable source](diagrams/stock-cooldown-ready-sold.mmd). Dotted arrows order the state formulas for reading, not time. There is deliberately no old-sold term in new hold.

## Full dry run

For `[1,2,3,0,2]`:

| Day | Price | Ready | Hold | Sold |
| --- | --- | --- | --- | --- |
| 0 | 1 | 0 | -1 | impossible |
| 1 | 2 | 0 | -1 | 1 |
| 2 | 3 | 1 | -1 | 2 |
| 3 | 0 | 2 | 1 | -1 |
| 4 | 2 | 2 | 1 | 3 |

At day 2, ready 1 comes from the day 1 sale after waiting on day 2. Buying day 3 at 0 from that ready balance leaves hold 1. Selling day 4 gives 3. The alternative sale on day 2 for 2 makes day 3 a cooldown, so it cannot fund a day 3 purchase. The unrestricted answer 4 is illegal here.

An achieving schedule is buy day 0 at 1, sell day 1 at 2, wait day 2, buy day 3 at 0, sell day 4 at 2. Total 3. An optimized state balance does not itself store this path. This schedule is a separately checked witness, not a reconstruction API promise.

## Runnable implementation

```java
public static long cooldown(int[] prices) {
    validate(prices);
    if (prices.length == 0) return 0;
    long ready = 0, hold = -(long) prices[0];
    long sold = 0;
    boolean soldPossible = false;
    for (int day = 1; day < prices.length; day++) {
      long nextSold = hold + prices[day];
      long nextHold = Math.max(hold, ready - prices[day]);
      long nextReady = soldPossible ? Math.max(ready, sold) : ready;
      sold = nextSold;
      soldPossible = true;
      hold = nextHold;
      ready = nextReady;
    }
    return soldPossible ? Math.max(ready, sold) : ready;
  }
```

The method is in [StockTrading](../04-arrays/src/main/java/atlas/arrays/StockTrading.java). Day 0 sold is impossible. A boolean distinguishes that fact from a genuine zero-valued sale, without arithmetic on a sentinel. After day 1, a sale is always reachable by the legal history that bought day 0 and held. Its value can be negative, but no-trade ready 0 remains available. Return max(ready,sold), never hold.

## Correctness and cost

Inductively, each state contains the best balance for its stated ending condition. The listed transitions enumerate every legal last action. A lower balance in the same state cannot improve any common future continuation. The absent old-sold term in new hold is the cooldown restriction. Initialization covers every day 0 possibility; taking the best final empty state covers every completed schedule. This proves the result, including doing nothing.

The scan and validation are Theta(n), with O(1) auxiliary space. The brute-force schedule oracle is exponential and only used on small inputs. Empty and single-day input return 0. Null and negative prices reject. Prices remain unchanged. long balances avoid repeated-profit overflow.

## Mistakes, recognition and alternatives

Do not update ready and then let today's hold read it: that can reuse yesterday's sale too early. Preserve yesterday's three values until all next values exist. Do not return sold alone, because the best schedule might have sold earlier and now be ready. Do not force a final sale at a loss.

The two-state no-fee DP is preferable without cooldown; the [greedy scan](../patterns/stock-positive-rises-greedy.md) is even simpler when its proof applies. A longer cooldown needs more waiting history, not the same three-state recurrence without changes. For practice 309, start with the legal-state diagram before reading its [solution](../problem-sets/stock-trading-contracts.md).
