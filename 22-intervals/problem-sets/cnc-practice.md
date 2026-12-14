# Practice

## What the row practises

The row makes one pass that keeps a running value and reports the best it ever reached. The practice carries that shape in two settings where no events are involved: the best profit from one buy and a later sell, and the largest sum of a contiguous stretch.

## 121. Best Time to Buy and Sell Stock

Daily prices, and the largest profit from one buy followed by a later sell.

Hints:

1. A sale is worth its price minus the cheapest price before it.
2. Keep the cheapest price seen so far and the best profit so far.
3. A price lower than the cheapest resets the buy, and no profit is zero when prices only fall.

[The solution](../solutions/best-time-to-buy-and-sell-stock-121.md)

## 53. Maximum Subarray

An integer array, and the largest sum of a non-empty contiguous stretch.

Hints:

1. Every stretch ends somewhere, so ask for the best sum ending at each position.
2. The best sum ending here is the value alone or the previous best plus the value, whichever is larger.
3. The answer is the largest of those, and the array may be all negative.

[The solution](../solutions/maximum-subarray-53.md)

## What the two share with the row

Both keep one running value and one best-so-far, which is the sweep's count and its maximum with a different quantity. In all three, the answer is a property of the pass and never a value that has to be searched for afterwards.

## Where to read next

- [The lesson](../notes/11-maximum-concurrent-events.md)
- [The ledger](../worked-examples/cnc-ledger.md)

![Diagram: the practice](../diagrams/cnc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[121: the cheapest price so far] --> B[The best profit so far]
    B[The best profit so far] --> C[53: the best sum ending here]
    C[53: the best sum ending here] --> D[The best sum so far]
```

</details>
