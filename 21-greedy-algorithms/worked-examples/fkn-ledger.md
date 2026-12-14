[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Value |
| --- | --- |
| the lesson items, fractional | 240 |
| the lesson items, whole only | 160 |
| the best whole selection | 220 |
| the same items in another order | 240 |
| one item of four into a capacity of two | 5 |
| two items that fit exactly | 20 |

| Case | Steps |
| --- | --- |
| the lesson items | 3 |
| a thousand items | 379 |

A step is one item the reading looked at. The lesson list is three items, so the fractional reading takes three steps; the thousand-item run stops at 379 because the capacity of 5000 is full by then, which is the reading's early exit rather than the length of the list.

The order of the list does not change the answer, which is the smallest check that the sort is doing the work: the same three items listed heaviest first still give 240.

## The thousand items

| Reading | Value |
| --- | --- |
| fractional | 126533.63 |
| whole only | 126519 |

A thousand items drawn from a fixed seed fill a capacity of 5000 to 126533.63 when the last item may be split, and to 126519 when it may not. The gap is small here because the items are small relative to the capacity, and it is large on the lesson list, which is the lesson: the size of the gap depends on how coarse the items are against what is left.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 1710 | 8, 91 |
| 1833 | 4, 0, 6 |

Both are checked against a search rather than against the reading they are supposed to agree with: 1710 against every way of taking whole boxes up to the truck size, and 1833 against every subset of the bars. Neither search knows the ratio order, so agreement is evidence about the reading rather than about a second copy of it.

## What the ledger is for

Every number here is a print from the compiled code. The three that matter are the fractional value, the whole-only value and the best whole value on the same three items, because those three numbers are the whole argument of the row in one row of the table.

![Diagram: The demo cases and the three values that matter](../diagrams/fkn-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[The fractional value is the best one]
  B[The fractional value is the best one] --> C[The whole pass can be beaten]
  C[The whole pass can be beaten] --> D[And the best whole choice proves it]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/04-fractional-knapsack.md)
- [The fractional, the whole and the two practice readings](../comparisons/fkn-forms.md)
- [Practice route: a truck and a purse](../problem-sets/fkn-practice.md)
- [Why the ratio order is safe](../explanations/fkn-ratio.md)
