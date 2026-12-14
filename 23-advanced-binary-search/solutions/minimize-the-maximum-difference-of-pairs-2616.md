# 2616. Minimize the Maximum Difference of Pairs

## The statement

A list of integers and a number of pairs. Choose that many pairs of positions so that no position appears in more than one pair, and the difference of a pair is the absolute difference of its two values. Return the smallest possible value of the largest difference among the chosen pairs, with the largest difference of no pairs taken as zero. The official examples are ten, one, two, seven, one, three with two pairs, which answers one, and four, two, one, two with one pair, which answers zero.

## Hints

Sorting first costs nothing, because a pair's difference depends only on its two values and any pairing can be rewritten in sorted order without changing a single difference. With the values sorted, a candidate gap is decided by one walk: take a pair whenever two neighbours are within the gap, skip both, and otherwise move on by one. The number of pairs that walk finds only rises as the gap widens, so the smallest gap that finds enough pairs is a search.

## The solution

Sort a copy of the array, then search gaps from zero to the spread between the smallest and largest value. For a candidate gap, walk the sorted values with one index and take a pair whenever the next value is within the gap, which counts the most disjoint pairs the array allows at that gap. Keep the smallest gap whose count reaches the number required.

Taking a pair whenever it is available is exact rather than greedy guesswork: the pair uses the two closest remaining values, and any other choice leaves a pair no closer for the values after it. Skipping an available pair can only make the later pairs harder, so the walk's count is the largest possible at that gap.

## What it costs

The sort costs the length times its logarithm and each test costs one walk, so the answer costs the sort plus the length times the logarithm of the spread. The row sorts a copy, because the caller's array should come back unchanged.

## Why the answer can be zero

Two equal values differ by zero, and a single such pair satisfies the request when the number of pairs is one. The range therefore has to start at zero, and a search that started at one would answer one on the second official example, which is not the smallest gap that works.

![Diagram: the pair solution](../diagrams/ba-solution-2616.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[A candidate gap] --> B[Sort the prices]
    B --> C[Walk neighbouring pairs]
    C --> D{Within the gap?}
    D -->|yes| E[Take the pair, skip two]
    D -->|no| F[Move one step]
    E --> G[Count the pairs]
    F --> G
    G --> H{Enough pairs?}
```

</details>

## Where to read next

- [The practice route](../problem-sets/ba-practice.md)
- [2439. Minimize Maximum of Array](../solutions/minimize-maximum-of-array-2439.md)
- [Book allocation](../notes/06-book-allocation.md)
- [Chapter 23](../README.md)
