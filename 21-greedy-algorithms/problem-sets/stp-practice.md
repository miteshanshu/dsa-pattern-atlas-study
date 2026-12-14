# Practice

Two problems carry this row's reading into a second and a third job. Both are free on LeetCode and both were checked against the practice index before any page was written.

## 1911. Maximum Alternating Subsequence Sum

Medium. A subsequence's alternating sum adds its first, third and fifth values and subtracts its second, fourth and sixth. The task is the largest alternating sum of any subsequence.

The accounting is the row's own. An alternating sum of a subsequence is the first chosen value plus the differences between consecutive chosen values, so choosing a subsequence is choosing where to start and which rises to collect. Adding the first value and then every positive step is the largest possible sum, and that is the same sum of positive changes the stock row uses.

The difference from the stock row is the first value. The stock row starts at zero profit and collects only the changes, while this problem counts the first chosen value in full, so a rising series 1, 2, 3, 4, 5 gives 5 here and 4 there.

The row's examples print `q1911 first 7 brute 7`, `q1911 second 8 brute 8` and `q1911 third 10 brute 10`. The second is the rising case, where 5 plus three steps of one is 8.

Read more: [the solution](../solutions/maximum-alternating-subsequence-sum-1911.md).

## 188. Best Time to Buy and Sell Stock IV

Hard. The same price series, but at most k trades, so the sum of positive changes is no longer reachable once the rises outnumber the trades.

This is the problem that shows the limit of a greedy reading. A cap forces a choice between rises, and no single pass can decide which rises to drop without knowing what comes after. What survives is a table over the days and the number of trades finished: the best finished profit and the best profit while holding, for each count of trades, updated one day at a time.

The greedy reading is still the right answer when k is large enough, and the tests check that a cap at or above half the days gives exactly the unlimited answer.

The row's examples print `q188 first 7 brute 7`, `q188 second 1 brute 1` and `q188 third 2 brute 2`. In these three the cap happens not to bind; the tests cover the cases where it does, including a cap of zero.

Read more: [the solution](../solutions/best-time-to-buy-and-sell-stock-iv-188.md).

## What the two have in common

Both are about collecting rises. 1911 changes what the first value is worth, and the greedy reading survives with a different starting total. 188 caps how many rises can be taken, and the greedy reading stops being enough.

That pair is the useful shape for this chapter: a greedy reading holds while the choice stays local, and the moment a resource has to be allocated across choices, the reading becomes a table.

## Where to go next

- [The ledger](../worked-examples/stp-ledger.md)
- [The readings side by side](../comparisons/stp-forms.md)
- [Greedy by positive daily rises](../../patterns/stock-positive-rises-greedy.md)
- [Chapter 21](../README.md)

![Diagram: the practice route](../diagrams/stp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One accounting of rises] --> B[Add every positive change]
    B --> C[Count the first value in full]
    C --> D[Cap the number of trades]
    D --> E[A cap needs a table]
```

</details>
