# 2D Prefix Sum

[Arrays](../04-arrays/README.md) | [Main lesson](../04-arrays/notes/30-2d-subarray-problems.md) | [Root](../README.md)

## Central idea and why it works

Store the total before a boundary on both axes. `P[r][c]` covers rows before r and columns before c. I can then express a rectangle as a signed combination of four origin-anchored rectangles. This is the two-dimensional form of [prefix cancellation](prefix-sum.md), not a new ordering assumption about the matrix.

In a query, subtract the strip above and the strip left. Their overlap was subtracted twice, so add it back once. Check an unwanted top-left cell's coefficient, `1-1-1+1=0`. A wanted cell has coefficient one. That is the proof behind the signs.

## Recognition clues, uses and preconditions

Choose this when many queries ask for sums of specified axis-aligned contiguous regions over unchanged data. Cell signs and row/column ordering do not matter. The operation must support the cancellation being used. Adding integers does. A prefix minimum does not have a subtraction inverse that recovers an arbitrary rectangle minimum.

It also supports testing all rectangles or all squares, but does not reduce how many candidates exist. For one small query, direct scanning may cost less memory and setup. If individual updates are mixed with queries, a static table becomes stale. Rebuild or choose a dynamic structure with its own proof and costs. A difference array addresses a batch of updates followed by reconstruction, not arbitrary online queries.

## Implementation contract

This whole class is the same checked implementation used by the main lesson. Coordinates are half-open. Empty valid rectangles return zero. It owns its table and retains no reference to the input. It rejects null and ragged rows, rather than assuming that every Java 2D array is rectangular.

## Template implementation

```java
package atlas.arrays;

import java.util.Objects;

/** A detached padded prefix table. Query endpoints are half-open. */
public final class RectangleSums {
  private final int rows;
  private final int columns;
  private final long[][] prefix;

  public RectangleSums(int[][] matrix) {
    columns = columnsOf(matrix);
    rows = matrix.length;
    prefix = new long[Math.addExact(rows, 1)][Math.addExact(columns, 1)];
    for (int row = 0; row < rows; row++) {
      long rowSum = 0;
      for (int column = 0; column < columns; column++) {
        rowSum = Math.addExact(rowSum, matrix[row][column]);
        prefix[row + 1][column + 1] = Math.addExact(prefix[row][column + 1], rowSum);
      }
    }
  }

  /** Empty rectangles are allowed. Invalid or reversed endpoints are rejected. */
  public long sum(int top, int left, int bottom, int right) {
    if (top < 0 || left < 0 || bottom < top || right < left || bottom > rows || right > columns) {
      throw new IndexOutOfBoundsException("Expected ordered half-open rectangle endpoints");
    }
    // Subtract vertical strips first. Checked intermediates may throw even if a
    // mathematically rearranged final expression would fit in a long.
    long throughRight = Math.subtractExact(prefix[bottom][right], prefix[top][right]);
    long beforeLeft = Math.subtractExact(prefix[bottom][left], prefix[top][left]);
    return Math.subtractExact(throughRight, beforeLeft);
  }

  public int rows() {
    return rows;
  }

  public int columns() {
    return columns;
  }

  static int columnsOf(int[][] matrix) {
    Objects.requireNonNull(matrix, "matrix");
    if (matrix.length == 0) return 0;
    int columns = Objects.requireNonNull(matrix[0], "row").length;
    for (int[] row : matrix) {
      Objects.requireNonNull(row, "row");
      if (row.length != columns) throw new IllegalArgumentException("Ragged matrix");
    }
    return columns;
  }
}
```

During construction, rowSum contains the current row before the next column. The prefix above contains earlier rows over the same column span. They are disjoint, so their sum builds the next prefix entry. Induction in row-major order proves the table definition.

## Diagram and worked example

![Diagram: padded rectangle prefix](diagrams/padded-rectangle-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Padded prefix rows for 2,-1,3 / 0,4,-2"] --> B["P0: 0,0,0,0"]
  B --> C["P1: 0,2,1,4"]
  C --> D["P2: 0,2,5,6"]
  D --> E["Right block: big 6 minus left 2 =4"]
  E --> F["Above strip is empty in this example"]
```

</details>

Editable [source](diagrams/padded-rectangle-prefix.mmd). Use matrix `[[2,-1,3],[0,4,-2]]`. Start with a zero row. The first row's running totals are 2,1,4. The second row's are 0,4,2. Add them to the earlier-row totals to obtain 2,5,6. The diagram lists all padded rows.

For `[0,2) x [1,3)`, take bottom-right6, subtract above 0, subtract left 2, add corner 0, giving 4. For `[1,2) x [1,3)`, use `6-4-2+2=2`, matching 4-2. For `[1,1) x [0,3)`, the identical top and bottom strip values cancel to zero. The sentinel row and column avoid a separate origin-edge formula.

## Complexity and arithmetic

For positive R, C, construction takes O(RC), owned table O(RC), and every query O(1). The exact padded size is `(R+1)(C+1)`. Java allocates row arrays and validation checks all R row references. With empty dimensions allowed, O((R+1)(C+1)) is the honest construction/storage bound. Queries perform a fixed number of checks, reads and subtractions, not an area scan.

The class checks padding additions, row totals, table totals and query strip differences. It can throw on an intermediate overflow even when another algebraic grouping would produce a representable final result. This explicit contract is safer than returning a wrapped number. A long table is not arbitrary precision and an allocation can fail independently of arithmetic.

## Variants, mistakes and failure conditions

An inclusive query adapts bottom and right by adding one. Do that only once. A row-prefix table is an intermediate tradeoff, O(RC) preparation and O(height) query, rather than the full four-corner table. A table stored in the input saves separate storage but destroys the original cells and can overflow a narrow cell type. This implementation deliberately does neither.

Do not subtract the overlap during a query, mix table offsets with cell indices, or treat the snapshot as a live view. Do not assume a constant-time query means all target rectangles can be counted in linear time. A negative matrix still works because cancellation does not need monotonicity.

## Practice, alternatives and revision

[Medium 304](https://leetcode.com/problems/range-sum-query-2d-immutable/) directly checks the query contract. [Hard 1074](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/) can use the table as a baseline, but [row compression](row-compression.md) reduces its target-count search further. [Practice hints and original adapters](../problem-sets/rectangle-sums-and-target-counts.md) separate these uses.

Before using the pattern, state the region convention, what each prefix entry means, the data's update policy, the sum type, and the query count. If I cannot derive the four signs from cell contributions, I should not rely on a memorized formula. See the [comparison](../comparisons/rectangle-prefix-vs-compression.md) and [trace](../worked-examples/rectangle-boundaries-and-bands.md).
