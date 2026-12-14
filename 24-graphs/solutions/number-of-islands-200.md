# 200 Number of Islands

[The row itself](../notes/07-number-of-islands.md) · [The practice pair](../problem-sets/grid-practice.md) · [Chapter 24](../README.md)

![Diagram: counting the islands](../diagrams/grid-solution-200.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Scan the cells"] --> B["Land still standing"]
    B --> C["Sink the whole island"]
    C --> D["Count one"]
    D --> A
    A --> E["Every cell read"]
    E --> F["Answer is the count"]
```

</details>

## The problem

A grid of rows of characters, where a land cell is a one and a water cell is a zero, and the question of how many islands it holds. Two land cells are on the same island when a side joins them, so a diagonal touch is not a join.

## The route

The compiled [Q200](../src/main/java/atlas/graphs/Q200.java) hands the grid to the flood fill, which is the row's scan:

```java
    public static int numIslands(char[][] grid) {
        return GridFloodFill.countInPlace(grid);
    }
```

The scan reads the cells in row order and starts an island at every land cell that is still land. The spread from that cell turns every cell of the island to water, so the scan cannot start the same island twice.

## Why the grid may be changed

The statement says the grid may be modified, and the in-place route uses that permission: a cell that has been read is water, which is both the mark and the answer to whether the cell was read. That saves a visited array of the same shape and a lookup on every neighbour test.

A caller that needs its grid afterwards wants the copying function instead, which is in the same class and is held to the same count by the row's tests.

## The official examples

The first example is a four by five grid whose land forms one block with one cell joined to it, and the answer is one. The second is a grid with a two by two block, a lone cell and a pair of cells joined to each other, and the answer is three.

Both are in [the practice tests](../src/test/java/atlas/graphs/GridFloodFillPracticeTest.java), with a single cell of land answering one and a single cell of water answering zero, so the smallest cases are pinned as well as the statement's.

## Costs

Every cell is read once by the scan and once by the spread that takes it, so the time is the number of cells. The frontier is the widest ring of an island, which is at most the smaller side of the grid, and the in-place route adds no array at all.

The recursion in the same class answers the same count and costs a frame per cell of the current path, which is why the queue is the route this solution uses.
