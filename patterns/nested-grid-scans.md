# Nested grid scans

A nested loop is useful when the next position has two independent coordinates. I first choose what the outer loop holds fixed. If a row stays fixed while columns change, the output is row-major. If a column stays fixed while rows change, it is column-major. The array access is still `grid[row][column]` in both cases.

This guide supports Atlas 04.26. It does not complete later matrix search, rotation, spiral or 2 D subarray rows.

## Recognition and preconditions

Look for a rectangular table, image or coordinate grid where every cell needs the same local operation. Counting entries, copying a transpose and checking a predicate are examples. A row scan also works on ragged Java arrays when it uses each row's own length. A fixed column loop needs a rectangular condition or an explicit policy for absent positions.

A null row is not an empty row. Choose and enforce the policy before reading values. Here null rows are rejected, while zero-length rows are valid for row-major traversal. The [main note](../04-arrays/notes/26-matrix-traversal.md) separates this contract from the rectangular-only methods.

## Template and reason

The complete [GridWalks class](../04-arrays/src/main/java/atlas/arrays/GridWalks.java) is runnable. This excerpt is taken from that class and checked against it during review.

```java
  public static int[] rowMajor(int[][] grid) {
    int size = cellCount(grid);
    int[] result = new int[size];
    int next = 0;
    for (int[] row : grid) {
      for (int value : row) result[next++] = value;
    }
    return result;
  }
```

Before an inner-loop visit, all preceding rows and the earlier part of the current row have been emitted. Emitting the current value extends that prefix by one position. When the inner loop ends, the full row is done. Since the outer loop advances strictly, no row is repeated. No value-based condition is needed.

![Diagram: nested grid scans](diagrams/nested-grid-scans.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["r 0: 1 2 3"] --> B["emit 1, then 2, then 3"]
  B --> C["advance row; reset column"]
  C --> D["r 1: 4 5 6"]
  D --> E["emit 4, then 5, then 6"]
  E --> F["result: 1 2 3 4 5 6"]
```

</details>

The [editable diagram](diagrams/nested-grid-scans.mmd) represents the loop reset, not just the final array.

## A trace and a different order

For `[[1,2,3],[4,5,6]]`, row 0 gives 1,2,3 and row 1 gives 4,5,6. In column-major order, column 0 gives 1,4, column 1 gives 2,5 and column 2 gives 3,6. The outputs differ even though the same six cells are read.

To implement column-major traversal, keep the subscript meaning fixed and change which loop is outside. Reversing `grid[row][column]` to `grid[column][row]` is a transpose access, not a safe shortcut for changing visit order. It can fail as soon as R differs from C.

## Cost and failure conditions

Let N be the actual cell count and R the row count. Validation is O(R), emission is O(N), and returned output is O(N). Auxiliary state beyond output is O(1). For a positive rectangular R-by-C matrix, time is O(R*C). A zero-width input still needs O(R) validation.

A nested loop is not automatically quadratic in one variable. An R-by-C grid has two dimensions. Also, replacing two loops with a single flattened loop still performs N visits; it changes notation, not the required amount of work.

The pattern does not by itself solve a shortest path, connectivity, an obstacle walk or a sorted-matrix search. Those tasks need their own conditions and reasoning. It is the baseline coverage mechanism, not a substitute for the requested order or output contract.

## Practice and related patterns

Easy 867 Transpose Matrix uses every position but writes it to `(column,row)` in fresh output. Easy 1572 Matrix Diagonal Sum can start with a full scan using `row==column` or `row+column==n-1`, then reduce the work to direct diagonal coordinates. See [verified practice and separate solutions](../problem-sets/matrix-traversal-contracts.md).

Compare [shrinking boundaries](shrinking-grid-boundaries.md) when the required order follows the outer edge. The [comparison guide](../comparisons/grid-scans-vs-boundary-simulation.md) explains why both can be linear yet preserve different state.

## Revision

Explain the inner-loop reset, state the rectangular assumption and name what the two indices mean. Then trace a 2-by 3 input. If that trace needs a square to work, the bounds are not grounded in the actual shape.

[Arrays](../04-arrays/README.md) · [Root](../README.md)
