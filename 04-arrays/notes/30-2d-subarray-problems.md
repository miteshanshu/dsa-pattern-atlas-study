# 2D Subarray Problems

[Arrays](../README.md) | [Repository root](../../README.md)

## Topic introduction

A rectangle in a matrix is determined by two row boundaries and two column boundaries. Adding its cells is simple. Repeating that addition for many rectangles is the expensive part. I first ask whether the problem gives me the rectangles, or asks me to find or count them. Those are different jobs.

The source calls this row **2D Subarray Problems** and maps **2D Prefix Sum** and **Row Compression** to it. Here a 2D subarray means an axis-aligned submatrix with contiguous rows and columns. It does not mean selecting scattered rows or columns. Both named techniques are taught separately in the [prefix guide](../../patterns/2d-prefix-sum.md) and [compression guide](../../patterns/row-compression.md).

## Why this concept exists

A prefix table remembers sums of rectangles anchored at the origin. Four of those sums answer a specified rectangle without visiting its cells again. Compression instead fixes two boundaries and turns the remaining search into a one-dimensional problem. It saves one layer of candidate enumeration when the inner problem has a faster algorithm.

Neither technique makes every matrix problem constant time. A fast sum query still leaves many possible rectangles. A compressed band still needs a solver appropriate to the objective. Counting a target, finding a maximum and finding a longest interval do not use the same inner state.

## Prerequisites and terminology

Read [matrix traversal](26-matrix-traversal.md), [prefix sums](../../patterns/prefix-sum.md), [prefix frequencies](../../patterns/prefix-sum-frequency-map.md) and [complexity](../../02-time-and-space-complexity/README.md). Java integer promotion and map lookups matter because cumulative sums can exceed the cell type.

Let R be rows and C be columns. A half-open rectangle is `[top, bottom) x [left, right)`. Its bottom and right boundaries are excluded. Empty height or width is allowed by our sum-query API, but the counting API counts only nonempty rectangles. The official practice interface uses inclusive endpoints instead, so its adapter converts once at the boundary.

## Visual explanation

The diagram names two separate routes, not a sequence that every problem must run. The numbers refer to the original example below.

![Diagram: 30 2d subarray problems](../diagrams/30-2d-subarray-problems.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Contiguous rectangle in a fixed matrix"] --> B["Many specified sums: padded prefix table"]
  B --> C["Example right block: 6 minus 2 minus 0 plus 0 = 4"]
  C --> D["Count target rectangles: fix a boundary pair"]
  D --> E["Compress that band into one array"]
  E --> F["Count earlier prefix occurrences, then record current"]
  F --> G["The two techniques remove different repeated work"]
```

</details>

Editable [diagram](../diagrams/30-2d-subarray-problems.mmd).

## Brute-force approach

For one rectangle, loop over its cells and add them. This takes `O(height*width)` time and O(1) auxiliary state, excluding input. For Q full-size queries, the upper bound is O(QRC). This is often the right choice for one small query because it avoids storing a whole prefix table.

For a target count, enumerate every nonempty top/bottom and left/right pair. There are `R(R+1)C(C+1)/4` candidates. Scanning every candidate's area costs O(R^3 C^3) in the worst case for positive dimensions. A prefix table reduces each candidate evaluation to O(1), giving O(R^2 C^2) time after preprocessing, but it does not remove the candidate loops. The tests deliberately use direct cell scans with BigInteger as an independent small-input oracle.

## 2D Prefix Sum, step by step

Define `P[r][c]` as the sum in `[0, r) x [0, c)`. Allocate an extra zero row and zero column. The familiar recurrence adds the cell, the prefix above and the prefix left, then subtracts their shared overlap. Our equivalent build keeps a running sum of the current row and adds the complete prefix above it. This avoids adding the overlap twice in the first place.

For `[top, bottom) x [left, right)`, begin with P[bottom][right]. Remove everything above top and everything left of left. Their top-left overlap was removed twice, so add it once. The mathematical identity is `P[bottom][right]-P[top][right]-P[bottom][left]+P[top][left]`. Our code groups this as the difference between two vertical strips. The grouping matters for checked overflow, even though the mathematical identity is the same.

Correctness follows by cell contributions. A desired cell appears once. A cell above or left but not both is canceled. A cell in both excluded regions has coefficient `1-1-1+1=0`. The padded zeros make the same argument work for a rectangle touching either origin edge. Construction is correct row by row because the earlier-row prefix and the current row total cover disjoint regions.

## Row Compression, step by step

Fix top and bottom rows. For each column, add all cells between those rows into one band value. Every contiguous interval of that band corresponds to exactly one rectangle with these fixed row boundaries, and their sums are equal. This is a bijection, not an approximation.

Start a fresh zero band for each top. As bottom moves down, add just the newly included row. Then solve the one-dimensional target-count problem with a fresh prefix-frequency map. Seed zero with frequency one. At each value, update the running prefix, add the number of earlier prefixes equal to `prefix-target`, then record the current prefix. Querying before recording prevents an empty span from being counted when target is zero.

Repeat for every boundary pair. Each nonempty rectangle has exactly one fixed row pair and one interval, so it is counted once. Our implementation pairs columns instead when C is smaller than R. The same proof applies with axes exchanged. The source's Row Compression name stays in the guide; the implementation chooses the cheaper symmetric orientation without allocating a transpose.

## Java implementation and ownership

`RectangleSums` is a detached table. Later changes to matrix cells or row references do not change it. Null outer arrays or null rows throw NullPointerException. Ragged rows throw IllegalArgumentException. Empty outer arrays and rectangular zero-column arrays are supported. All rows are checked even when the first is empty. Valid empty queries return zero. Negative, reversed or out-of-shape endpoints throw IndexOutOfBoundsException.

Sums and counts use long, not int. Checked operations throw ArithmeticException rather than silently wrapping their intermediate results. This is not arbitrary precision. A mathematically fitting final answer can still throw if the particular intermediate strip calculation overflows. Padding and available memory also limit construction. The caller must not change a matrix during construction or counting.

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

`TargetRectangles.count` does not change the input. Its target is any long. If `prefix-target` is mathematically outside long range, it cannot equal any stored long prefix, so that lookup contributes zero. The wrapped subtraction is used only to detect this condition, never as a matching key.

For subtraction x-y, overflow requires opposite signs for x and y, and a result sign different from x. XOR marks sign differences. AND requires both differences, and `<0` tests the sign bit. This explains `((x^y)&(x^result))<0`. Other sums and counts use checked arithmetic normally. The [worked trace](../../worked-examples/rectangle-boundaries-and-bands.md) separates these cases.

```java
package atlas.arrays;

import java.util.HashMap;
import java.util.Map;

/** Counts nonempty contiguous rectangular regions without changing the matrix. */
public final class TargetRectangles {
  private TargetRectangles() {}

  public static long count(int[][] matrix, long target) {
    int columns = RectangleSums.columnsOf(matrix);
    int rows = matrix.length;
    if (rows == 0 || columns == 0) return 0;
    boolean pairRows = rows <= columns;
    int shortSide = Math.min(rows, columns);
    int longSide = Math.max(rows, columns);
    long answer = 0;
    for (int start = 0; start < shortSide; start++) {
      long[] band = new long[longSide];
      for (int end = start; end < shortSide; end++) {
        for (int position = 0; position < longSide; position++) {
          int value = pairRows ? matrix[end][position] : matrix[position][end];
          band[position] = Math.addExact(band[position], value);
        }
        answer = Math.addExact(answer, countBand(band, target));
      }
    }
    return answer;
  }

  private static long countBand(long[] band, long target) {
    Map<Long, Long> frequency = new HashMap<>();
    frequency.put(0L, 1L);
    long prefix = 0;
    long matches = 0;
    for (long value : band) {
      prefix = Math.addExact(prefix, value);
      // An out-of-long-range mathematical difference cannot be a stored key.
      long wanted = prefix - target;
      boolean subtractionOverflow = ((prefix ^ target) & (prefix ^ wanted)) < 0;
      if (!subtractionOverflow) {
        matches = Math.addExact(matches, frequency.getOrDefault(wanted, 0L));
      }
      // Query first, then record. Otherwise target zero counts an empty span.
      frequency.put(prefix, Math.addExact(frequency.getOrDefault(prefix, 0L), 1L));
    }
    return matches;
  }
}
```

## Detailed dry run

Use `[[2,-1,3],[0,4,-2]]`. The padded prefix rows are `[0,0,0,0]`, `[0,2,1,4]` and `[0,2,5,6]`. The right block `[0,2) x [1,3)` is `6-0-2+0=4`, matching `-1+3+4-2`.

For target zero in `[[1,-1],[-1,1]]`, top 0/bottom 0 compresses to `[1,-1]` and gives one match. Adding row 1 makes `[0,0]` and gives three matches, because its zero-prefix occurrences before successive values are one and two. Starting fresh at top 1 gives `[-1,1]` and one more. Total is five. A set would lose multiplicity. Keeping the old map between bands would invent rectangles whose boundaries belong to different bands.

The [trace](../../worked-examples/rectangle-boundaries-and-bands.md) lists every map state. Run the demo after compiling from the repository root with `java -cp 04-arrays/target/classes atlas.arrays.RectanglePatternsDemo`.

```java
package atlas.arrays;

public final class RectanglePatternsDemo {
  private RectanglePatternsDemo() {}

  public static void main(String[] args) {
    int[][] matrix = {{2, -1, 3}, {0, 4, -2}};
    RectangleSums sums = new RectangleSums(matrix);
    System.out.println("whole=" + sums.sum(0, 0, 2, 3));
    System.out.println("right block=" + sums.sum(0, 1, 2, 3));
    System.out.println("empty=" + sums.sum(1, 2, 1, 3));
    matrix[0][0] = 99;
    System.out.println("detached=" + sums.sum(0, 0, 1, 1));
    System.out.println(
        "zero rectangles=" + TargetRectangles.count(new int[][] {{1, -1}, {-1, 1}}, 0));
    System.out.println("wide zeros=" + TargetRectangles.count(new int[][] {{0, 0, 0}}, 0));
    System.out.println("tall zeros=" + TargetRectangles.count(new int[][] {{0}, {0}, {0}}, 0));
  }
}
```

Actual output from the checked code follows.

```text
whole=6
right block=4
empty=0
detached=2
zero rectangles=5
wide zeros=6
tall zeros=6
```

## Complexity and its causes

For positive dimensions, prefix construction is O(RC), each query O(1), and owned storage O(RC). More precisely, validation is O(R), and the padded allocation has `(R+1)(C+1)` entries. Use O((R+1)(C+1)) construction time and storage when empty dimensions matter. A matrix with many zero-width rows is not a constant-size Java object.

Let s=min(R, C), l=max(R, C), both positive. Compression has s(s+1)/2 bands, each using O(l) updates and expected O(l) map work under dispersed fixed-width long hashes. Total expected time is `O(s^2*l)`, plus shape validation. This is not an unconditional HashMap worst-case promise. A cautious collision-degenerate upper bound is `O(s^2*l^2)`. One band and its map use O(l) live auxiliary storage; repeated allocations across bands are not a promise of an O(l) peak resident heap before garbage collection. No O(RC) transpose is stored.

Empty shapes return after O(R) validation in the count helper. Checked arithmetic and allocation can fail before an answer is returned. Bounds describe successful execution, not a guarantee that every theoretically large matrix can be allocated.

## Pattern recognition and alternatives

Choose the prefix table for many specified sums over unchanged data. Choose compressed bands for a search over all rectangles when the one-dimensional inner problem can avoid enumerating both endpoints. A single query can favor scanning. Frequent updates need a different data structure or rebuilding. Noncontiguous choices are not rectangles. [The comparison](../../comparisons/rectangle-prefix-vs-compression.md) makes these choices explicit.

Signed values are fine for both taught techniques. They do not justify a sum-based sliding window. With `[2,-3,2]`, extending a window can decrease its sum. A maximum-sum band would use a nonempty Kadane or minimum-earlier-prefix solver instead of a frequency map. Counting all target rectangles must preserve occurrences, not only the minimum prefix.

## Edge cases and common mistakes

Check empty outer input, zero-width rows, one cell, one row, one column, negatives, repeated zero prefixes, large cell values and result counts above int range. Aliased row references are acceptable because these algorithms read input without changing it. Mutable input during a call is not supported.

Do not mix inclusive and half-open bounds, omit the overlap correction, carry a band across a new starting boundary, or share a frequency map between bands. A count of zero-sum rectangles in an all-zero 2x2 matrix is nine, not one. The table is static, not a live view. A long cell total does not imply every arithmetic intermediate or total rectangle count fits long.

## Practice problems

There is no forced Easy label here. [Medium 304 Range Sum Query 2D Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable/) practises padded prefix queries. [Hard 1074 Number of Submatrices That Sum to Target](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/) practises compressed bands and prefix multiplicity. See [increasing hints and separate original solutions](../../problem-sets/rectangle-sums-and-target-counts.md). Current statements, interfaces, free status and all official examples were checked. Local tests and ordinary adapter assemblies are not online acceptance.

## Revision notes

Derive four-corner signs from cell contributions. Distinguish one cheap rectangle query from a cheap search over all rectangles. Fix a boundary pair, preserve contiguity in the other dimension, and use the correct 1D solver. Reset the map per band. Query before recording. Pair the shorter dimension when both orientations have the same semantics.

## Interview questions

**Why add the overlap?** It was removed by both excluded strips. Adding it once leaves unwanted cells with coefficient zero.

**Does a prefix table alone count target rectangles in O(RC)?** No. It evaluates one rectangle quickly but leaves O(R^2C^2) candidates.

**Why can the axes be exchanged?** Transposition maps every contiguous rectangle bijectively to one with the same sum. The implementation reads exchanged coordinates without building a copy.

**Why not use one map for the whole matrix?** A prefix key only has meaning within one fixed band. Combining bands mixes incompatible boundary choices.

**Why can a subtraction overflow mean no matches rather than an exception?** Every stored key is a long. A mathematical difference outside that range cannot be one. Other intermediate arithmetic remains checked.

## Related concepts and checks

Return to [prefix sums](../../patterns/prefix-sum.md), [prefix frequency counting](../../patterns/prefix-sum-frequency-map.md), [matrix traversal](26-matrix-traversal.md) and [matrix search](29-search-in-matrix.md). The scoped source ledger distinguishes primary contracts from secondary simplifications. Tests use independent direct-cell BigInteger oracles, exhaustive small matrices, seeded full-int matrices, both orientations and explicit API contracts. Later source rows stay separate.
