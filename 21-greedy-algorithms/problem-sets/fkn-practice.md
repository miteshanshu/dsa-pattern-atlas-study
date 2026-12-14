[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Practice route: a truck and a purse

## The two problems

| Problem | Asks |
| --- | --- |
| 1710 Maximum Units on a Truck | fill a truck of boxes |
| 1833 Maximum Ice Cream Bars | buy as many bars as the coins allow |

Both are free on LeetCode, one Easy and one Medium, and both are the ratio idea with one of its two numbers held fixed: every box takes one slot, every bar is worth one.

## The order to try them

1. Read [why the ratio order is safe](../explanations/fkn-ratio.md) and write the fractional pass from memory, split included.
2. Read [when the items have to be whole](../explanations/fkn-whole.md) and say why the split is what the argument needs.
3. Solve 1710, then say what its denominator is.
4. Solve 1833, then say what its numerator is.
5. Come back to [the comparison](../comparisons/fkn-forms.md) and say which of the four readings each problem is.

## On the official examples

1710 gives one box of three units, two boxes of two units and three boxes of one unit with a truck of four, where the answer is 8, and a second case with five types and a truck of ten, where the answer is 91.

1833 gives prices 1, 3, 2, 4 and 1 with seven coins, where four bars are affordable; prices 10, 6, 8, 7, 7 and 8 with five coins, where none is; and prices 1, 6, 3, 1, 2 and 5 with twenty coins, where all six are.

## What to watch for

Sorting by value in the truck problem and by price in the purse problem is not a shortcut, it is the same rule with the denominator fixed, so it is worth saying out loud rather than leaving as a habit.

The purse problem's statement asks for counting sort, because the prices are bounded and there are a hundred thousand of them. The compiled reading counts the prices into an array and walks it from the cheapest up, which is the counting sort the statement asks for, and it is still the ratio order: cheapest first.

The trap is carrying the fractional rule into a problem where items must be whole. The lesson items show the size of the mistake, 160 against 220, and the whole knapsack has no greedy answer at all.

![Diagram: The order to try the practice in](../diagrams/fkn-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the fractional pass] --> B[Say why the split matters]
  B[Say why the split matters] --> C[Solve 1710]
  C[Solve 1710] --> D[Solve 1833]
  D[Solve 1833] --> E[Name the fixed number in each]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/04-fractional-knapsack.md)
- [Maximum Units on a Truck](../solutions/maximum-units-on-a-truck-1710.md)
- [Maximum Ice Cream Bars](../solutions/maximum-ice-cream-bars-1833.md)
- [The ledger of this row](../worked-examples/fkn-ledger.md)
