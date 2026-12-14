# Shrinking grid boundaries

When a walk keeps removing the outside of a rectangle, I do not need to remember every visited cell separately. I can remember the unvisited rectangle instead. Its top, bottom, left and right bounds describe all remaining work.

This is the Boundary Simulation technique mapped to Atlas 04.26 Matrix Traversal. The clockwise example overlaps later Spiral Matrix practice, but source 04.27 remains a separate unfinished lesson.

## Recognition clues

Look for an outside-in order, complete straight edges and a rectangular remaining region. Ask what happens after removing one edge. If the answer is another rectangle, boundary state is a candidate. If obstacles or skipped cells leave holes, that argument stops working.

This implementation requires rectangular nonnull rows. It reads values without changing the matrix. Empty input and zero columns return empty output. The [full contract](../04-arrays/notes/26-matrix-traversal.md) also explains row aliases and flattened output limits.

## A straightforward alternative

A direct simulation stores a boolean visited table and a direction. Try the next cell; turn when it is out of range or already seen. This baseline is easy to trace and takes linear time. It also stores linear visited state.

Boundary simulation removes that table because completed cells have more structure than an arbitrary visited set. The improvement is O(1) auxiliary state beyond required output, not fewer than N emissions.

## State transition

![Diagram: shrinking grid boundaries](diagrams/shrinking-grid-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Unvisited rectangle: top..bottom, left..right"] --> B["Emit top edge; top increases"]
  B --> C["Emit right edge; right decreases"]
  C --> D{"top still at most bottom?"}
  D -- yes --> E["Emit bottom edge; bottom decreases"]
  D -- no --> F{"left still at most right?"}
  E --> F
  F -- yes --> G["Emit left edge; left increases"]
  F -- no --> H{"Both bound pairs still valid?"}
  G --> H
  H -- yes --> A
  H -- no --> I["No unvisited cells remain"]
```

</details>

[Editable source](diagrams/shrinking-grid-boundaries.mmd).

## Template implementation

```java
  public static int[] boundarySpiral(int[][] grid) {
    int columns = rectangularColumns(grid);
    int[] result = new int[cellCount(grid)];
    int next = 0;
    int top = 0;
    int bottom = grid.length - 1;
    int left = 0;
    int right = columns - 1;
    while (top <= bottom && left <= right) {
      for (int column = left; column <= right; column++) result[next++] = grid[top][column];
      top++;
      for (int row = top; row <= bottom; row++) result[next++] = grid[row][right];
      right--;
      // A single remaining row or column must not be visited twice.
      if (top <= bottom) {
        for (int column = right; column >= left; column--) result[next++] = grid[bottom][column];
        bottom--;
      }
      if (left <= right) {
        for (int row = bottom; row >= top; row--) result[next++] = grid[row][left];
        left++;
      }
    }
    return result;
  }
```

The full source is [GridWalks.java](../04-arrays/src/main/java/atlas/arrays/GridWalks.java). This exact method is embedded from it during review. Shape validation and count checks occur before output allocation.

The first edge owns the top-right corner. The second edge starts below it. The second edge owns bottom-right, so the third starts one column earlier. The third edge owns bottom-left, so the fourth starts one row above it. Updating a bound records this ownership.

The two guards do not mean that a rectangle must have at least two rows and columns at the start. A 1-by 4 row is valid. It simply has no bottom edge left after the top pass. A 4-by 1 column is valid. It has no left edge left after the right pass.

## Proof and trace

At the start of a layer, all positions outside the bounds have been emitted once, and none inside has been emitted. Each edge pass emits previously unvisited positions and removes that edge. The guards skip nonexistent opposite edges. The invariant is preserved for the smaller rectangle.

The top bound increases in every entered layer. Bounds never expand. A nonempty layer emits at least one cell, so the loop terminates. Once a bound pair crosses, no unvisited position remains. This proves coverage and no duplicates, including the final row, column or center.

On `[[1,2,3],[4,5,6]]`, emit top 1,2,3, then right 6, then bottom 5,4. The left loop has no row. On `[[1],[2],[3]]`, emit top 1, then right 2,3. Decrementing right makes it-1, so no left column remains. See the [worked trace](../worked-examples/grid-boundary-trace.md) for exact states on a 3-by 4 input.

## Complexity and limits

For R rows and N cells, validation and traversal are O(R+N), simplifying to O(R*C) for positive rectangular dimensions. Output is O(N), auxiliary state is O(1). An empty-width input still has rows to validate. The visited baseline uses O(R+N) extra table storage on nonempty input.

Do not mark visited by replacing values. Every int is valid data, and aliases can make one write affect several logical rows. Do not claim that four bounds solve an arbitrary obstacle grid. Do not remove a guard merely because your test matrix has even dimensions.

## Variants and practice

Changing start corner or direction requires a new edge order and proof. A reverse output is not automatically the intended counter-clockwise walk. Layer-by-layer rotation also touches edges, but its job is to move values, not emit an order. It belongs to its own later source row.

Medium 54 Spiral Matrix is the verified concrete exercise. Its two official examples are used in an independent ordinary-instance adapter harness. That local result is not online acceptance or completion of source 04.27. The [practice guide](../problem-sets/matrix-traversal-contracts.md) gives increasing hints and an original solution. Compare [nested scans](nested-grid-scans.md) and the [state comparison](../comparisons/grid-scans-vs-boundary-simulation.md).

## Revision

Name the invariant before memorising the loops. Trace a single row, a single column and an odd center. Explain which pass owns each corner. If the remaining region stops being a rectangle, identify what extra state is now needed.

[Arrays](../04-arrays/README.md) · [Root](../README.md)
