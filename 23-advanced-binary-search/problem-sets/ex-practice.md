# The practice route

## What the pair is for

The row's walk finds a bracket and then halves it. A pair that only repeated the doubling would teach the same page twice, so the pair takes the two things the bracket is used for afterwards: a count that needs both ends of a window, and a query that needs the last entry that fits.

## 2563. Count the Number of Fair Pairs

An array of values and a window from a lower to an upper bound. A pair of positions is fair when their sum lies inside the window, and the question asks how many fair pairs there are.

The array is sorted once. For each element the partners after it must make the sum at least the floor and at most the ceiling, so the count for that element is the difference of two bounds, and the total is the sum of those differences. The bounds are computed in longs because a difference of two values near a billion overflows an int.

## 2070. Most Beautiful Item for Each Query

Items of price and beauty, and a list of queries where each query is the most a customer will pay. The answer for a query is the best beauty among the items at or below that price, or nothing when no item is affordable.

The items are sorted by price once and a running maximum of beauty is kept, so the table is already the answer for every price it holds. A query is then one last-at-most search on the prices, and the answer is the running maximum at that position.

## Why these two and not the obvious pair

The obvious pair for a row about searching an array of unknown length is 702 and 1533, which are the two problems that ask for it directly. Both are premium-only, and so are 1428 and 1060, which are the other two that carry the shape, so all four were refused rather than used.

The free problems whose statement leaves the length open are scarce, and 1287 and 1146 were both read, both free and both new, and both held back: 1287 is a check of four positions rather than a search, and 1146 is a design problem whose search sits inside an API rather than in a function.

2563 and 2070 are the two free problems whose answer is genuinely read from a bound in a sorted structure, one with both ends of a window and one with the last entry that fits, so the pair shows the two uses the bracket is put to.

![Diagram: the pair and the bounds they read](../diagrams/ex-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sorted copy of the values] --> B[2563: window from a floor to a ceiling]
    B --> C[Lower bound for the floor]
    B --> D[Upper bound for the ceiling]
    C --> E[Partners that fit]
    D --> E
    F[Prices sorted once] --> G[2070: running maximum of beauty]
    G --> H[Last price at or below the query]
    H --> I[Best beauty that fits]
```

</details>

## What it costs

2563 costs a sort and then the logarithm of the array per element, so the whole count is the sort plus the array's logarithm times its length. 2070 costs a sort, one pass for the running maximum and one logarithm per query, so a thousand queries on one array pay for the table once.

## Where to read next

- [The row itself](../notes/22-exponential-search.md)
- [2563. Count the Number of Fair Pairs](../solutions/count-the-number-of-fair-pairs-2563.md)
- [2070. Most Beautiful Item for Each Query](../solutions/most-beautiful-item-for-each-query-2070.md)
- [Two bounds inside the bracket](../explanations/ex-bounds.md)
- [Chapter 23](../README.md)
