# Row Compression

[Arrays](../04-arrays/README.md) | [Main lesson](../04-arrays/notes/30-2d-subarray-problems.md) | [Root](../README.md)

## Central idea

Fix two row boundaries. Add the cells between them in each column. The matrix band is now one array. Every contiguous interval of that array is exactly one rectangle using those fixed rows. This lets a one-dimensional solver replace two column-endpoint loops.

The source calls the technique Row Compression. Pairing columns is its symmetric form. Our implementation pairs whichever dimension is shorter, without allocating a transposed matrix. This improves highly rectangular inputs while preserving the same region semantics.

## Why it works and how to recognise it

Look for a search over all contiguous rectangles where fixing one axis leaves a familiar interval problem. For fixed rows, a rectangle sum equals the sum of the corresponding compressed columns. Each rectangle has one row pair, so iterating row pairs and counting their intervals covers every rectangle exactly once.

The inner solver depends on the task. For exact-target counts, use [prefix frequencies](prefix-sum-frequency-map.md). For maximum sum, use a nonempty Kadane or earlier-minimum-prefix solver. For longest exact-target length, retain earliest boundaries instead of occurrence counts. Compression is the dimension reduction, not a substitute for that selection.

## Preconditions and step-by-step template

The matrix is rectangular, its cells are additive, and the candidate regions use contiguous rows and columns. Negative values are permitted. General subset choices or disconnected shapes do not have this interval correspondence.

1. Select the smaller dimension for boundary pairs.
2. For each starting boundary, allocate a fresh zero band.
3. Move the ending boundary outward. Add only the newly included row or column.
4. Solve the 1D problem for this band from fresh state.
5. Accumulate the number of matches, then move to the next band.

For target counting, the fresh map starts with `0 -> 1`. At a new running prefix p, every earlier occurrence of p-target supplies one starting boundary. Query first, then record p. Equal prefixes at different boundaries are distinct occurrences. A set would discard valid rectangles.

## Template implementation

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

## Arithmetic proof in the template

Band values, prefixes, frequencies and final counts use checked long arithmetic. A mathematical lookup difference p-target outside long range cannot equal a stored long key. In that case the code skips the lookup. For subtraction, overflow requires opposite operand signs and a result sign different from the first operand. Both sign changes are represented by the negative sign bit in `((p^target)&(p^wanted))`. The code uses the wrapped result only to test this, not to find a match.

This avoids a false match such as treating a sum above Integer.MAX_VALUE as a negative int target. It also keeps a valid arbitrary-long target from causing an irrelevant overflow exception during a failed lookup. Actual accumulated values and counts still must fit long. Concurrent source mutation is unsupported; the algorithm itself does not change the matrix.

## Worked example and dry run

![Diagram: row band prefix count](diagrams/row-band-prefix-count.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Matrix rows: 1,-1 / -1,1; target 0"] --> B["Fix top 0, end 0: band 1,-1 gives 1"]
  B --> C["Extend end 1: band 0,0 gives 3"]
  C --> D["Reset top 1: band -1,1 gives 1"]
  D --> E["Total 5; each fixed band gets a fresh map"]
  E --> F["For a tall matrix, pair columns instead"]
```

</details>

Editable [source](diagrams/row-band-prefix-count.mmd). For `[[1,-1],[-1,1]]`, target 0:

Rows [0,1) give band [1,-1]. There is one match, the whole band sums to zero.

Rows [0,2) give band [0,0]. There are three matches, two single positions and their whole interval.

Rows [1,2) give band [-1,1]. There is one match, the whole band sums to zero.

The total is 5. In band [0,0], the initial zero frequency is 1. After the first zero, the query adds 1 and recording changes the frequency to 2. The next query adds 2 and recording changes it to 3. This is why two values can create three nonempty intervals. The [trace](../worked-examples/rectangle-boundaries-and-bands.md) keeps boundary notation explicit.

## Complexity and dimension choice

With s=min(R, C), l=max(R, C), positive dimensions give s(s+1)/2 bands. Each extension updates l values and counts intervals in expected O(l) HashMap work under dispersed hashes. Total expected `O(s^2*l)`, with O(l) live band/map state. A conservative collision-degenerate bound is `O(s^2*l^2)`, not a universal constant-time-map claim. Repeated band/map allocations can increase total allocation before collection; live auxiliary state and resident heap are different quantities.

A 1x65536 zero matrix is practical with one band and has 65536*65537/2 target-zero rectangles, which exceeds int. Pairing its columns instead would enumerate billions of boundary pairs. Our tests include this shape and the adapter's checked narrowing. A wide one-row matrix and a tall one-column matrix both choose the cheaper orientation.

Shape validation takes O(R), including zero-column matrices. Empty dimensions return zero after validation. No transpose is allocated. The matrix must remain unchanged during the call.

## Variants, common mistakes and failures

Do not reset the band after every ending boundary; that loses earlier rows. Reset it when the starting boundary changes. Reset the map for every band, not merely every starting boundary. Do not record the current prefix before querying, or a zero target counts empty spans.

A monotone sliding window is not valid for arbitrary signed sums. Extending [2] with -3 decreases the sum. Maximum-sum and count-target tasks require different summaries; one running minimum cannot retain multiplicity. A rectangular shape check must not inspect only the first row. Transposition symmetry does not permit changing the task's coordinate-specific weights or constraints without checking them.

## Practice and revision

[Hard 1074 Number of Submatrices That Sum to Target](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/) matches this pattern directly. Its signed domain is why the frequency method fits. [Medium 304](https://leetcode.com/problems/range-sum-query-2d-immutable/) instead asks specified queries and is better served by a [2D prefix table](2d-prefix-sum.md). See [hints and adapters](../problem-sets/rectangle-sums-and-target-counts.md) and [selection comparison](../comparisons/rectangle-prefix-vs-compression.md).

The proof to remember is the bijection between one band's intervals and rectangles with the fixed boundaries. Then state what the inner solver remembers and why it is enough. If that state cannot distinguish two valid starts, the count will be wrong.
