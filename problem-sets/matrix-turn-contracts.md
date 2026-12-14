# Practice matrix-turn contracts

The first problem asks for a decision under any quarter-turn orientation. The second requires an exact clockwise in-place mutation. Both are verified from current free official statements and ordinary Java signatures on 23 November 2026. These are original local implementations, not online accepted submissions.

![Diagram: matrix turn contracts](diagrams/matrix-turn-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First read the contract"] --> B["48 requires mutation"]
 B --> C["Clockwise, same square, no new matrix"]
 C --> D["Choose reflections or four-cell layers"]
 D --> E["1886 requires a decision"]
 E --> F["Compare four orientation maps"]
 F --> G["Check output and ownership"]
```

</details>

## Easy 1886. Determine Whether Matrix Can Be Obtained By Rotation

[Official problem](https://leetcode.com/problems/determine-whether-matrix-can-be-obtained-by-rotation/). Inputs are two n-by-n binary matrices with n from 1 through 10. Return true if any number of 90-degree turns can make them equal. Zero turns count. There are only four distinct orientations, regardless of the number of requested turns.

### Hints

1. A baseline can make a deep copy, compare it and physically rotate it up to three more times. Why is an outer clone insufficient?
2. If only a boolean answer is needed, must any matrix be changed?
3. Track one source coordinate under 0,1,2 and 3 clockwise turns. Maintain a separate match flag for each orientation.

### Explanation and Java

For source value at (r, c), compare against target (r, c), target (c, n -1-r), target (n -1-r, n -1-c) and target (n -1-c, r). A flag remains true only while every cell seen agrees under its orientation. Return the OR of the four flags.

```java
package atlas.arrays;

/** Read-only equality under 0, 90, 180 or 270 degree square turns. */
public final class RotationalEquality {
  private RotationalEquality() {}

  /** All int payloads accepted. Different valid square dimensions cannot match. */
  public static boolean matches(int[][] matrix, int[][] target) {
    int n = MatrixTurns.squareSize(matrix);
    int other = MatrixTurns.squareSize(target);
    if (n != other) return false;
    boolean zero = true, one = true, two = true, three = true;
    for (int row = 0; row < n; row++) {
      for (int column = 0; column < n; column++) {
        int value = matrix[row][column];
        zero &= value == target[row][column];
        one &= value == target[column][n - 1 - row];
        two &= value == target[n - 1 - row][n - 1 - column];
        three &= value == target[n - 1 - column][row];
      }
    }
    return zero || one || two || three;
  }
}
```

The [ordinary-instance adapter](../04-arrays/src/main/java/atlas/arrays/rotationmatch/Solution.java) exposes `boolean findRotation(int[][] mat,int[][] target)`. The helper uses MatrixTurns.squareSize for complete row validation. For a standalone judge submission, include these helpers without their package declarations and make only the required Solution class public. The adapter alone is not self-contained. A separate standalone compilation harness passed all three official examples for this assembly.

**Why it is correct.** Every possible sequence of quarter turns has a count modulo 4. Each flag tests exactly one corresponding coordinate bijection. A flag is true at the end exactly when all values agree for that orientation. Therefore the OR is true exactly when an allowed rotation matches. Counts or sums alone are insufficient because many unrelated arrangements share them.

The first official 2-by-2 example [[0,1],[1,0]] matches [[1,0],[0,1]] after one turn. The second [[0,1],[1,1]] cannot match [[1,0],[0,1]], since even their number of ones differs. The third moves the full bottom row of ones to the top after two turns, with the middle 1 unchanged. Zero-turn and same-multiset false cases are included locally so the tests do not rely only on the official examples.

The helper accepts all int payloads locally, not only binary values. It does not mutate either input. Valid squares of different sizes return false. Null or malformed shapes are rejected even if a dimension mismatch could otherwise return false. Aliased input rows are allowed because only reading occurs. Empty squares match locally, outside the official nonempty constraints.

Time is O(n^2+n), simplifying to O(n^2) for positive n, with at most four comparisons per cell and O(1) auxiliary state. The deep-copy rotation baseline uses O(n^2+n) extra storage. Avoid adding that memory to the optimized method through a convenience clone.

## Medium 48. Rotate Image

[Official problem](https://leetcode.com/problems/rotate-image/). Rotate an n-by-n matrix 90 degrees clockwise in place. n is 1..20 and payload values are -1000..1000. The statement explicitly forbids allocating another 2D matrix and rotating into it. The signature is ordinary instance `void rotate(int[][] matrix)`.

### Hints

1. First derive where source (r, c) must finish. A fresh copy is a useful baseline but not a valid final implementation for this contract.
2. What does transpose do to (r, c), and what does reversing that transposed row do next?
3. Alternatively, follow one top-edge position through four destinations. Save its old value before overwriting it, and choose one representative per cycle.

### Explanation and implementation

Use either [transpose plus row reversal](../patterns/transpose-and-reverse.md) or [four-cell layers](../patterns/layer-by-layer-rotation.md). Both complete original implementations are embedded in the guides and main lesson. The repository adapter selects transpose plus reversal:

```java
package atlas.arrays.rotatesquare;

import atlas.arrays.MatrixTurns;

/** Ordinary official 48 instance signature. Standalone submission needs its helper. */
public class Solution {
  public void rotate(int[][] matrix) {
    MatrixTurns.transposeReverseClockwise(matrix);
  }
}
```

The adapter delegates to MatrixTurns. A standalone judge assembly must include its helper without packages and with only Solution public. The independent standalone compilation harness verified that exact assembly and both official examples. There is no online-acceptance claim.

The compositional proof follows (r, c) to (c, r) to (c, n -1-r). The cycle proof settles disjoint top/right/bottom/left groups with one temporary value. Both leave the original outer and row objects in place. Both validate every row and repeated row identities before changing values. This local safety rule is stricter than the mathematical shape promised by the official problem.

The first official 3-by-3 result is [[7,4,1],[8,5,2],[9,6,3]]. The second 4-by-4 result is [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]. See [the complete write trace](../worked-examples/square-turn-trace.md) rather than skipping from input to output without accounting for overwritten cells.

Total time is O(n^2), including pairwise row-identity validation. Working space is O(1). Payload values are only moved, so local MIN_VALUE and MAX_VALUE tests are also safe. Rectangles, jagged/null rows and shared row objects are rejected before mutation. 1-by-1 and empty local squares require no swaps.

## Tests and scope

The first clean whole-Atlas build passed 815 JUnit methods in 66 suites, including 545 Arrays tests and 11 new methods, with zero failures, errors or skips. The new tests include exhaustive binary squares through size 3, 1200 seeded full-int squares, 256 pairs of binary 2-by-2 matrices, 600 random equality inputs across all four orientations, 441 rectangular-shape cases, row ownership, odd centers, signed counts and unchanged invalid inputs. The standalone judge harness also passed all five official examples. A second clean whole-repository build passed the same counts with zero failures, errors or skips.

Four-turn restoration alone does not prove rotation: a no-op also restores after four calls. A single-turn independent destination-first oracle detects that mistake. Symmetric inputs alone are also weak direction tests. Labeled asymmetric squares and exact expected outputs are retained.

No Hard item is forced into this narrow scope. Search in Matrix and 2D Subarray Problems remain separate unfinished source rows. Read [the main lesson](../04-arrays/notes/28-matrix-rotation.md), [both technique guides](../patterns/transpose-and-reverse.md), [layer cycles](../patterns/layer-by-layer-rotation.md), [ownership comparison](../comparisons/physical-turns-and-views.md), [the chapter](../04-arrays/README.md) and [root](../README.md).
