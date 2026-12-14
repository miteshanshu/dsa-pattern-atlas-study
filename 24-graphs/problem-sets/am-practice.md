# The practice route

## What the pair is for

This row is a representation, so the pair shows the table doing two different jobs rather than repeating the previous row's counts. One problem uses the table as the answer for every pair at once; the other reads a single column of it.

## 1462. Course Schedule IV

Every query asks whether one course is a prerequisite of another, directly or through others, so the honest answer for every pair is a table. The table starts as the direct pairs, and three nested loops close it over the courses: a cell becomes true when some course links its row to its column.

After that closure a query is one lookup, which is why a problem with many queries suits this representation.

## 1557. Minimum Number of Vertices to Reach All Nodes

A vertex with an edge entering it can be reached from somewhere else, so it never has to be in the answer. A vertex with nothing entering it has to be, because no other vertex can reach it.

That is one column of the table, filled in one pass over the edges and read in one pass over the vertices.

## Why these two

Both are free and both are new to the atlas. Together they are the two things the table is good at: a matrix of answers, and one column of a matrix read as a count. Neither repeats a pick already used in this chapter.

## What it costs

1462 costs the cube of the course count for the closure and one lookup per query, which is the price of the matrix form. 1557 costs one pass over the edges and one over the vertices, and it needs only a single boolean per vertex rather than a whole table, which is the row's own point: a table is worth its space only when the question needs many cells of it.

![Diagram: the two jobs the table does](../diagrams/am-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Direct pairs] --> B[Close over courses]
    B --> C[Table of answers]
    C --> D[1462: one lookup per query]
    E[Edges] --> F[Column of who enters]
    F --> G[1557: one boolean per vertex]
```

</details>

## Where to read next

- [The row itself](../notes/02-adjacency-matrix.md)
- [1462. Course Schedule IV](../solutions/course-schedule-iv-1462.md)
- [1557. Minimum Number of Vertices to Reach All Nodes](../solutions/minimum-number-of-vertices-to-reach-all-nodes-1557.md)
- [The table ledger](../worked-examples/am-ledger.md)
