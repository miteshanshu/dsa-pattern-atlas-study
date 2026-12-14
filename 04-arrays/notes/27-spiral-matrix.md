# Spiral Matrix

A spiral is an order, not a change to a matrix. From the top-left corner, I take the top edge, the right edge, the bottom edge backwards and the left edge upwards. Then I repeat inside what remains. Reading values and placing values can share this coordinate order without being the same operation.

The source maps this lesson to Four-Boundary Traversal. [Matrix Traversal](26-matrix-traversal.md) introduced boundary simulation among several orders. Here I work through the complete spiral contract, corner ownership, fresh layouts and the failure of the same template on an expanding walk. Later rotation, search and 2D prefix rows remain separate lessons.

## Why four bounds?

After consuming a complete outside side, the unvisited cells are still a rectangle. Its top, bottom, left and right limits describe every remaining position. I can remember those limits instead of storing one visited flag per cell. The improvement is less auxiliary state, not fewer than N cell operations.

That reasoning needs a full rectangle. Holes, arbitrary ragged rows or an expanding interior start break the rectangular-remainder condition. A spiral picture alone is not enough to choose a template. First ask where the walk starts, which direction it takes, whether it can leave the grid and what output contains.

## Prerequisites and contracts

Read [array traversal](01-array-traversal.md), [matrix scans](26-matrix-traversal.md) and [nested grid loops](../../patterns/nested-grid-scans.md). I need row/column indexing, inclusive bounds and a loop invariant. Numeric sorting is unrelated to the order of coordinates.

[SpiralLayouts](../src/main/java/atlas/arrays/SpiralLayouts.java) returns a fresh rectangle. numbered(rows, columns) fills it with 1 through the cell count. fromOrder(values, rows, columns) places a nonnull array in spiral order. Its length must equal the cell count exactly. Dimensions must be nonnegative and their product must fit int. Invalid dimensions, overflow and mismatched lengths are rejected before output allocation. Valid arithmetic does not promise enough heap.

Zero rows give an empty outer array, which cannot retain hidden column metadata. Positive rows with zero columns give distinct empty rows. Output rows share no storage with one another or with values. Repeated values, zero, negatives and int extremes are data, never visited markers. Input values stay unchanged.

## Straightforward approach

[GridWalks.visitedSpiral](../src/main/java/atlas/arrays/GridWalks.java) stores a direction and a boolean seen table. It advances while the next cell is valid and unseen, turning clockwise when that fails. It stops after its final emission rather than moving once more. This baseline takes O(R+N) time and O(R+N) visited state beyond output, including Java row storage and shape validation.

For generation, a direct alternative builds a coordinate list with that walk and places the input values at those coordinates. It is easy to inspect but stores O(N) intermediate coordinates. Four bounds eliminate both the seen table and the coordinate list. Repeatedly rescanning an entire table merely to discover whether traversal finished is unnecessary; an emitted count already gives that answer.

## Four-boundary construction

Start top=0, bottom=rows-1, left=0, right=columns-1. While both pairs are valid, write top left-to-right and increase top. Write right downward from the updated top and decrease right. If a bottom row remains, write it right-to-left and decrease bottom. If a left column remains, write it upward and increase left.

![Diagram: 27 spiral matrix](../diagrams/27-spiral-matrix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Unvisited rectangle: top..bottom, left..right"] --> B["Top: write left to right; top increases"]
 B --> C["Right: write downward; right decreases"]
 C --> D{"Bottom row remains?"}
 D -- yes --> E["Bottom: write right to left; bottom decreases"]
 D -- no --> F{"Left column remains?"}
 E --> F
 F -- yes --> G["Left: write upward; left increases"]
 F -- no --> H{"Both bound pairs valid?"}
 G --> H
 H -- yes --> A
 H -- no --> I["Every position assigned once"]
```

</details>

[Editable source](../diagrams/27-spiral-matrix.mmd).

The two opposite-side checks use updated bounds. On a single remaining row, top already handled every cell. On a single remaining column, right already handled every cell below the first. Without those checks, opposite sides can repeat positions. The [pattern guide](../../patterns/four-boundary-traversal.md) proves coverage, uniqueness and termination.

## Complete runnable Java

The same fill loop accepts either implicit consecutive numbers or explicit input values. next counts assigned cells; it is not a row or column. next+1 is safe for numbering because the checked total is at most Integer.MAX_VALUE, so that is the largest assigned number.

```java
package atlas.arrays;

import java.util.Objects;

/** Fresh clockwise layouts. Every allocated output row is independent. */
public final class SpiralLayouts {
  private SpiralLayouts() {}

  /** Fill a rectangular result with 1..rows*columns in outside-in spiral order. */
  public static int[][] numbered(int rows, int columns) {
    checkedCount(rows, columns);
    int[][] result = new int[rows][columns];
    fill(result, columns, null);
    return result;
  }

  /** Place values in spiral order; input length must exactly match the rectangle. */
  public static int[][] fromOrder(int[] values, int rows, int columns) {
    Objects.requireNonNull(values, "values");
    int count = checkedCount(rows, columns);
    if (values.length != count) throw new IllegalArgumentException("exact cell count required");
    int[][] result = new int[rows][columns];
    fill(result, columns, values);
    return result;
  }

  private static void fill(int[][] result, int columns, int[] values) {
    int top = 0;
    int bottom = result.length - 1;
    int left = 0;
    int right = columns - 1;
    int next = 0;
    while (top <= bottom && left <= right) {
      for (int column = left; column <= right; column++) {
        result[top][column] = values == null ? next + 1 : values[next];
        next++;
      }
      top++;
      for (int row = top; row <= bottom; row++) {
        result[row][right] = values == null ? next + 1 : values[next];
        next++;
      }
      right--;
      // These guards use the updated bounds, after the first two edges.
      if (top <= bottom) {
        for (int column = right; column >= left; column--) {
          result[bottom][column] = values == null ? next + 1 : values[next];
          next++;
        }
        bottom--;
      }
      if (left <= right) {
        for (int row = bottom; row >= top; row--) {
          result[row][left] = values == null ? next + 1 : values[next];
          next++;
        }
        left++;
      }
    }
  }

  static int checkedCount(int rows, int columns) {
    if (rows < 0 || columns < 0)
      throw new IllegalArgumentException("nonnegative dimensions required");
    long count = (long) rows * columns;
    if (count > Integer.MAX_VALUE)
      throw new IllegalArgumentException("cell count exceeds int range");
    return (int) count;
  }
}
```

This whole-file fence is checked against production. The [demo](../src/main/java/atlas/arrays/SpiralLayoutsDemo.java) runs after mvn -pl 04-arrays -am test from the root.

## Dry run

For numbered(3,4), bounds start rows 0..2 and columns 0..3. Top writes 1,2,3,4, then becomes 1. Right writes 5,6, then becomes 2. Bottom writes 7,8,9, then becomes 1. Left writes 10, then becomes 1. The remainder is row 1, columns 1..2. Top writes 11,12. No second copy of that row is allowed.

```text
1   2   3   4
10 11  12   5
9   8   7   6
```

Reading this result clockwise gives 1..12. That inverse check is useful, but a reader and writer could share a bug. Independent coordinate ranks also test the required order. The [worked trace](../../worked-examples/spiral-placement-trace.md) follows a 4-by-5 layout and both thin shapes.

For fromOrder([7,7,-1,0,9,9],2,3), output is [[7,7,-1],[9,9,0]]. The equal sevens still occupy different positions. Every source index is used once; input remains unchanged.

## Complexity

Let R be rows, C be columns and `N = R * C`. Each output position receives one assignment, so cell work is Theta(N). Java must also allocate R row references and row arrays, even when C=0. Overall time and returned storage are O(R+N). For positive dimensions this simplifies to O(N). There is no faster best case for a nonempty result because every returned position must be filled.

Auxiliary state beyond the returned matrix is O(1). Input values are existing input, not newly allocated memory. Recursive peeling adds O(min(R, C)) stack depth on nonempty shapes and gives no time improvement. Java does not promise tail-call removal.

The problem 54 adapter obtains a primitive traversal array and then boxes it into `List<Integer>`. Its temporary array is O(N) extra beyond the returned list. Do not transfer the primitive helper's auxiliary bound to that adapter unchanged.

## When this pattern fails

Problem 885 starts inside, walks east first and continues outside the rectangle. Unvisited cells do not form one shrinking rectangle. [ExpandingSpiral](../src/main/java/atlas/arrays/ExpandingSpiral.java) uses leg lengths 1,1,2,2,3,3 and records only in-grid coordinates while still moving outside. It is a separate state model, not one optional boundary update. See [the comparison](../../comparisons/shrinking-vs-expanding-spirals.md).

## Edge cases and common mistakes

A 1-by-1 result gets one assignment. A 1-by-k result has only its top side. A k-by-1 result has a top cell and a downward side. Odd shapes may end in a row, column or center. Even shapes may end in a complete small ring. The same guards handle all of these without parity branches.

Retiring every bound at the end is a different valid convention if endpoints and guards match it. Mixing that convention with immediate updates duplicates corners. Moving a bound by two to compensate is a warning sign. Name the owner of every corner before editing loops.

Multiply in long before comparing the cell count; casting an already-overflowed int is too late. A fresh outer-array clone does not make rows fresh. A zero or negative marker is unsafe for arbitrary input values. Shape validation and data ownership remain part of the API, even when a judge gives only valid small rectangles.

## Practice

Current [54 Spiral Matrix](https://leetcode.com/problems/spiral-matrix/), [59 Spiral Matrix II](https://leetcode.com/problems/spiral-matrix-ii/) and [885 Spiral Matrix III](https://leetcode.com/problems/spiral-matrix-iii/) are all Medium. There is no forced Easy or Hard label. [Increasing hints and separate solutions](../../problem-sets/spiral-contracts.md) explain which pattern fits. Local examples are not online acceptance.

## Interview questions

**Why are four numbers enough?** Every remaining position lies in one full rectangle. The bounds describe exactly that set, not just a box around holes.

**Why are both checks needed?** Removing top can exhaust rows. Removing right can exhaust columns. Those are independent events after the outer test.

**Does writing need a different geometric proof?** No. The coordinate order is unchanged. The action changes from reading to assigning, so allocation and ownership contracts still differ.

**Why is a round trip not a proof alone?** Both walks might implement the same wrong permutation. Independent arithmetic ranks anchor expected results to coordinates.

**Is reverse output counterclockwise from top-left?** No. Reverse output starts at the last inner coordinate. Counterclockwise from top-left starts down the left edge.

## Revision

Know the start, direction and output before selecting state. Retire each side immediately and use updated guards for collapsed shapes. Count output and Java row storage separately. Keep data and coordinate roles distinct. Test rectangles and thin shapes against an independent oracle. Expanding spirals need a different model.

[Pattern](../../patterns/four-boundary-traversal.md) | [Trace](../../worked-examples/spiral-placement-trace.md) | [Practice](../../problem-sets/spiral-contracts.md) | [Arrays](../README.md) | [Root](../../README.md)
