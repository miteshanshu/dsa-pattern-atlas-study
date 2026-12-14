# Painter's Partition

## The idea

A row of boards has to be painted by a fixed number of painters. Each painter takes a contiguous run of the row, every painter works at the same time, one unit of board takes one unit of time, and the question asks for the smallest time by which all of them can finish. The time is not built directly; a candidate finishing time is tested by handing boards out in order, and the time is what gets searched.

The test is a single scan. Start a painter, add boards while the running total stays inside the candidate, and start the next painter the moment the next board would run past it. The number of painters the scan needs is the least any split can use at that time, because the row's order is fixed and the scan cuts only where it must. A candidate is feasible when the scan needs no more painters than there are, and a smaller candidate can never need fewer, so the feasible times form a suffix and the answer is its first element.

## Why the scan is exact

A split is a set of cut points in the row. The scan cuts only where the next board would break the candidate, so any split that respects the candidate cuts no earlier than the scan does at each step. Working from the left, replace the split's cuts by the scan's one at a time: each replacement moves a cut right, which can only shorten the run after it, so the split stays valid. After as many steps as there are cuts the split is the scan's, so the scan never needs more painters than any valid split. The count is a decision, not an estimate.

## The two ends of the range

The floor is the longest single board, because no time below it can finish that board, and the ceiling is the total of the row, because one painter can always take everything. Both come from one pass over the input. The floor is not zero: a board cannot be split between two painters, so a time of zero has no split at all.

## The split behind the time

The search answers with a time, and the row's class also rebuilds one split that reaches it. That second pass is the same scan, keeping the running total of each run instead of only counting runs, so the answer can be shown to be achievable and not just a lower bound. The rebuilt split is not unique, and the row does not claim it is: any split the scan produces at the answer finishes by the answer.

## The lesson

The demo paints the boards five, ten, fifteen, twenty with two painters and then with three. Two painters answer thirty, three painters answer twenty, and the scan at a limit of twenty needs three painters, which the demo prints. It also prints the two runs the answer is made of at a limit of thirty, which are thirty and twenty. The two practice problems keep the search and change the test: one counts trips made by buses in a fixed time, the other adds up the hours a train ride takes at a fixed speed.

## What it costs

One scan costs the length of the row, and the search runs a logarithmic number of scans, so the whole answer costs the length times the logarithm of the total. The running total is kept in a long, because a long row of large boards overflows an int.

![Diagram: painter's partition](../diagrams/07-painter-s-partition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Boards, painters] --> B[Floor: longest board]
    B --> C[Ceiling: total length]
    C --> D[Test the middle time]
    D --> E[Scan counts painters]
    E --> F{Within the budget?}
    F -->|yes| G[Keep it, search below]
    F -->|no| H[Search above]
    G --> I[Smallest time that fits]
    H --> I
```

</details>

## Where to read next

- [Why the greedy run is exact](../explanations/pp-pass.md)
- [Where the two ends of the range come from](../explanations/pp-bounds.md)
- [Three readings of one monotone test](../comparisons/pp-forms.md)
- [The ledger of cases](../worked-examples/pp-ledger.md)
- [The practice route](../problem-sets/pp-practice.md)
- [Binary search with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
