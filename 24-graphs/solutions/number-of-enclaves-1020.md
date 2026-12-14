# 1020 Number of Enclaves

[The row itself](../notes/08-flood-fill.md) · [The practice pair](../problem-sets/flood-practice.md) · [Chapter 24](../README.md)

![Diagram: counting the enclosed cells](../diagrams/flood-solution-1020.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Walk in from the border"] --> B["Mark the land it reaches"]
    B --> C["Count the land still standing"]
    C --> D["The count is the answer"]
```

</details>

## The problem

A grid of ones and zeros, where one is land and zero is sea, and the question of how many land cells cannot walk off the boundary. A move goes to a neighbouring land cell or off the edge of the grid, so a cell is enclosed when no path of land joins it to the edge.

## The route

The compiled [Q1020](../src/main/java/atlas/graphs/Q1020.java) marks what the border reaches and then counts what is left:

```java
                if (cell == LAND) {
                    enclosed++;
```

The mark is the number two, which the grid cannot hold, so the count afterwards reads a cell's value and knows whether it was reached. The count is a plain pass over the grid and needs no walk of its own.

## Why the count is exact

The border walk reaches a land cell exactly when a path of land joins it to the boundary, which is exactly the statement's condition for a cell that is not enclosed. So the land left standing after the walk is the enclosed land, and counting it is the answer.

The route never asks how many regions there are, which is the point: the previous row's count would answer a different question and would not say whether a region touches the edge.

## The official examples

The first grid has an enclosed block of three land cells and one land cell on the left edge, and the answer is three. The second grid has a column of land joined to the top edge, so every cell of it can walk off the boundary, and the answer is zero.

Both are in [the practice tests](../src/test/java/atlas/graphs/FloodFillPracticeTest.java), with a lone centre cell answering one and a lone corner cell answering zero.

## Costs

The border walk reads each land cell it reaches once and the count reads the whole grid once, so the time is the number of cells and the space is the frontier of the outside region. On the problem's five hundred by five hundred limit that is a quarter of a million cells, which is why the queue is used rather than a recursion that could go a quarter of a million frames deep.
