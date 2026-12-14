# 547. Number of Provinces

[The practice route](../problem-sets/cc-practice.md) · [Chapter 24](../README.md)

## The statement

A graph of cities is given as a square matrix, where a cell says whether two cities are joined. A province is a group of cities joined directly or through other cities, and the answer is how many provinces there are.

The official examples answer two for a joined pair and a lone city, and three when no two cities are joined.

## Hints

Read the matrix as the edges of a graph rather than as a table: a one above the diagonal is an edge, and the rest of the table repeats it.

A province is exactly a group of a disjoint set, so nothing has to be walked: every joined pair is one union and the answer is the number of groups left.

The diagonal is always one, because a city is joined to itself, so it says nothing and can be skipped.

## The solution

Every joined pair is a union, and the group count is the answer:

```java
                if (cell == 1) {
                    provinces.union(row, column);
                }
```

The matrix is refused unless it is square and every cell is a zero or a one, so a malformed input fails at the boundary rather than producing a number that looks like an answer.

![Diagram: the provinces solution](../diagrams/cc-solution-547.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Read a joined pair"] --> B["Union the two cities"]
    B --> C{"More cells?"}
    C -->|yes| A
    C -->|no| D["Answer the group count"]
```

</details>

## What it costs

The table is read once, so the time is the square of the city count, and that cost belongs to the input rather than to the join. The disjoint set keeps two numbers per city, so the space is the city count.

## Why the answer is the group count

A province is a set of cities joined by roads, and a chain of unions joins exactly those cities, so the groups left at the end are the provinces. Nothing else can join two provinces, because a union only happens on a road.

## Where to read next

- [The disjoint set read closely](../explanations/cc-union-find.md) for the structure this solution uses.
- [The other practice problem](accounts-merge-721.md) for the same idea over records rather than a matrix.
- [The practice route](../problem-sets/cc-practice.md).
- [Chapter 24](../README.md).
