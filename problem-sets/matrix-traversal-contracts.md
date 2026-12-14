# Matrix traversal practice, contracts before loops

These problems exercise Atlas 04.26, not every later matrix source row. Official pages and Java signatures were checked on 23 November 2026. The solutions below are original. Ordinary-instance adapters are compiled and checked locally; no online acceptance is claimed.

## Easy 867, Transpose Matrix

[Official problem](https://leetcode.com/problems/transpose-matrix/). The input is a nonempty rectangular matrix. Rows and columns each range from 1 to 1000, with at most 100000 cells in total. Values lie between minus 10^9 and 10^9.

The output swaps the two coordinates. This makes nested loops fit because every source cell has exactly one destination `(column,row)`. A rectangular transpose is not an in-place swap across the diagonal: the output shape may differ.

### Increasing hints

First, draw a 2-by 3 example and label coordinates rather than values. Next, ask which output dimension equals the old row count. Finally, allocate C rows of length R and assign `result[column][row]=matrix[row][column]` for every source position.

### Original solution

The complete [MatrixPractice helper](../04-arrays/src/main/java/atlas/arrays/MatrixPractice.java) is embedded below for both Easy problems. The [ordinary adapter](../04-arrays/src/main/java/atlas/arrays/adapters/transpose/Solution.java) has the verified signature `int[][] transpose(int[][] matrix)` and delegates to it.

The mapping is one-to-one: two different source coordinates cannot map to the same reversed pair. Every output coordinate has the reverse source coordinate. This proves both complete coverage and no overwrite between different cells. New row arrays keep output independent of input.

Official example 1 maps `[[1,2,3],[4,5,6],[7,8,9]]` to `[[1,4,7],[2,5,8],[3,6,9]]`. Example 2 maps `[[1,2,3],[4,5,6]]` to `[[1,4],[2,5],[3,6]]`.

Time is O(R+N) including shape validation, with N=R*C. Returned storage is O(C+N), including output row references. Auxiliary state beyond output is O(1). The general helper also permits empty dimensions, but a zero-row Java result cannot encode a hidden nonzero width. Do not promise a double-transpose shape round trip for a matrix with empty dimensions.

## Easy 1572, Matrix Diagonal Sum

[Official problem](https://leetcode.com/problems/matrix-diagonal-sum/). The matrix is square, dimension 1..100, and every value is 1..100. Count primary and secondary diagonal positions, including their common center only once.

### Increasing hints

First, write the coordinate conditions for both diagonals. Next, use one OR predicate in a full scan so the center cannot be counted twice. Finally, notice that row r only needs columns r and n-1-r. Add the second position only when those columns differ.

### Original solution

A full nested scan is a valid O(n squared) baseline. It checks whether `row==column || row+column==n-1` and adds matching cells once. The helper removes checks of unrelated cells by reading the two required positions directly. Shape validation itself takes O(n), so total time remains O(n), with O(1) auxiliary storage.

`diagonalSum` returns long for general int data. With at most two positions per row, that total fits long for any Java array row count and int values. The [adapter](../04-arrays/src/main/java/atlas/arrays/adapters/diagonalsum/Solution.java) uses the official `int diagonalSum(int[][] mat)` signature and narrows exactly. Official bounds give a much smaller result, at most 20000, so int is safe there. This bound is deliberately conservative.

For the 3-by 3 example, primary positions give 1+5+9 and the secondary adds 3+7. Total 25. The 4-by 4 all-ones example has eight distinct diagonal positions, so total 8. The single cell `[[5]]` contributes 5, not 10.

```java
package atlas.arrays;

/** Matrix practice helpers. Inputs are read only. */
public final class MatrixPractice {
  private MatrixPractice() {}

  /** A fresh rectangular transpose. With no output rows, Java retains no width metadata. */
  public static int[][] transpose(int[][] matrix) {
    int columns = GridWalks.rectangularColumns(matrix);
    int[][] result = new int[columns][matrix.length];
    for (int row = 0; row < matrix.length; row++) {
      for (int column = 0; column < columns; column++) {
        result[column][row] = matrix[row][column];
      }
    }
    return result;
  }

  /** Square input; count the shared center only once. Empty square has sum zero. */
  public static long diagonalSum(int[][] matrix) {
    int columns = GridWalks.rectangularColumns(matrix);
    if (columns != matrix.length) throw new IllegalArgumentException("square matrix required");
    long sum = 0;
    for (int row = 0; row < matrix.length; row++) {
      sum += matrix[row][row];
      int other = matrix.length - 1 - row;
      if (other != row) sum += matrix[row][other];
    }
    return sum;
  }
}
```

## Medium 54, Spiral Matrix

[Official problem](https://leetcode.com/problems/spiral-matrix/). A nonempty rectangular input has 1..10 rows and columns, with values -100..100. Return the clockwise outside-in order.

This is a direct application of boundary simulation in 04.26. It does not mark the later standalone source row 04.27 complete.

### Increasing hints

Start with a direction and visited table if the turning rule is unclear. Next, describe all unvisited positions after removing the outer layer. Finally, keep four inclusive bounds and check whether a row or column still exists before the opposite-edge pass.

![Diagram: matrix traversal contracts](diagrams/matrix-traversal-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Transpose: map each source r,c to c,r"] --> B["Allocate fresh C-by-R output"]
  B --> C["Diagonal sum: choose r=c or r+c=n-1"]
  C --> D["Count the shared center only once"]
  D --> E["Spiral order: remove one outside edge"]
  E --> F["Before opposite edges, check remaining rows and columns"]
```

</details>

[Editable source](diagrams/matrix-traversal-contracts.mmd).

### Original solution

The [boundary pattern](../patterns/shrinking-grid-boundaries.md) embeds the complete method. [GridWalks.java](../04-arrays/src/main/java/atlas/arrays/GridWalks.java) also includes the visited baseline. The [adapter](../04-arrays/src/main/java/atlas/arrays/adapters/spiralwalk/Solution.java) uses `List<Integer> spiralOrder(int[][] matrix)` and returns the emitted values as a list. The list conversion takes O(N) additional work and output storage, and boxing creates Integer references. It does not make the whole method O(1) total space.

The invariant is that outside positions are already emitted and inside positions are not. Each completed edge is excluded before the next edge starts. Guards prevent revisiting a consumed single row or column. Each layer shrinks and the loop terminates when a bound pair crosses.

The first official example `[[1,2,3],[4,5,6],[7,8,9]]` gives `[1,2,3,6,9,8,7,4,5]`. The second `[[1,2,3,4],[5,6,7,8],[9,10,11,12]]` gives `[1,2,3,4,8,12,11,10,9,5,6,7]`. The [worked trace](../worked-examples/grid-boundary-trace.md) shows every bound update for that second example.

The helper takes O(R+N) time, O(N) output and O(1) auxiliary state beyond output. The adapter temporarily holds the int output as well as the returned list, so its additional storage is O(N). For official positive dimensions, time simplifies to O(R*C).

## What the tests need to prove

Check exact order, not only membership. A sorted comparison of output values would miss an incorrect traversal order. Use unique position values to reveal repeats, then random duplicate values to make sure the algorithm does not depend on uniqueness. Check source row references and values before and after. Also test empty dimensions, thin rectangles, odd centers, ragged/null rejection and safe flattened-size overflow rejection in the general helpers.

No Hard problem is forced into this narrow lesson. The next standalone matrix entries keep their own teaching and review gates.

[Main note](../04-arrays/notes/26-matrix-traversal.md) · [Comparison](../comparisons/grid-scans-vs-boundary-simulation.md) · [Arrays](../04-arrays/README.md) · [Root](../README.md)
