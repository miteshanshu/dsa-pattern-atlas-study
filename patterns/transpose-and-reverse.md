# Transpose and reverse

A clockwise square turn can be split into two reflections. I transpose the square, then reverse the elements inside every row. The advantage is a short proof. Each operation changes one coordinate in a way I can track.

![Diagram: transpose and reverse](diagrams/transpose-and-reverse.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original row r, column c"] --> B["Swap only one triangle"]
 B --> C["Transpose: row c, column r"]
 C --> D["Reverse elements in each row"]
 D --> E["Row c, column n-1-r"]
 E --> F["Clockwise quarter turn"]
```

</details>

## Recognition cues

Look for a square matrix that must be rotated in place by a multiple of 90 degrees. The output has the same dimensions and every position has an exact partner. A reflection or transpose may be easier to implement than a direct jump for each cell. This technique is not for arbitrary angles, interpolation or rectangular shape changes in the same row arrays.

## State and invariants

During transpose, the outer row loop chooses one endpoint of an off-diagonal pair. The inner loop visits columns strictly greater than row. Every pair has exactly one smaller row coordinate, so one such visit is sufficient. Previously swapped pairs are not touched again. Diagonal cells already equal their own transpose positions and need no write.

During row reversal, cells before left and after right already contain their final mirrored values for that row. Swapping left and right settles two more. Increment left and decrement right until they meet or cross. An odd middle element stays where it is.

## Derivation and correctness

Track original value A[r][c]. After transpose it is at T[c][r]. Reversing row c puts it at B[c][n -1-r]. That is exactly the clockwise destination. Since both stages are bijections, no value disappears or is duplicated. Correctness follows for every coordinate, not just the example corners.

Transpose is its own inverse. Reversing a row is also its own inverse, but their composition is not commutative. Transpose then reverse each row is clockwise. Reverse each row then transpose is counterclockwise. Transpose then reverse row order is counterclockwise. Reverse row order then transpose is clockwise. Naming the axis and order prevents a memorized rule from turning into a direction bug.

## Template implementation

```java
package atlas.arrays;

import java.util.Objects;

/** Quarter turns. In-place methods preserve outer and individual row identities. */
public final class MatrixTurns {
  private MatrixTurns() {}

  /** Clockwise square turn: transpose one triangle, then reverse each row. */
  public static void transposeReverseClockwise(int[][] matrix) {
    int n = independentSquare(matrix);
    for (int row = 0; row < n; row++) {
      for (int column = row + 1; column < n; column++) {
        int saved = matrix[row][column];
        matrix[row][column] = matrix[column][row];
        matrix[column][row] = saved;
      }
    }
    for (int[] row : matrix) {
      for (int left = 0, right = n - 1; left < right; left++, right--) {
        int saved = row[left];
        row[left] = row[right];
        row[right] = saved;
      }
    }
  }

  /** Clockwise square turn: disjoint four-cell cycles, outside layer first. */
  public static void layersClockwise(int[][] matrix) {
    int n = independentSquare(matrix);
    for (int first = 0; first < n / 2; first++) {
      int last = n - 1 - first;
      for (int column = first; column < last; column++) {
        int offset = column - first;
        int savedTop = matrix[first][column];
        matrix[first][column] = matrix[last - offset][first];
        matrix[last - offset][first] = matrix[last][last - offset];
        matrix[last][last - offset] = matrix[column][last];
        matrix[column][last] = savedTop;
      }
    }
  }

  /** Read-only rectangular baseline. Fresh output, not an in-place solution to 48. */
  public static int[][] clockwiseCopy(int[][] matrix) {
    int columns = rectangularColumns(matrix);
    int[][] result = new int[columns][matrix.length];
    for (int row = 0; row < matrix.length; row++) {
      for (int column = 0; column < columns; column++) {
        result[column][matrix.length - 1 - row] = matrix[row][column];
      }
    }
    return result;
  }

  /** Signed clockwise quarter-turn count. A fresh square result even for zero turns. */
  public static int[][] turnedCopy(int[][] matrix, int clockwiseTurns) {
    int n = squareSize(matrix);
    int turns = Math.floorMod(clockwiseTurns, 4);
    int[][] result = new int[n][n];
    for (int row = 0; row < n; row++) {
      for (int column = 0; column < n; column++) {
        switch (turns) {
          case 0 -> result[row][column] = matrix[row][column];
          case 1 -> result[column][n - 1 - row] = matrix[row][column];
          case 2 -> result[n - 1 - row][n - 1 - column] = matrix[row][column];
          case 3 -> result[n - 1 - column][row] = matrix[row][column];
          default -> throw new AssertionError("unreachable turn");
        }
      }
    }
    return result;
  }

  /** Every shape and alias check finishes before an in-place method writes. */
  private static int independentSquare(int[][] matrix) {
    int n = squareSize(matrix);
    // Pairwise identity checks keep O(1) space and O(n^2) total validation time.
    for (int row = 0; row < n; row++) {
      for (int previous = 0; previous < row; previous++) {
        if (matrix[row] == matrix[previous]) {
          throw new IllegalArgumentException("in-place rows must be independent");
        }
      }
    }
    return n;
  }

  static int squareSize(int[][] matrix) {
    int columns = rectangularColumns(matrix);
    if (columns != matrix.length) throw new IllegalArgumentException("square matrix required");
    return columns;
  }

  private static int rectangularColumns(int[][] matrix) {
    Objects.requireNonNull(matrix, "matrix");
    if (matrix.length == 0) return 0;
    Objects.requireNonNull(matrix[0], "row");
    int columns = matrix[0].length;
    for (int[] row : matrix) {
      Objects.requireNonNull(row, "row");
      if (row.length != columns) throw new IllegalArgumentException("rectangular matrix required");
    }
    return columns;
  }
}
```

This is the exact complete production class, not an uncompiled fragment. The method transposeReverseClockwise is the selected technique. The other methods make the baseline and competing pattern explicit. The private independentSquare check finishes before writes, rejecting null/jagged/nonsquare/aliased rows. The pairwise identity check is O(n^2), so validation does not invalidate the advertised O(1) auxiliary bound.

## Walk a 2-by-2 square

Start [[1,2],[3,4]]. The only off-diagonal swap exchanges 2 and 3, giving [[1,3],[2,4]]. Reversing each row gives [[3,1],[4,2]]. Original 2 at (0,1) lands at (1,1), matching destination (1,2-1-0).

If I reverse the original rows' elements first, the intermediate becomes [[2,1],[4,3]], then transpose gives [[2,4],[1,3]]. That is counterclockwise. Both outputs preserve the same multiset, so checking only sums or sorted values cannot detect the direction bug.

## When it does not apply

A 3-by-4 input transposes to 4-by-3. The original fixed row storage is not shaped for the result. A separate output is the straightforward baseline. Rotation by 45 degrees is also not a permutation of the same integer cell coordinates and needs different image-processing semantics. A library view can encode new strides, but plain int[][] has no stride metadata to change.

For square input with shared row references, the logical coordinate proof assumes storage independence that the input does not satisfy. Reject that case before mutation. A shallow outer clone does not repair it.

## Costs and checks

The strict triangle has n (n -1)/2 pair swaps. Row reversals use `n*floor(n/2)` swaps. Their sum is quadratic and each swap uses one int temporary. Shape and pairwise row-identity validation are included, so total O(n^2) time and O(1) auxiliary space hold. Avoid claiming a measured speed advantage over layer cycles without a benchmark.

Tests use destination-first fresh coordinate output as an independent oracle, exhaustive binary squares through size 3, 1200 seeded full-int squares, repeated four-turn restoration, odd centers, official examples and before-write validation checks. A property like four turns restore input is useful but insufficient alone: an implementation that does nothing also passes it. The single-turn oracle is essential.

See [the main lesson](../04-arrays/notes/28-matrix-rotation.md), [layer cycles](layer-by-layer-rotation.md), [the trace](../worked-examples/square-turn-trace.md) and [practice](../problem-sets/matrix-turn-contracts.md).
