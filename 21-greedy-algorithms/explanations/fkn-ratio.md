[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why the ratio order is safe

## The question

The capacity is the only thing that runs out, and every item spends it at a different rate and pays a different amount for it. The row's rule sorts the items by what one unit of capacity buys and takes them in that order, and this page says why no other order does better.

## The exchange

Take any best answer and look at it one unit of capacity at a time. If it takes a unit from an item with ratio `r` while some unit of an item with ratio `r' > r` is not taken, swap the two units. The total capacity spent is the same, every item still holds a part of itself, and the total value rises by `r' - r`, which is not negative. So an answer that disagrees with the ratio order can always be improved or matched by one that agrees with it, and repeating the swap leaves exactly the ratio order.

That argument needs one thing the previous rows did not: the unit has to be divisible. The swap moves a unit, not an item, and it is only possible because the answer is allowed to hold a part of an item. When items are whole, the swap is not available, which is the next page.

## The split at the end

The reading stops inside an item when the capacity runs out. The part it takes is worth its share of the item's value, which is exactly the ratio times the capacity left, so the split is not a rounding of the rule; it is the rule applied to a fraction. Without it the reading would stop at the last whole item and leave capacity unused, which is what the whole-only pass does on purpose.

## What the sort is comparing

Two ratios `v/w` and `v'/w'` can be compared by cross multiplication, `v*w'` against `v'*w`, without dividing. Dividing into integers is the mistake that looks harmless: two thirds and three quarters both truncate to zero, so a list of such items sorts arbitrarily and the answer changes with the input order. The compiled reading divides in a floating type, and the tests compare against a search rather than against a second copy of the same sort.

## Ties and equal ratios

When two items have the same ratio, either order is safe, and the value is the same. That is not true of the whole-item problem, where the tie can decide the answer, and it is one more sign that the two problems are not the same.

![Diagram: The swap that proves the ratio order](../diagrams/fkn-ratio.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Any best answer] --> B[Find a unit of a lower ratio taken]
  B[Find a unit of a lower ratio taken] --> C[Swap in a unit of a higher ratio]
  C[Swap in a unit of a higher ratio] --> D[The value never falls]
  D[The value never falls] --> E[The ratio order is left standing]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/04-fractional-knapsack.md)
- [When the items have to be whole](fkn-whole.md)
- [Value-to-Weight Ratio Sorting](../../patterns/value-to-weight-ratio-sorting.md)
- [Exchange Argument](../../patterns/exchange-argument.md)
- [Fractional Knapsack on the ledger](../worked-examples/fkn-ledger.md)
