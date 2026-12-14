# Matrix Traversal through visits, not values

I start by deciding what one visit means. In a matrix, the value is not enough to identify the cell. Two cells can both contain 7 and still need separate visits. The position is the pair `(row, column)`. A traversal chooses an order for those positions.

A row scan, a column scan and a clockwise walk can read the same matrix without changing a single value. Their outputs differ because the visit order differs. That is the main distinction in this lesson.

This is Atlas source row 04.26. Its mapped techniques are Nested Loops and Boundary Simulation. The separate Spiral Matrix row 04.27 remains unfinished. The spiral example here makes boundary simulation concrete; it does not complete that later source entry.

## Why this exists

A seating grid, image or table has two coordinates. Before trying to optimise a grid problem, I need a reliable way to cover its cells. A nested row scan is the baseline when every position needs processing. A boundary state is useful when the required order keeps following the outside of a shrinking rectangle.

Neither approach needs sorted values. Neither is a matrix search optimisation. An unsorted target may still require checking every cell. Later matrix search and rotation have separate contracts.

## Prerequisites

Read [array traversal](01-array-traversal.md), [array ownership](02-insertion-and-deletion.md) and the [loops chapter](../../01-programming-fundamentals/README.md). A loop invariant explains what has already been visited. An output array and an auxiliary work table are different space costs.

The existing [Nested Loops foundation](../../patterns/nested-enumeration.md) explains explicit candidate enumeration. The matrix-specific [nested-loop pattern](../../patterns/nested-grid-scans.md) explains independent row and column control. The [boundary pattern](../../patterns/shrinking-grid-boundaries.md) explains why visited state can sometimes be compressed into four numbers.

## Java has rows, not one compulsory rectangle

For `int[][] grid`, `grid.length` is the number of row references. `grid[row].length` is the length of one particular row. The language permits rows of different lengths, null rows and repeated references to the same row array. A rectangular matrix is an extra input condition, not something the type guarantees.

Our row-major helper accepts ragged rows but rejects null rows. It visits each existing position once. The column-major and spiral helpers require a rectangular shape and validate every row before making output. An empty outer array is allowed. An R-by-zero matrix is allowed. A null row is rejected even when the first row has length zero.

Do not read `grid[0].length` before establishing that row 0 exists and is nonnull. Do not use `grid.length` as the column bound just because a square example happened to work.

Logical row-major order means that a row is visited before the next row. Java's array-of-arrays representation does not guarantee one contiguous rectangle. This lesson makes no universal speed claim about row scans versus column scans.

## Visual model

![Diagram: 26 matrix traversal](../diagrams/26-matrix-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Grid rows: 1 2 3 / 4 5 6"] --> B["Row order: 1 2 3 4 5 6"]
  B --> C["Column order: 1 4 2 5 3 6"]
  C --> D["Boundary starts: top 0, bottom 1, left 0, right 2"]
  D --> E["Top emits 1 2 3; top becomes 1"]
  E --> F["Right emits 6; right becomes 1"]
  F --> G["Bottom emits 5 4; bottom becomes 0"]
  G --> H["No rows remain; boundary order is 1 2 3 6 5 4"]
```

</details>

The separate editable source is [here](../diagrams/26-matrix-traversal.mmd). This is an order diagram, not a claim that those six values occupy one Java memory block.

## Nested loops, step by step

For row-major traversal, choose row 0 and read columns 0 through C-1. Move to row 1 and reset the column index to 0. Continue until all rows are done. On ragged input, use each row's own length.

The invariant before processing `(r,c)` is that every earlier row is fully emitted and positions 0 through c-1 in row r are emitted. No later position has been emitted. Incrementing c adds exactly the next unvisited position. Advancing r starts a new row. That gives both coverage and no duplicates.

For column-major traversal, swap the loop roles, not the meaning of `grid[row][column]`. Choose column 0 and read every row at that column. Then choose column 1. A common bug is to reverse both the loops and the subscripts, accidentally restoring the old order or accessing a nonexistent row.

For the grid `[[1,2,3],[4,5,6]]`, the row pairs are `(0,0),(0,1),(0,2),(1,0),(1,1),(1,2)`. Column order is `(0,0),(1,0),(0,1),(1,1),(0,2),(1,2)`. Six visits happen in either case. Nesting does not by itself mean O(n squared) when the two dimensions have different names and bounds.

## A direct simulation baseline

Suppose the requested order is clockwise from the top-left cell. A simple simulation stores a boolean for every position. Start facing right. Emit the current cell and mark it seen. If the next position is outside the matrix or already seen, turn clockwise. Continue until N values have been emitted.

The direction vectors are right `(0,1)`, down `(1,0)`, left `(0,-1)` and up `(-1,0)`. This baseline separates movement from values. It does not mark input with a sentinel, because every int value is valid input and the source must stay unchanged.

The visited table is straightforward state, not a brute-force exponential search. Its time is linear in the number of cells plus row validation. Its extra table is also linear. After the last emission there is no next cell to find, so the implementation stops before making an unnecessary move.

## Compressing visited state into boundaries

For this particular outside-in walk, visited positions always form completed outside strips. The remaining unvisited cells are one rectangle. That shape allows four bounds to replace the entire visited table.

1. Set `top=0`, `bottom=R-1`, `left=0`, `right=C-1`.
2. Continue only while `top<=bottom` and `left<=right`.
3. Emit the top row from left to right, then increment top.
4. Emit the right column from the new top down to bottom, then decrement right.
5. If a row remains, emit the bottom row from right to left, then decrement bottom.
6. If a column remains, emit the left column from bottom to top, then increment left.
7. Start the next layer.

The guards after the first two edges matter. A single remaining row is consumed by the top pass. Reading it again as the bottom pass repeats values. A single remaining column can be consumed by the right pass. Reading it again as the left pass has the same bug.

## Why the four-boundary walk is correct

At the beginning of a layer, every cell outside the inclusive bounds has been emitted once, and every cell inside has not been emitted. The top pass removes one full edge. Updating top means that the following right pass cannot include the old top-right corner again.

Decrementing right similarly excludes the old bottom-right corner from the bottom pass. The remaining-row guard prevents revisiting the top edge when no row remains. Decrementing bottom excludes the old bottom-left corner from the final pass. The remaining-column guard prevents revisiting a consumed column.

Each successful layer removes at least one row or column from a nonempty remaining rectangle. The bounds move inward and cannot expand. Eventually one pair crosses. The invariant then leaves no unvisited cells. Since each edge is removed immediately after emission, no cell belongs to two passes.

This state compression depends on the shape of the remaining region. It does not automatically solve obstacles, holes, arbitrary starting points or disconnected cells. A general grid walk may need visited state or another graph algorithm.

## Detailed dry run

Use `[[1,2,3,4],[5,6,7,8],[9,10,11,12]]`. The initial bounds are top 0, bottom 2, left 0 and right 3.

The top pass emits 1,2,3,4 and moves top to 1. The right pass emits 8,12 and moves right to 2. The bottom pass emits 11,10,9 and moves bottom to 1. The left pass emits 5 and moves left to 1.

Only row 1, columns 1..2 remain. The next top pass emits 6,7 and moves top to 2. The right loop has no row to visit. The bottom guard fails because 2 is greater than 1. The final loop also has no row to visit. The outside loop stops.

The complete result is `[1,2,3,4,8,12,11,10,9,5,6,7]`. The source matrix is unchanged. Compare the [worked state trace](../../worked-examples/grid-boundary-trace.md), including the single-column failure case.

## Runnable Java

[GridWalks.java](../src/main/java/atlas/arrays/GridWalks.java) contains all four complete traversal methods and shape checks. [MatrixPractice.java](../src/main/java/atlas/arrays/MatrixPractice.java) contains transpose and diagonal-sum applications. [GridWalksDemo.java](../src/main/java/atlas/arrays/GridWalksDemo.java) prints the row, column, boundary and visited orders beside the unchanged source. The [tests](../src/test/java/atlas/arrays/GridWalksTest.java) use a separate coordinate-rank oracle rather than trusting two similar loops to agree.

Run from the repository root after compiling:

```text
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.GridWalksDemo
```

The implementation fence below is kept equal to the separate source file during review.

```java
package atlas.arrays;

import java.util.Objects;

/** Read-only walks. Returned value arrays are new and do not share matrix storage. */
public final class GridWalks {
  private GridWalks() {}

  /** Ragged rows are allowed, but null rows are not. Time is O(rows + cells). */
  public static int[] rowMajor(int[][] grid) {
    int size = cellCount(grid);
    int[] result = new int[size];
    int next = 0;
    for (int[] row : grid) {
      for (int value : row) result[next++] = value;
    }
    return result;
  }

  /** Requires a rectangular shape, including zero rows or zero columns. */
  public static int[] columnMajor(int[][] grid) {
    int columns = rectangularColumns(grid);
    int[] result = new int[cellCount(grid)];
    int next = 0;
    for (int column = 0; column < columns; column++) {
      for (int row = 0; row < grid.length; row++) result[next++] = grid[row][column];
    }
    return result;
  }

  /** Clockwise outside-in traversal. Four bounds replace a visited table. */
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

  /** Direct simulation baseline. Extra visited storage is O(rows + cells). */
  public static int[] visitedSpiral(int[][] grid) {
    int columns = rectangularColumns(grid);
    int size = cellCount(grid);
    int[] result = new int[size];
    if (size == 0) return result;
    boolean[][] seen = new boolean[grid.length][columns];
    int[] dr = {0, 1, 0, -1};
    int[] dc = {1, 0, -1, 0};
    int row = 0;
    int column = 0;
    int direction = 0;
    for (int next = 0; next < size; next++) {
      result[next] = grid[row][column];
      seen[row][column] = true;
      // There is no next cell after the final emission.
      if (next == size - 1) break;
      int nr = row + dr[direction];
      int nc = column + dc[direction];
      if (nr < 0 || nr >= grid.length || nc < 0 || nc >= columns || seen[nr][nc]) {
        direction = (direction + 1) % 4;
        nr = row + dr[direction];
        nc = column + dc[direction];
      }
      row = nr;
      column = nc;
    }
    return result;
  }

  /** Validates all rows before any output allocation. */
  static int rectangularColumns(int[][] grid) {
    Objects.requireNonNull(grid, "grid");
    int columns = grid.length == 0 ? 0 : Objects.requireNonNull(grid[0], "row").length;
    for (int[] row : grid) {
      Objects.requireNonNull(row, "row");
      if (row.length != columns) throw new IllegalArgumentException("rectangular grid required");
    }
    return columns;
  }

  static int cellCount(int[][] grid) {
    Objects.requireNonNull(grid, "grid");
    long count = 0;
    for (int[] row : grid) count += Objects.requireNonNull(row, "row").length;
    if (count > Integer.MAX_VALUE) throw new IllegalArgumentException("flat output is too large");
    return (int) count;
  }
}
```

## Time and space

Let R be the number of row references and N the total number of actual cells. Row validation and cell counting take O(R). Every traversal emits N values, so each is O(R+N) overall. For positive rectangular dimensions C, N=R*C and this simplifies to O(R*C). Keep O(R+N) when zero columns are allowed: an R-by-zero input still has R row references to validate.

Each traversal returns an O(N) int array. Row-major, column-major and boundary traversal use O(1) auxiliary state beyond output. Visited simulation adds a boolean array-of-arrays requiring O(R+N) storage on nonempty input. Empty input exits before that table is allocated.

All traversal methods read every cell when the result requires every value. Boundary compression improves auxiliary storage, not the asymptotic visit count. The baseline and optimised method both have linear time.

The flattened output size is counted in long. More than Integer.MAX_VALUE positions are rejected before output allocation. A permitted size can still exceed available heap. No practical safe heap size is promised. A shared row reference can make the logical cell count huge without allocating huge input storage; the tests use that to exercise the rejection safely.

Transpose has O(R+N) time and O(C+N) returned storage because the output has C row arrays. An R-by-zero transpose has zero output rows, so a plain int[][] cannot retain the old R as hidden width metadata. A double transpose is only promised to restore nonempty dimensions. Diagonal sum validates all rows then reads at most two positions per row. It takes O(R) time and O(1) auxiliary storage.

## Recognition and alternatives

If every existing cell matters and order is flexible, begin with a row scan. If a task groups work by column, a column scan expresses that grouping. If the next requested cell follows a rectangular outside edge, ask whether four shrinking bounds describe all remaining work. If holes break that rectangle, do not erase the visited state without a new proof.

Transpose maps `(r,c)` to `(c,r)` in fresh output. It is not matrix rotation. Diagonal sum asks for a subset of positions; scanning all cells works, but direct diagonal coordinates avoid unnecessary visits. Read the [comparison](../../comparisons/grid-scans-vs-boundary-simulation.md) before treating all matrix loops as interchangeable.

## Edge cases and common mistakes

Empty outer input and zero columns return empty traversal results. Single rows and columns need no duplicate edge. Odd square centers appear once. Duplicate values are ordinary data, not visited markers. Negative and extreme int values are copied without arithmetic. Null input or rows are rejected. Ragged row-major input is supported, while rectangular-only methods reject it before output.

Repeated row references still represent different logical row positions. Reading them is safe. Writing a sentinel would mutate every alias, which is another reason not to use source values as visited state.

Testing only squares hides row/column confusion. Testing only distinct values helps reveal duplicate coordinates, but random duplicates are also needed to show that correctness does not depend on uniqueness. Test tall, wide, thin, zero-width and odd-center shapes independently.

## Practice and increasing hints

The [practice guide](../../problem-sets/matrix-traversal-contracts.md) separates hints from original solutions. Easy 867 Transpose Matrix checks coordinate mapping and fresh output. Easy 1572 Matrix Diagonal Sum checks subset traversal and the common center. Medium 54 Spiral Matrix checks boundary simulation and collapsed dimensions. Their official contracts and examples are verified. Local adapter results are not online acceptance.

No Hard problem is forced into this entry. Later matrix rows retain their own work and coverage gates.

## Revision and interview questions

Why can `int[][]` be ragged? The outer array stores row references, and each row has its own length. What makes column-major traversal need an extra shape condition? A column position must exist in every row that it visits.

Why do four bounds replace visited state here? Every unvisited position remains inside one rectangle. What fails with obstacles? The remaining region may no longer be representable by those four numbers.

Why is a visited baseline still linear time? It takes one step per emitted cell and uses constant-time local checks. Why is the boundary version not constant total space? It still returns N values. What does O(R+N) preserve that O(R*C) hides? Validation of an input with many empty rows.

Before moving on, trace a 1-by 4 row, a 4-by 1 column and the final center of a 3-by 3 square. State which edge becomes unavailable after each bound update. That explanation is more useful than memorising four loops.

Return to the [Arrays chapter](../README.md) or [repository root](../../README.md).
