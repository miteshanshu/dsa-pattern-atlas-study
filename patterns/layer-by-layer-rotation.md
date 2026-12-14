# Layer-by-layer rotation

Instead of composing reflections, I follow a cell through one clockwise permutation cycle. A top-edge value belongs on the right edge. That right-edge value belongs on the bottom, then the bottom goes left, then the left goes top. One temporary value is enough to rotate those four positions safely.

![Diagram: layer by layer rotation](diagrams/layer-by-layer-rotation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Save top: first,column"] --> B["Left enters top"]
 B --> C["Bottom enters left"]
 C --> D["Right enters bottom"]
 D --> E["Saved top enters right"]
 E --> F["Next top column, excluding last corner"]
 F --> G["After the ring, move one layer inward"]
```

</details>

## Recognition cues

Use this pattern when an in-place permutation breaks into small cycles and each cycle can be represented exactly once. For a square 90-degree turn, choosing one top-edge position per cycle makes that ownership simple. This is not the same as shifting a spiral ring by one item. For a layer with side length s, a quarter turn moves by s-1 positions around its boundary, not generally by one cell.

## State and coordinate roles

For layer first, set last=n -1-first and offset=column-first. The representative top cell is (first, column). Its clockwise destinations are right (column, last), bottom (last, last-offset) and left (last-offset, first). Applying the map again returns to top.

The loop uses first<=column<last. If column reached last, that top-right corner would represent the same cycle already represented by the first top-left corner. For a layer side length s, exactly s -1 representatives own 4(s -1) boundary cells. That equals the ring's perimeter cell count. The odd one-cell center is not a ring to rotate.

## Safe write order

Save the top value before overwriting it. Pull left into top, bottom into left and right into bottom, then put saved top into right. The pull order runs against the direction of value movement so every needed old value is still available when read. If I instead write top into right immediately and later read right, I have already lost the old right value.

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

The exact complete class is embedded so the template and all validation compile together. layersClockwise is the selected method. There is no recursive inner-layer call or hidden stack. independentSquare rejects invalid shape or duplicate row identities before the cycle loop starts.

## Loop invariant and proof

At the start of a layer, all outer layers have their final rotated values, and the current and deeper layers retain their original values except for cycles already completed in the current layer. A completed cycle contains exactly the four old values at their destinations. Later representatives in the same layer choose different cells, so they cannot disturb it.

Every boundary cell belongs to exactly one of the top/right/bottom/left positions from exactly one representative. Different layers do not share cells. Therefore finishing a ring settles its entire boundary. Incrementing first leaves a smaller square with the same problem. Termination occurs after floor(n/2) layers, leaving only an already-fixed odd center when present.

The coordinate proof and representative-count proof work together. Merely counting writes is not enough, since a wrong permutation can still touch every cell. The four destinations must match the clockwise formula.

## Dry run

For a 3-by-3 grid, first 0 and last 2. At column 0, offset 0, the positions are top (0,0)=1, right (0,2)=3, bottom (2,2)=9 and left (2,0)=7. Saving 1 then pulling 7,9,3 puts them at top, left, bottom and finally right respectively.

At column 1, offset 1, the positions are 2,6,8,4. Their cycle completes the boundary. Column 2 is excluded. Advancing first to 1 fails first<n/2, leaving center 5 unchanged. [Every intermediate matrix](../worked-examples/square-turn-trace.md) is shown separately.

## Baseline and tradeoffs

Fresh coordinate copying reads each source and writes one destination with O(n^2) output storage. Layer cycles save that output but demand careful representative ownership and overwrite order. Transpose plus reverse also uses O(1) auxiliary space and has a shorter compositional proof. Layer cycles are not a better asymptotic-time algorithm. They expose permutation cycles more directly and may make a later in-place permutation easier to recognize.

## Failure cases

A rectangle does not generally have four-cell cycles under the square formula. Null, jagged or repeated-row storage also violates the chosen in-place contract. Use the copy baseline for rectangular output and a separate contract for any other storage model. Do not apply the same layer bounds to a spiral read with a single remaining row or column; that traversal has different boundary guards.

## Complexity, edge cases and tests

The sum of boundary cells across all rings is n^2 for even n and n^2-1 for odd n. The rotation and pairwise alias validation are both O(n^2), using O(1) auxiliary state. Payload values are not added or multiplied, so MIN_VALUE, MAX_VALUE and duplicates are safe. Empty squares and one-cell squares have no moving cycle. Every validation check happens before writes.

The tests compare both techniques with an independently indexed destination-first copy. They also check row identities, invalid-input nonmutation, four-turn restoration and large seeded square variety. A symmetric or all-equal example alone cannot reveal direction mistakes. Distinct labeled cells and an asymmetric counterexample are better first traces.

See [the main lesson](../04-arrays/notes/28-matrix-rotation.md), [transpose and reverse](transpose-and-reverse.md), [the trace](../worked-examples/square-turn-trace.md), [ownership comparison](../comparisons/physical-turns-and-views.md) and [practice](../problem-sets/matrix-turn-contracts.md).
