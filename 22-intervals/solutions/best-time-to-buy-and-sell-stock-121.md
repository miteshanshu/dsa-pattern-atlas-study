# 121. Best Time to Buy and Sell Stock

## The statement

Daily prices, and the largest profit from buying on one day and selling on a later day, or zero when no profit is possible.

## Hints

1. A sale is worth its price minus the cheapest price before it.
2. Keep the cheapest price seen so far and the best profit so far.
3. A price lower than the cheapest resets the buy, and the answer is zero when prices only fall.

## The solution

```java
    /** The largest profit from one buy followed by a later sell, or zero when no profit is possible. */
    public static int maxProfit(int[] prices) {
        int cheapest = Integer.MAX_VALUE;
        int best = 0;
        for (int price : prices) {
            if (price < cheapest) {
                cheapest = price;
```

## Why one pass is enough

At each price, the best sale ending there is that price minus the cheapest price before it, so keeping the cheapest seen is enough to price every sale. The best over all days is then the answer, and nothing has to be revisited.

## What it costs

One pass over the prices and constant extra space.

## On the official examples

The prices 7, 1, 5, 3, 6, 4 answer 5, buying at 1 and selling at 6. The prices 7, 6, 4, 3, 1 answer 0, because every later price is lower.

## Where to read next

- [Practice](../problem-sets/cnc-practice.md)
- [The lesson](../notes/11-maximum-concurrent-events.md)

![Diagram: Best Time to Buy and Sell Stock](../diagrams/cnc-solution-121.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Walk the prices] --> B[Keep the cheapest so far]
    B[Keep the cheapest so far] --> C[Price the sale at this day]
    C[Price the sale at this day] --> D[Keep the best profit]
```

</details>
