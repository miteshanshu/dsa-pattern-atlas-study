# Rectangle sums and target counts

[Arrays](../04-arrays/README.md) | [Main lesson](../04-arrays/notes/30-2d-subarray-problems.md) | [Root](../README.md)

These two current official problems practise different outputs. 304 is Medium and 1074 is Hard. Both statements are free according to current official metadata. There is no forced Easy entry. Full statements, ordinary Java interfaces and all official examples were checked. Local adapter checks are not online acceptance.

![Diagram: rectangle practice contracts](diagrams/rectangle-practice-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["304: inclusive coordinates supplied"] --> B["Convert end boundaries once; four table reads"]
  B --> C["1074: coordinates are not supplied"]
  C --> D["Fix one boundary pair; count band intervals"]
  D --> E["One operation sequence plus three count examples"]
  E --> F["Local ordinary-class checks, not online acceptance"]
```

</details>

Editable [source](diagrams/rectangle-practice-contracts.mmd).

## Medium 304, Range Sum Query 2D Immutable

[Official problem](https://leetcode.com/problems/range-sum-query-2d-immutable/). It supplies a fixed matrix and repeated inclusive rectangle coordinates. The constructor is NumMatrix(int[][] matrix), and the instance query returns int from sumRegion(row 1, col1, row 2, col2). The problem explicitly requires O(1) query time. A scan is a useful baseline, but does not meet that repeated-query requirement.

### Increasing hints

1. Remember a sum from the origin to each boundary instead of recomputing an area.
2. A rectangle is a big origin-prefix with an above strip and a left strip removed.
3. Those two strips share a corner. Add that corner once after both subtractions. Padding represents empty origin prefixes.

### Separate explanation and original adapter

Build the [owned padded table](../patterns/2d-prefix-sum.md) once. Convert inclusive row 2, col2 into exclusive endpoints by adding one. The general helper already accepts half-open bounds. Converting twice would include another row or column. Cell-contribution cancellation proves correctness independently of the query's area.

The official matrix is at most 200x200 and each value's magnitude is at most 10000. Its largest possible region magnitude is 400,000,000, which fits int. The reusable helper returns long; this adapter uses checked narrowing rather than a silent cast. Its general-input overflow behavior goes beyond the official valid domain.

```java
package atlas.arrays.adapters.region;

import atlas.arrays.RectangleSums;

/** LeetCode304 inclusive endpoint interface; the core table uses half-open bounds. */
public class NumMatrix {
  private final RectangleSums sums;

  public NumMatrix(int[][] matrix) {
    sums = new RectangleSums(matrix);
  }

  public int sumRegion(int row1, int col1, int row2, int col2) {
    return Math.toIntExact(sums.sum(row1, col1, Math.addExact(row2, 1), Math.addExact(col2, 1)));
  }
}
```

This adapter uses the repository's full RectangleSums class, not a hidden library. The [main lesson](../04-arrays/notes/30-2d-subarray-problems.md) contains the complete implementation. A separately assembled ordinary NumMatrix class with its helper compiled and passed the official sequence locally.

### Official dry run

The official 5x5 matrix is `[[3,0,1,4,2],[5,6,3,2,1],[1,2,0,1,5],[4,1,0,1,7],[1,0,3,0,5]]`. Its one example constructs NumMatrix and calls sumRegion with (2,1,4,3),(1,1,2,2),(1,2,2,4), returning 8,11,12. The construction output is null in the operation-sequence notation, not a sum result. This is one official example with three queries, not three separate official examples.

For the first query, half-open coordinates are [2,5)x[1,4). Prefix values at the four corners are P[5][4]=38, P[2][4]=24, P[5][1]=14, P[2][1]=8. The result is 38-24-14+8=8. Each query uses four prefix entries and fixed arithmetic, regardless of area. Positive-dimension preprocessing/storage is O(RC); the exact padded bound is O((R+1)(C+1)).

### Checks and mistakes

Test origin-touching and last-cell queries, single rows/columns, signed cells, and repeated queries after source mutation. The core table is detached. Do not mix inclusive endpoints with its half-open formula or claim a scan meets the required O(1) query. Invalid inputs are rejected by the helper, not part of the official statement's promised domain.

## Hard 1074, Number of Submatrices That Sum to Target

[Official problem](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/). Return the count of coordinate-distinct nonempty contiguous rectangles whose sum equals target. Matrix values may be negative. The ordinary instance method is int numSubmatrixSumTarget(int[][] matrix, int target).

### Increasing hints

1. A full prefix table makes one rectangle sum cheap, but how many coordinate quadruples remain?
2. Fix two row boundaries. Add each column between them to obtain one array.
3. Count its target intervals using earlier prefix occurrences. Start with zero occurring once, query before recording, and reset the map for each fixed band.

### Separate explanation and original adapter

The brute-force search has four boundary loops and an area scan, with worst-case O(R^3 C^3) time. Prefix queries improve that to O(R^2 C^2), not linear time. [Compression](../patterns/row-compression.md) instead fixes one boundary pair and uses a frequency map to solve all intervals of that band in expected linear time. The interval-to-rectangle bijection proves no rectangle is omitted or counted under two different fixed pairs.

Choose the shorter dimension for the paired boundaries. With positive s=min(R, C), l=max(R, C), the expected time is `O(s^2*l)` under dispersed fixed-width hashes, and live working storage O(l). A cautious collision-degenerate bound is `O(s^2*l^2)`. Total allocations across bands are larger than one live map. Input is not changed and no transpose is allocated.

```java
package atlas.arrays.adapters.targetrectangles;

import atlas.arrays.TargetRectangles;

/** LeetCode1074 ordinary instance interface. Official constraints fit an int. */
public class Solution {
  public int numSubmatrixSumTarget(int[][] matrix, int target) {
    return Math.toIntExact(TargetRectangles.count(matrix, target));
  }
}
```

The full TargetRectangles implementation is in the [main lesson](../04-arrays/notes/30-2d-subarray-problems.md). The ordinary standalone Solution assembly includes that helper and the shape checker. No online submission or copied editorial is claimed.

Official dimensions are at most 100x100. Even if every rectangle matches, there are at most 5050*5050=25,502,500 rectangles, so checked int conversion succeeds within that domain. The reusable helper's long target and larger count range are separate contracts. A 1x65536 zero matrix exceeds int count and is tested only as a general-helper/narrowing case, outside the official bounds.

### All official examples and dry run

Example 1 uses `[[0,1,0],[1,1,1],[0,1,0]]`, target 0, and returns 4. Its only matching rectangles are the four zero cells. Example 2 uses `[[1,-1],[-1,1]]`, target 0, and returns 5. Its two horizontal, two vertical and one whole-matrix rectangles match. Example 3 uses `[[904]]`, target 0, and returns 0.

For example 2, the bands [1,-1],[0,0],[-1,1] contribute 1,3,1. In the middle band, the two current prefixes are zero. They match one then two earlier zero boundaries. Recording first would add an empty interval at both positions. A set would forget that two earlier boundaries can have the same value. The [worked trace](../worked-examples/rectangle-boundaries-and-bands.md) lists all states.

### Checks, rejected shortcuts and revision

Negative values mean sum-based sliding windows lack monotonicity. The rendered official page has a hint about a largest-sum sliding window; the actual signed target-count statement governs this solution. A maximum-prefix/minimum-prefix solver cannot preserve multiplicity. Do not carry a map between fixed bands. Use long sums before comparing with target, or int wraparound can invent a rectangle.

The tests compare direct BigInteger cell scans against both helpers for exhaustive small matrices and seeded full-int inputs. They also check transposes, shape errors, empty rectangles, large zero counts and ownership. Two ordinary adapter assemblies passed all four official examples, which produce six returned query/count values in total. That is local evidence, not an online acceptance claim. Return to the [selection comparison](../comparisons/rectangle-prefix-vs-compression.md) to explain why the two official tasks need different optimizations.
