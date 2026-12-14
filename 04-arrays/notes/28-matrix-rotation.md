# Matrix Rotation

A quarter turn changes where each cell belongs. For a square of size n, the value at row r and column c moves to row c and column n -1-r after a clockwise turn. I start with that destination. Once it is clear, the swaps have something exact to prove.

This is Atlas source 04.28 on PDF page 4. It lists **Transpose + Reverse** and **Layer-by-Layer Rotation**. Both get their own guide here. Earlier spiral traversal reads cells in an order. Rotation changes positions. It does not mean shifting every ring by one element, and it does not complete later matrix-search or 2D-prefix-sum rows.

## Why this concept exists

An image stored as a grid may need a quarter turn before display. Board states and grid problems may ask whether two arrangements differ only by orientation. A fresh output is easy to construct, but an in-place problem forbids using another matrix. Rotation is a useful case of expressing one permutation through simpler swaps or disjoint cycles.

The shape and ownership requirements matter as much as the values. A 2-by-3 grid becomes 3-by-2. A fixed square can keep its shape and storage. An array view may only change how indices are interpreted, leaving the same backing data shared. These are different contracts, not interchangeable optimizations.

## Prerequisites

Read [matrix traversal](26-matrix-traversal.md), [spiral boundaries](27-spiral-matrix.md), [array reversal](05-reverse-an-array.md) and [complexity](../../02-time-and-space-complexity/README.md). I need zero-based indices, independent row arrays, a saved temporary value and the difference between copying values and copying references.

## Visual explanation

![Diagram: 28 matrix rotation](../diagrams/28-matrix-rotation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Source r,c"] --> B["Clockwise: c,n-1-r"]
 B --> C["First choose ownership"]
 C --> D["Same square: validate rows"]
 D --> E["Transpose, then reverse rows"]
 E --> F["Alternative: four-cell layers"]
 F --> G["Fresh output allowed? Copy coordinates"]
 G --> H["Only equality? Compare four maps"]
```

</details>

Both in-place methods implement the same mapping. Their intermediate states differ. A diagram showing a clockwise turn must not silently switch to a library's counterclockwise convention.

## Core explanation

### Derive the destination before touching the array

Draw a 3-by-3 grid. Its top row 1,2,3 becomes the last column, top to bottom. Original row 0 becomes new column 2. Original row 1 becomes new column 1. Original column 0 becomes new row 0. Generalizing gives destination (c, n -1-r).

After two turns the destination is (n -1-r, n -1-c). After three it is (n -1-c, r). After four it returns to (r, c). These maps form a permutation of the same square cells. For an odd square, the center maps to itself.

### Technique 1: transpose plus reverse

Transpose exchanges (r, c) with (c, r). Only one strict triangle is swapped, otherwise a second visit would undo the first. Now reverse each row. A value at (c, r) goes to (c, n -1-r), which is the clockwise destination. See [the full technique guide](../../patterns/transpose-and-reverse.md) for loop invariants, a reusable template and direction comparisons.

Reversing row order after transpose gives the other direction. Reversing each row before transpose also gives the other direction. The words "reverse the matrix" are too vague. Say which axis is reversed and when.

### Technique 2: layer-by-layer rotation

One clockwise cell map has cycles of length four, except an odd center. In layer first, set last=n -1-first. Choose a top-edge column strictly before last. Its offset is column-first. Save the top value, pull left into top, bottom into left, right into bottom, then place the saved top into right. The [layer guide](../../patterns/layer-by-layer-rotation.md) proves why the top representatives partition that ring without revisiting a corner.

### Validate Java storage, not only mathematical shape

Java int[][] is an outer array of row references. A row can be null, have the wrong length or be the same object as another row. For in-place rotation, duplicate row identities make independent logical cells share storage. Ordinary square-index swaps are then unsafe.

The implementation validates every row and every pair of row identities before its first write. Pairwise identity validation uses O(n^2) time and O(1) state. This preserves the same overall bounds as the rotation and avoids pretending that an O(n)-space identity set is free. Invalid input leaves the supplied values unchanged. Read-only copy and equality helpers can accept repeated row references because they never write into those rows.

## Step-by-step working

For [[1,2,3],[4,5,6],[7,8,9]], transpose gives [[1,4,7],[2,5,8],[3,6,9]]. Reversing every transposed row gives [[7,4,1],[8,5,2],[9,6,3]]. The original value 2 moves from (0,1) to (1,2), exactly as the formula predicts.

The layer method reaches the same result through two cycles. First move 1 to 3's position,3 to 9's,9 to 7's and 7 to 1's. Then move 2 to 6's,6 to 8's,8 to 4's and 4 to 2's. The saved temporary value prevents the first assignment from losing information. The center 5 is not part of a moving cycle.

## Brute-force approach

Allocate an output with oldColumns rows and oldRows columns. For each original (r, c), write output[c][oldRows -1-r]. Each source has one destination, and the inverse identifies one source per destination, so every value appears exactly once.

This takes `O(rows*columns+rows+columns)` time when validation and row allocation are counted, and `O(rows*columns+columns)` output storage. For positive nonempty dimensions the usual shorthand is `O(rows*columns)`. It is a clear baseline and an independent oracle for an in-place implementation. It does not satisfy 48's instruction not to allocate another 2D matrix.

A zero-row Java array does not retain an independent column count. Rotating 3-by-0 produces an outer array of length 0, which cannot record an intended width 3. This is a representation limit, not an out-of-bounds exception to hide.

## Optimised approach and why it works

For a validated square, transpose plus row reversal realizes the exact destination in two permutations. The layer method realizes the same permutation through disjoint four-cycles. Both visit O(n^2) cells and use O(1) auxiliary state, including our pairwise alias validation. Neither is asymptotically faster than the other. Both save an entire output matrix compared with the copy baseline.

Actual wall-clock performance depends on layout and hardware. There is no benchmark here proving one loop arrangement faster. An image library that returns a view is solving another ownership problem. Its low-cost view construction does not mean all physical pixel rearrangement can be skipped under an in-place Java contract.

## Java implementation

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

The complete class includes both original in-place methods, a fresh rectangular baseline and a signed-turn fresh square helper. Positive turn counts mean clockwise. floorMod(turns,4) handles negative counts and Integer.MIN_VALUE without negation overflow. A zero-turn copy is still fresh, not the original matrix returned under an unexpected alias.

The in-place methods retain the original outer array and every row object. Their values change. No row-reference swapping is used. External references to an original row see its updated contents. The caller must not mutate or replace rows concurrently while validation and rotation run.

## Detailed dry run

| Method phase | Matrix state | Meaning |
| --- | --- | --- |
| Start |1,2,3 /4,5,6 /7,8,9| Original rows |
| Triangle transpose |1,4,7 /2,5,8 /3,6,9| Row and column exchanged once |
| Reverse row 0 |7,4,1 /2,5,8 /3,6,9| Top output row settled |
| Reverse row 1 |7,4,1 /8,5,2 /3,6,9| Middle output row settled |
| Reverse row 2 |7,4,1 /8,5,2 /9,6,3| Clockwise result |

The slash separates rows in this table, not arithmetic. [The worked trace](../../worked-examples/square-turn-trace.md) follows the alternative layer states and every write, including why last is excluded from the top-edge loop.

## Complexity analysis

For a valid n-by-n matrix, square-row validation is O(n), row-identity validation is O(n^2), and each rotation is O(n^2). Total time is O(n^2) and auxiliary space O(1). The odd center and one-cell square require no value swaps. All-equal values still require validation and the same loops. There is no best-case early exit based on payload equality.

The fresh rectangular baseline has `O(rows*columns+rows+columns)` total time and `O(rows*columns+columns)` output storage. The fresh square turn has O(n^2+n) time and O(n^2+n) output, including rows. The read-only rotation comparison uses O(n^2+n) time and O(1) state, checking at most four positions per cell. When n is positive, these square time bounds simplify to O(n^2). Empty input has constant setup.

## Problem-solving patterns

Choose transpose plus reverse when a coordinate transform splits into two simple reflections and the shape is square. Choose layer cycles when a direct permutation has small disjoint cycles and ownership of a representative is easy to prove. Use fresh coordinate copying when a rectangular result or independent output is allowed. Use virtual coordinate comparisons when only equality under orientation is needed.

Do not use spiral traversal as though it were rotation. A one-step ring shift is not a 90-degree image turn. Do not flatten a rectangle and apply the square formula with one n. Do not use cell-value equality to decide whether two storage locations are identical.

## Edge cases

The local in-place contract allows an empty 0-by-0 square and 1-by-1 squares. It rejects null outer input, null rows, jagged rows, nonsquare rectangles and duplicate row objects before writes. Negative and extreme int payloads are copied or swapped without arithmetic on the payload. Odd centers stay fixed. Duplicate values do not alter index correctness.

Read-only helpers accept independent or aliased valid rows. Returned copy rows are all new. An empty shape loses unseen width metadata as explained above. Very large output allocation can fail for finite-memory reasons. Passing a rectangular but nonsquare array to the signed square-turn helper is rejected even for a zero count.

## Common mistakes

Swapping both triangles undoes the transpose. Reversing row order rather than each row changes direction. Assigning all four cycle locations without saving the first value loses it. Including last in the top representatives rotates a corner twice. Using last-column as n in one formula and size n in another creates an off-by-one error.

Outer clone is not a deep matrix copy. It shares the rows and can make an oracle mutate the input. Checking only matrix[0].length does not validate all rows. Validating shape after some swaps breaks the unchanged-on-rejection contract. A fresh rectangular baseline is not in-place just because each assignment is simple.

## Practice problems

[Matrix-turn contracts](../../problem-sets/matrix-turn-contracts.md) covers current Easy 1886 and Medium 48, verified from official statements and Java signatures. It gives increasing hints, exact implementations, dry runs and ownership costs. No Hard problem is added only to fill a label, and no online accepted submission is claimed.

## Revision notes

Clockwise means source (r, c) goes to (c, n -1-r). Transpose then reverse each row gives that map. Four-cell layers give the same map with one saved value. Validate every row and alias before writing. A copy, an in-place turn and a view have different ownership contracts.

## Interview questions

**Why does transpose plus reverse work?** Pehle (r, c) ka value (c, r) par jata hai. Us row ko reverse karne se column n -1-r ho jata hai. Final coordinate clockwise formula se match karta hai.

**Why start column at row+1 in transpose?** Har off-diagonal pair ko ek hi baar swap karna hai. Dono triangles visit karenge to second swap pehle wale ko undo kar dega.

**Why exclude the last corner in a layer?** Woh corner pehle cycle mein already move ho chuka hai. Top edge ke last ko phir start banaya to same cycle dobara touch hogi.

**Can a rectangular matrix rotate in the same int[][] storage?** Square wala method nahi. Shape change hoti hai aur Java row lengths fixed hain. Fresh output simple hai. Different storage models need a different algorithm and contract.

**Why check repeated row objects?** Do logical rows same int[] ho sakti hain. Ek cell write dusri row ko bhi change karega. Isliye in-place method writes se pehle reject karta hai.

## Related concepts

Read [transpose and reverse](../../patterns/transpose-and-reverse.md), [layer cycles](../../patterns/layer-by-layer-rotation.md), [worked states](../../worked-examples/square-turn-trace.md), [physical turns and views](../../comparisons/physical-turns-and-views.md), [practice](../../problem-sets/matrix-turn-contracts.md), [the chapter](../README.md) and [root progress](../../README.md).
