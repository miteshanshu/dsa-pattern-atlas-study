# Why the prefix makes the test constant time

## The invariant

Before the walk starts, the sorted array and its prefix are built once, and nothing in the loop rebuilds them. Every candidate is priced from those two tables alone, so the cost of a probe depends on the logarithm of the array and not on how many values it holds.

## The price, term by term

The cost of raising every value below a level up to it is the level times how many values are below, less the total of those values. That is one multiplication and one subtraction once the count and the total are in hand.

The count comes from the array: a lower bound over the sorted values finds the first index whose value is at least the level, and that index is exactly how many values are below it.

The total comes from the prefix: entry i holds the total of the first i values, so the total of the first `below` values is one lookup.

## The walk with a budget of five

Heights 2, 2, 3 and 8, budget 5. The prefix is 0, 2, 4, 7 and 15, and the range runs from 2 to 8 plus the budget.

| Level | Below | Total below | Cost |
| --- | --- | --- | --- |
| 4 | 3 | 7 | 5 |
| 5 | 3 | 7 | 8 |

Four costs five, which fits; five costs eight, which does not, so the answer is four. The demo prints `raised to: 4`.

## Why the same table answers both directions

The total above a level is the whole total less the total below it, so one prefix answers a cost that reaches upward and a cost that reaches downward without a second table. That is what lets 2967 price a move to a target in both directions with the same array, and what lets 1889 price a run of packages with one subtraction per box size.

## What the prefix does not do

It does not sort, and it does not find the boundary. Both are separate passes, done once, and a page that folds them into the loop pays the logarithm again on every probe. It also does not make the price monotone: monotonicity is a property of the question, and the palindrome question in 2967 is convex rather than monotone, which is why its answer is one of the two candidates around the median rather than a boundary of the halving.

![Diagram: The table, the boundary and the price](../diagrams/rf-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Sorted values] --> B[Prefix built once]
    A --> C[Lower bound gives the count below]
    B --> D[Two entries give the total below]
    C --> D
    D --> E[Level times count less total]
    E --> F{Inside the budget?}
```

</details>

## Where to read next

- [The row itself](../notes/21-binary-search-plus-prefix-sum.md)
- [Two bounds, two counts](../explanations/rf-bounds.md)
- [The guide](../../patterns/fast-range-feasibility.md)
- [The walk ledger](../worked-examples/rf-ledger.md)
- [Chapter 23](../README.md)
