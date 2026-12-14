# Minimum Days to Make Bouquets

## The idea

A garden blooms one flower at a time: each position opens on its own day, and a bouquet is a run of a fixed number of adjacent flowers that have opened. The question asks for the first day on which the garden can give the number of bouquets asked for.

No day is simulated one at a time. A candidate day is tested by a single pass that counts the bouquets the open flowers give, and the day is what gets searched. A later day opens everything an earlier one opened and possibly more, so a day that gives enough bouquets keeps giving them on every later day, and the days that work form a suffix of the range.

## Why the count is exact

At a fixed day the open flowers cut the garden into runs of consecutive open positions, and a closed flower ends a run. A bouquet needs adjacent open flowers, so it has to sit inside one run, and a run of length r can hold at most r / k bouquets because they are disjoint and each takes k positions. Taking bouquets from the left of each run reaches that bound, so one pass gives the most the garden can offer that day rather than an estimate.

## Whole bouquets only

The run length is divided by k and the remainder is dropped, because a bouquet cannot borrow a flower from the next run or from a closed position. A run of five with bouquets of three gives one bouquet and leaves two flowers that are open and useless. That is the detail a hand count gets wrong: the pass does not count open flowers and divide at the end, it divides each run on its own.

## The two ends of the range

The floor is the earliest bloom day in the garden, since nothing can be picked before a flower opens, and the ceiling is the latest bloom day, when every position is open.

If the bouquets asked for need more flowers than the garden holds, no day will do, and the row refuses that case before the search starts rather than letting the walk return the last day it tried.

## The lesson

The demo garden is one, ten, three, ten and two. On day one a single flower is open and the garden gives one bouquet; on day two two are open and it gives two; on day three three are open and it gives three, so three single-flower bouquets need three days. Three bouquets of two would need six flowers out of five, so the row answers minus one. The two practice problems keep the search and change the test: one is the row's own problem with its official signature, the other walks a grid and asks for the smallest effort that connects two corners.

## What it costs

One pass costs the length of the garden, and the search runs a logarithmic number of passes over the range of days, so the whole answer costs the length times the logarithm of the latest bloom day. The extra space is constant. The flowers the bouquets need are computed in a long, because a million bouquets of a hundred thousand flowers each pass what an int holds.

![Diagram: minimum days to make bouquets](../diagrams/11-minimum-days-to-make-bouquets.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Garden, bouquets, size] --> B[Floor: first bloom]
    B --> C[Ceiling: last bloom]
    C --> D[Test a middle day]
    D --> E[Count bouquets in the runs]
    E --> F{Enough bouquets?}
    F -->|yes| G[Search earlier]
    F -->|no| H[Search later]
    G --> I[The fewest days]
    H --> I
```

</details>

## Where to read next

- [Why the run count is exact](../explanations/mb-runs.md)
- [Where the two ends of the range come from](../explanations/mb-bounds.md)
- [Three readings of one monotone test](../comparisons/mb-forms.md)
- [The ledger of days](../worked-examples/mb-ledger.md)
- [The practice route](../problem-sets/mb-practice.md)
- [Binary search with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
