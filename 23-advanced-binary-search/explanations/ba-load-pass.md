# Why the load scan is exact

## The claim

The scan that opens a reader, fills it until the next book would overflow, opens the next one, and counts the readers at the end needs the fewest readers any valid allocation can use at that limit. It is not a heuristic that usually works: on this problem the greedy allocation is as good as the best allocation, which is why the search can treat its count as a decision.

## The exchange

Take any valid allocation at the limit and write its runs in order. Look at where the scan puts its first cut and where the allocation puts its first cut. The scan keeps adding books while they fit, so its first run ends at the last book that keeps the total inside the limit. The allocation's first run ends no later, because every book the scan put in that run is one the allocation could also have put there without breaking the limit. Move the allocation's first cut to the scan's position: the run that grows stays inside the limit by construction, and the run after it only loses books, so it still fits.

Now repeat for the second run. The same argument holds from the new starting point, and the cuts only ever move right. After as many steps as there are cuts, the allocation is the scan's. Every valid allocation can be turned into the scan's allocation, so the scan's count is the smallest possible count at that limit, and comparing it with the number of readers available is an exact test.

## What the argument depends on

The books keep their order, so a run is a contiguous block and cuts only move right. The weight is a sum, so taking a book out of a run never makes the rest heavier. And the count is a number of readers rather than a set of named readers, so a reader can be moved anywhere. Drop any of those and the exchange stops working: if books could be reordered, the best allocation would sort them first, and the scan would not be exact.

The argument also shows why the scan compares against the number available rather than an exact number. A limit large enough for one reader also fits two, three or any larger number, so a test that demanded an exact count would fail on limits that are perfectly usable and the search would lose its monotonicity.

## Why it matters for the search

A feasibility test that is not exact makes the search return a number that looks plausible and is wrong, and the wrongness is invisible on the examples. Here the test is exact, the feasible limits form a suffix, and the smallest feasible limit is the answer. The same exchange argument is worth keeping in mind for both practice problems, whose tests are a prefix average and a count of disjoint pairs rather than a run of books.

## The three details that move the answer

An item heavier than the limit makes the limit impossible however many readers are allowed, so the scan reports a refusal instead of counting it. The first reader is free, so the count starts at one. And the load of a new reader is the book that opened it, not zero and not the previous load. Each of the three, got wrong, moves the answer by one book, and the search then returns a limit that is internally consistent and wrong.

![Diagram: the load scan](../diagrams/ba-load-pass.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Limit and the row] --> B[Open the first reader]
    B --> C[Add the next book]
    C --> D{Fits the limit?}
    D -->|yes| C
    D -->|no| E[Open a new reader]
    E --> C
    C --> F[Count the readers]
    F --> G[Readers needed]
```

</details>

## Where to read next

- [Book allocation](../notes/06-book-allocation.md)
- [Where the two ends of the range come from](../explanations/ba-bounds.md)
- [Three readings of one monotone test](../comparisons/ba-forms.md)
- [Binary search with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
