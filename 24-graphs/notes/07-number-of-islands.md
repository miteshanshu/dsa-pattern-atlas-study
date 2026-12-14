# Number of Islands

## What the row asks

The rows before this one took a graph and a source. This row takes a grid and no source at all: a table of ones and zeros, and the question of how many separate patches of ones it holds, where two cells belong to the same patch when a side joins them.

That is a component question, and the graph is already there. Each cell is a vertex, and each pair of cells that shares a side is an edge. Nothing has to be built: the neighbours of a cell are the cells above, below, left and right of it, read off the table itself.

## The scan is the outer loop again

The answer is the loop the previous row taught, applied to cells rather than vertices. Read the cells in row order, and every land cell that is still land starts a new patch and is spread over, which marks every cell of that patch so the scan never counts it twice.

The count is the number of spreads, exactly as the count of components was the number of walks. The difference is only what a vertex is: a numbered thing there, a cell with a row and a column here.

## The mark is the cell

The earlier rows kept a separate array of marks. A grid does not need one, because the cell can be its own mark: a land cell that has been read becomes water, and a water cell is never a start and never a neighbour worth taking.

That saves an array and it decides the cost, because each cell is turned once and never looked at again as land. It also means the function has a choice to make about the caller's table, which the row's pages take up: the counting function leaves the caller's grid untouched and works on a copy, while the practice problem sinks the grid it was given, as the statement allows.

![Diagram: the scan, the mark and the two spreads](../diagrams/07-number-of-islands.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read the next cell] --> B{Land?}
    B -->|no| A
    B -->|yes| C[Start a patch]
    C --> D[Spread to the four sides]
    D --> E[Turn each cell to water]
    E --> A
    A --> F[All cells read]
    F --> G[Count is the number of starts]
```

</details>

## The two spreads

A patch can be spread with a queue, which takes the cells one ring at a time and never goes deeper than the widest ring, or with a recursion, which goes as deep as it can along one line before it turns back. Both read every cell of a patch once, so they cost the same time; they differ in where the memory goes, which the cost page takes up.

The row's code has both, and a test asserts that they answer the same count on the same grid, because a disagreement between them is a bug in one of them and not a property of the grid.

## Practice and related patterns

Run the [row's practice pair](../problem-sets/grid-practice.md). The [guide](../../patterns/grid-flood-fill.md) is the same technique stated once for any grid question, and [walking a grid as a graph](../comparisons/grid-walk-versus-graph.md) says what the four sides cost compared with a stored adjacency list.
