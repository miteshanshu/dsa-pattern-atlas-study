[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# When the items have to be whole

## The same sort, a different problem

Take the lesson items, weight 10 worth 60, weight 20 worth 100 and weight 30 worth 120, with a capacity of 50. The ratios are 6, 5 and 4. Fractionally the reading takes all of the first two and 20 of the third for 240. Whole, it takes the first two for 160 and stops, because the third no longer fits.

The best whole selection is the last two, worth 220. So the ratio order is beaten by a plain choice, and it is beaten by exactly the kind of input the chapter keeps returning to: a greedy pass that is right for one problem and wrong for its neighbour.

## Why the exchange fails

The exchange argument on the previous page moved one unit of capacity from a lower-ratio item to a higher-ratio one. Whole items cannot be moved a unit at a time: the swap is either the whole item or nothing, and the whole item may not fit in the space the other one leaves. So the argument that proves the fractional rule says nothing at all about the whole problem, and the counterexample above is what that gap looks like.

## What the whole problem needs instead

The whole problem is answered by a table rather than by a rule: the best value reachable with each capacity from zero to the limit, filled in item by item, which costs the items times the capacity. The row keeps that reading out of the teaching on purpose, because the chapter is about greedy rules, and the honest statement is that this problem has no greedy rule of this shape.

What the greedy order is still good for is a quick answer that is never better than the best one, which the tests check on random inputs: the whole-only pass is compared with a search over every subset and is never allowed to exceed it.

## How to tell the two problems apart

Ask whether the question allows part of an item. A knapsack that may hold part of a load, a budget that may spend part of a coin, a tank that may take part of a delivery: all fractional, all ratio order. A knapsack of whole items, a truck of whole boxes, a purse that buys whole bars: whole, and the ratio order is a heuristic. The practice problems are the second kind and are still greedy, which is the next page's subject.

![Diagram: Where the whole pass loses](../diagrams/fkn-whole.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Whole items in ratio order] --> B[The item that does not fit is dropped]
  B[The item that does not fit is dropped] --> C[Capacity is left unused]
  C[Capacity is left unused] --> D[A plain choice can beat it]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/04-fractional-knapsack.md)
- [Why the ratio order is safe](fkn-ratio.md)
- [The fractional, the whole and the two practice readings](../comparisons/fkn-forms.md)
- [The ledger of this row](../worked-examples/fkn-ledger.md)
- [Value-to-Weight Ratio Sorting](../../patterns/value-to-weight-ratio-sorting.md)
