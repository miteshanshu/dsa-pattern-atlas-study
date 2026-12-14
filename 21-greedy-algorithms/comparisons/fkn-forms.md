[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The fractional, the whole and the two practice readings

## Four readings of one idea

| Reading | Order |
| --- | --- |
| fractional knapsack | value per unit of weight |
| a truck of boxes | units per box |
| a purse of bars | cheapest first |
| whole knapsack | no greedy order |

All four sort a list and take from the front. The first three are the same argument on different questions; the fourth is the problem where the argument stops working, and the row keeps it in view because it is the neighbour the rule is most often confused with.

## Where the denominators go

The fractional problem has a weight for every item and a value for every item, so the ratio is a real division. The truck problem gives every box the same size, one slot, so the denominator is constant and the order is just the units per box. The purse problem gives every bar the same value, one bar, so the order is the price, cheapest first.

That is why the two practice problems look like sorting problems rather than ratio problems: the ratio is still there, it has just lost its denominator.

## The case that breaks it

| Reading | Value |
| --- | --- |
| fractional, capacity 50 | 240 |
| whole only, same order | 160 |
| best whole selection | 220 |

The lesson items are weight 10 worth 60, weight 20 worth 100 and weight 30 worth 120. Fractionally the reading takes all three in ratio order for 240. Whole, it takes the first two and stops at 160, while the last two alone are worth 220.

So the honest statement of the rule is: the ratio order is optimal when the item that does not fit may be split, and a heuristic when it may not. The row teaches the first and names the second rather than pretending the same sort answers both.

## The two failure shapes

Sorting by value instead of by ratio is the first. On the lesson items the value order is the ratio order by accident, because the heavier items are also worth more; a list where a light item pays best separates them at once.

Dividing ratios in integers is the second, and it is silent: two thirds and three quarters both truncate to zero, so the sort keeps the input order and the answer changes with it.

![Diagram: Four readings and where the denominators go](../diagrams/fkn-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every item pays a value per unit of the resource] --> B[The truck fixes the weight at one slot]
  B[The truck fixes the weight at one slot] --> C[The purse fixes the value at one bar]
  C[The purse fixes the value at one bar] --> D[The whole knapsack fixes nothing]
  D[The whole knapsack fixes nothing] --> E[And the order stops being optimal]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/04-fractional-knapsack.md)
- [Why the ratio order is safe](../explanations/fkn-ratio.md)
- [When the items have to be whole](../explanations/fkn-whole.md)
- [The ledger of this row](../worked-examples/fkn-ledger.md)
- [Value-to-Weight Ratio Sorting](../../patterns/value-to-weight-ratio-sorting.md)
