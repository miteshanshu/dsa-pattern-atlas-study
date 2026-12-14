# The practice route

## The two problems

Both practice problems keep this row's search and change the test, which is the point of the pair: one is the row's own problem with its official signature, the other replaces the count of bouquets with a walk over a grid and asks whether two corners are connected.

## 1482. Minimum Number of Days to Make m Bouquets

A garden of bloom days, a number of bouquets and a bouquet size. A day is feasible when the open flowers hold enough runs of adjacent positions, and each run of length r gives r / k bouquets, so the test is one pass that counts runs and divides.

This is the row's own problem, written with its official signature. The official examples answer three, minus one and twelve. The first is the garden where the third day opens the third flower and completes the third single-flower bouquet; the second asks for six flowers out of five and is refused; the third is the garden split by a late flower, where day seven gives one bouquet of three and day twelve gives two.

## 1631. Path With Minimum Effort

A grid of heights, a walk from the top-left corner to the bottom-right, and a cost that is the largest difference between two consecutive cells of the route. For a candidate effort, the question becomes whether the far corner can be reached using only steps whose difference is within that effort, which is a breadth-first search over the grid and not a count at all. A larger effort allows more steps, so the efforts that connect the corners form a suffix, and the smallest of them is a search.

The official examples answer two, one and zero. The first is the grid where the route along the edge costs two; the second is the grid where a staircase of differences of one connects the corners; the third is the grid where a route of equal heights exists, so no effort is needed.

## Why these two

The first problem is the row's own reading with the official signature, so it shows the same test in the shape a judge expects. The second keeps the walk and the range but makes the test a search of its own, which is the reading easiest to over-copy: there is no array of bloom days to scan, the test costs the size of the grid, and the answer is an effort rather than a day. Between them the pair shows that the walk is the constant and the test is the part that changes.

![Diagram: the practice route](../diagrams/mb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[1482 counts runs] --> B[Answers three, minus one, twelve]
    B --> C[1631 walks the grid]
    C --> D[Answers two, one, zero]
    D --> E[Same walk, two tests]
```

</details>

## Where to read next

- [1482. Minimum Number of Days to Make m Bouquets](../solutions/minimum-number-of-days-to-make-m-bouquets-1482.md)
- [1631. Path With Minimum Effort](../solutions/path-with-minimum-effort-1631.md)
- [The ledger of days](../worked-examples/mb-ledger.md)
- [Minimum days to make bouquets](../notes/11-minimum-days-to-make-bouquets.md)
- [Chapter 23](../README.md)
