# Three readings of one monotone test

## One search, three tests

All three readings run the same halving walk over a range of candidates, and each decides one candidate by computing what a fixed budget buys. What changes is the shape of the computation.

| Reading | The test | Answers |
|---|---|---|
| Pieces | Count the pieces | A limit |
| Series | Sum two series | A value |
| Fill | Fill the days | A capacity |

## Pieces

This row's own problem walks the array in order and counts the pieces a cut needs, because a piece is a run of consecutive elements. The count needs the whole order, and the answer is a limit on a sum.

## Series

The practice problem on a bounded array computes the smallest total an array can have with a given value at one index, by summing two descending series that stop at one. There is no array to walk: the total is a formula, and the walk looks for the largest passing value rather than the smallest passing limit.

## Fill

The row before this one fills days of packages in order and counts the days, which is the same pass as this row's with a different name for a piece. Its answer is a capacity, and its practice contrast summed capped minutes instead of walking anything.

## What the three share

Each test is monotone in its candidate: a larger limit, value or capacity needs at most as much. Each answer is the first candidate that passes, except the series reading, which asks for the last. The differences are what the computation needs, an order or only a formula, and reading the three side by side is the point of the row.

![Diagram: three readings](../diagrams/sp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One halving walk] --> B[Count the pieces in order]
    B --> C[Sum two series]
    C --> D[Fill the days in order]
    D --> E[Order, formula, or fill]
    E --> F[Same walk, three tests]
```

</details>

## Where to read next

- [Where the two ends of the range come from](../explanations/sp-bounds.md)
- [410. Split Array Largest Sum](../solutions/split-array-largest-sum-410.md)
- [1802. Maximum Value at a Given Index in a Bounded Array](../solutions/maximum-value-at-a-given-index-in-a-bounded-array-1802.md)
- [Chapter 23](../README.md)
