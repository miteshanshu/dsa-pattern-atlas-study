# 410. Split Array Largest Sum

## The statement

A list of numbers and a number of pieces. The array is cut into that many non-empty runs of consecutive elements, and each run costs its own sum. Return the smallest largest sum any such cut can have. The official examples are the numbers seven, two, five, ten and eight with two pieces, which answers eighteen, and the numbers one to five with two pieces, which answers nine.

## Hints

At a fixed limit the pieces a cut needs are counted by filling each piece as far as the limit allows, and an element larger than the limit cannot be placed at all. The count only falls as the limit rises, so the smallest limit that fits is a search.

## The solution

Search the limits from the largest element up to the total sum. Test a middle limit by counting the pieces in one pass, move down when the count is within the pieces allowed and up when it is not, and stop on the smallest limit that fits.

The range starts at the largest element because an element cannot be split between two pieces, and ends at the total, which one piece can always take. The total is kept in a long, because a thousand elements near a million each pass what an int holds.

## What it costs

One test costs the length of the array, and the search runs a logarithmic number of tests over the range of limits, so the whole answer costs the length times the logarithm of the total sum. The extra space is constant.

## Why the count answers the exact question

The pass counts the fewest pieces any cut needs at a limit and compares that with the pieces allowed, so it answers for at most that many. That is enough for exactly that many, because splitting a piece further never raises the largest sum and there are enough elements to reach the number asked for.

![Diagram: the split search](../diagrams/sp-solution-410.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The limit to test] --> B[Count the pieces in order]
    B --> C[Compare with the pieces allowed]
    C --> D{Within the budget?}
    D -->|yes| E[Search below]
    D -->|no| F[Search above]
    E --> G[The smallest limit]
    F --> G
```

</details>

## Where to read next

- [The practice route](../problem-sets/sp-practice.md)
- [1802. Maximum Value at a Given Index in a Bounded Array](maximum-value-at-a-given-index-in-a-bounded-array-1802.md)
- [Split array largest sum](../notes/10-split-array-largest-sum.md)
- [Chapter 23](../README.md)
