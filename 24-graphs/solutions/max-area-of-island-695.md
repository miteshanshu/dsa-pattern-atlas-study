# 695 Max Area of Island

[The row itself](../notes/07-number-of-islands.md) · [The practice pair](../problem-sets/grid-practice.md) · [Chapter 24](../README.md)

![Diagram: measuring the largest island](../diagrams/grid-solution-695.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Scan the cells"] --> B["Land still standing"]
    B --> C["Sink it and count its cells"]
    C --> D["Keep the largest"]
    D --> A
    A --> E["Every cell read"]
    E --> F["Answer is the largest area"]
```

</details>

## The problem

A grid of rows of ones and zeros and the question of the largest island's area, where the area is the number of land cells in an island and an island is land joined by sides. A grid with no land answers zero.

## The route

The compiled [Q695](../src/main/java/atlas/graphs/Q695.java) scans the grid and sinks each island with a recursion that answers how many cells it took. The recursion stops on any cell that is not land, which is how it leaves the grid and how it refuses water:

```java
        if (grid[row][column] != 1) {
            return 0;
        }
```

A cell that is land is marked as it enters, and its answer is one for itself plus the answers of its four neighbours:

```java
        grid[row][column] = 0;
        int area = 1;
        area += sink(grid, row - 1, column);
```

## Why the area needs the spread to answer

A count only needs the spread to mark; an area needs it to report. That is the one real difference between this problem and the count, and it is why the row's code has the spread answer the number of cells it took rather than nothing.

The largest is then a running maximum over the starts, which is zero before any island is found, so the empty grid answers zero without a special case.

## The official examples

The first example is eight rows of thirteen, and the answer is six. The statement's own note is the row's best warning: the grid holds eleven land cells and the answer is not eleven, because the cells are not all joined by sides.

The second example is a single row of eight water cells, and the answer is zero. Both are in [the practice tests](../src/test/java/atlas/graphs/GridFloodFillPracticeTest.java), with a diagonal pair answering one and a joined pair answering two.

## Costs

The time is the number of cells, because each cell is read once by the scan and once by the recursion that takes it. The recursion's space is the depth of the deepest island, which on this problem's fifty by fifty limit is at most two thousand five hundred frames, and that is inside a default stack.

A grid that could be one long row would want the queue instead, which is the trade the cost page of the row sets out.
