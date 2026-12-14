# Grid flood fill

[Lesson](../24-graphs/notes/07-number-of-islands.md) · [Repository](../README.md)

![Diagram: grid flood fill](diagrams/grid-flood-fill.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Clue: a grid of patches"] --> B["Scan every cell once"]
B --> C["Start at each unmarked land cell"]
C --> D["Spread to the four sides"]
D --> E["Mark by turning the cell"]
E --> F["Count, size or largest"]
```

</details>

## Recognition and preconditions

Use this when the input is a grid of rows and columns and the question is about patches: how many of them, how big the largest is, whether two cells are in the same one, or how much of the grid one of them covers. The cells are joined by their sides, so the four neighbours are up, down, left and right, and a diagonal touch is not a join unless the statement says so.

The tell in a problem statement is a table of characters or numbers with no source cell named, and a question about islands, regions, patches, areas, enclaves or colours spreading.

The precondition is that the grid is rectangular and that one value means taken or absent. When the grid is ragged or holds a third value, decide what it means before the first spread, because a spread that meets it has no answer.

## Template implementation

The compiled [GridFloodFill](../24-graphs/src/main/java/atlas/graphs/GridFloodFill.java) is the template. The scan reads every cell once and starts a region at every cell that is still land; the spread takes that cell, marks it, and takes the land neighbours of every cell it reads.

```java
                if (grid[row][column] == LAND) {
                    spread(grid, row, column);
                    regions++;
                }
```

The mark is the cell itself, turned to water, so there is no visited array and no way for the array and the grid to disagree. A spread that answers its size gives the areas as well as the count.

```java
        Deque<int[]> queue = new ArrayDeque<>();
        grid[row][column] = WATER;
        queue.addLast(new int[] {row, column});
        int size = 0;
```

## Costs and variants

The scan reads every cell once and the spreads together read every cell of every region once, so the time is the number of cells, r times c, and the four sides of a cell are a constant.

The space depends on the spread. A queue holds the frontier, which is one ring of a region and at most the smaller side of the grid. A recursion holds one frame per cell of the current path, which is the depth of the region and can be a whole long row.

The variants are the mark and the spread. A separate visited array allows the same grid to be counted twice without a copy, and marking the cell in place saves that array but changes the caller's table. A diagonal or eight-way neighbour set is the same code with eight offsets instead of four.

## Failure conditions and alternatives

A grid that changes between questions wants the visited array, because sinking it answers the first question and destroys the second. A grid where the moves cost different amounts is not this technique at all: the four sides stop being the whole representation and the problem wants a weighted graph with a priority queue.

A region deep enough to overflow the call stack wants the queue, and a question about the shortest number of steps to a cell wants the queue for a different reason, because a queue reaches a cell in order of distance and a recursion does not.

## Practice and related patterns

Run the [row's practice pair](../24-graphs/problem-sets/grid-practice.md), which asks for the count and for the largest area on the same scan. Read [the scan over the cells](../24-graphs/explanations/grid-scan.md) for the order, [the mark is the cell](../24-graphs/explanations/grid-mark.md) for the copy question, and [walking a grid as a graph](../24-graphs/comparisons/grid-walk-versus-graph.md) for when the arithmetic stops being enough.
