# Spiral practice starts with the output

Current official 54, 59 and 885 are all Medium. I do not invent Easy or Hard labels to fill a table. One reads values, one writes a layout, and one follows a different expanding path.

![Diagram: spiral contracts](diagrams/spiral-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the output contract"] --> B["54: return existing values in bounded spiral order"]
 B --> C["Use the GridWalks boundary reader; keep input unchanged"]
 C --> D["59: return a fresh numbered square"]
 D --> E["Use SpiralLayouts; assign every fresh position once"]
 E --> F["885: return coordinates from an inside start"]
 F --> G["Reject shrinking bounds; use growing legs"]
 G --> H["Keep moving outside; record only inside"]
```

</details>

[Editable source](diagrams/spiral-contracts.mmd).

## 54. Spiral Matrix

[Official problem](https://leetcode.com/problems/spiral-matrix/), currently Medium. Input is a nonempty m-by-n rectangle, dimensions 1..10 and values -100..100. Return values in clockwise order. Java uses `List<Integer> spiralOrder(int[][] matrix)`.

**Hint 1.** Track coordinates, not values. Repeated values cannot identify visits.

**Hint 2.** After consuming top, update the first unvisited row before reading right.

**Hint 3.** Check updated bounds before opposite sides. Trace 1-by-4 and 4-by-1, not only squares.

### Separate solution

Reuse [GridWalks.boundarySpiral](../04-arrays/src/main/java/atlas/arrays/GridWalks.java), then append each result to an `ArrayList<Integer>`. The [instance adapter](../04-arrays/src/main/java/atlas/arrays/spiralread/Solution.java) preserves the official signature and leaves input unchanged. The [pattern proof](../patterns/four-boundary-traversal.md) shows each coordinate appears once.

The first example returns 1,2,3,6,9,8,7,4,5. The rectangular example returns 1,2,3,4,8,12,11,10,9,5,6,7. Time is O(R+N). The boxed list stores O(N), and its primitive temporary array is O(N) additional space. Reusing 54 from an earlier lesson is not itself new source coverage.

## 59. Spiral Matrix II

[Official problem](https://leetcode.com/problems/spiral-matrix-ii/), currently Medium. For 1<=n<=20, return a fresh n-by-n matrix containing 1..n² clockwise. Java uses `int[][] generateMatrix(int n)`.

**Hint 1.** Separate where to write from which value comes next.

**Hint 2.** Top owns top-right. Where must right begin to avoid repeating it?

**Hint 3.** Keep the same bounds but assign next+1, increasing next once per cell.

### Separate solution

[SpiralLayouts.numbered](../04-arrays/src/main/java/atlas/arrays/SpiralLayouts.java) creates fresh rows and fills them through the proven order. The [instance adapter](../04-arrays/src/main/java/atlas/arrays/spiralgenerate/Solution.java) enforces 1..20 and calls numbered(n, n). The helper's broader rectangular contract is not a change to the official problem.

For n=3, result is [[1,2,3],[8,9,4],[7,6,5]]. For n=1, it is [[1]]. Every cell is written once, giving Theta(n²) time and output, with O(1) state beyond output. The same geometric proof covers writes because corner ownership does not depend on data. The [trace](../worked-examples/spiral-placement-trace.md) shows a rectangle.

## 885. Spiral Matrix III

[Official problem](https://leetcode.com/problems/spiral-matrix-iii/), currently Medium. Rows and columns are 1..100. Start inside at (rStart, cStart), face east, and keep walking when outside. Return in-grid coordinates in visit order. Java uses `int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart)`.

**Hint 1.** The start is not an outside corner. Remaining cells need not form one rectangle.

**Hint 2.** Trace movement lengths without clipping at matrix edges. They are 1,1,2,2,3,3.

**Hint 3.** Move every step, record only inside, and rotate after a complete leg.

### Separate solution

This complete production contrast implements growing legs. It deliberately uses the current official domain to keep coordinate arithmetic bounded. The [instance adapter](../04-arrays/src/main/java/atlas/arrays/spiralexpand/Solution.java) delegates with the exact signature.

```java
package atlas.arrays;

/** Contrast for Spiral Matrix III. This is not an outside-in four-boundary walk. */
public final class ExpandingSpiral {
  private ExpandingSpiral() {}

  /** Official practice domain: 1..100 rows/columns and an in-grid start. */
  public static int[][] coordinates(int rows, int columns, int startRow, int startColumn) {
    if (rows < 1 || rows > 100 || columns < 1 || columns > 100) {
      throw new IllegalArgumentException("dimensions must be in 1..100");
    }
    if (startRow < 0 || startRow >= rows || startColumn < 0 || startColumn >= columns) {
      throw new IllegalArgumentException("start must be inside grid");
    }
    int[][] result = new int[rows * columns][2];
    int count = 0;
    int row = startRow;
    int column = startColumn;
    result[count][0] = row;
    result[count++][1] = column;
    int[] dr = {0, 1, 0, -1};
    int[] dc = {1, 0, -1, 0};
    int direction = 0;
    int length = 1;
    while (count < result.length) {
      // East/south share a length. West/north share the next length.
      for (int leg = 0; leg < 2 && count < result.length; leg++) {
        for (int step = 0; step < length && count < result.length; step++) {
          row += dr[direction];
          column += dc[direction];
          // Outside steps still advance position and consume the current leg.
          if (row >= 0 && row < rows && column >= 0 && column < columns) {
            result[count][0] = row;
            result[count++][1] = column;
          }
        }
        direction = (direction + 1) % 4;
      }
      length++;
    }
    return result;
  }
}
```

Successive square rings cover every integer coordinate once, so the finite rectangle is eventually covered. Filtering changes recording, not movement. For 1-by-4 starting (0,0), output is [[0,0],[0,1],[0,2],[0,3]], despite outside steps between later visits. The full 5-by-6 second example is saved for the independent harness rather than shortened into another example.

Time is O(max(rows, cols)²), not always `O(rows * cols)`. Returned coordinates use `O(rows * cols)`, with constant extra state. Thin grids show why movement and output counts differ.

## Verification and revision

Before registration, all six official examples are checked through independently compiled ordinary-instance adapters. This is local verification, not online acceptance or a claim that I personally solved them online. Independent closed-form ranks test bounded perimeter order and expanding-square order. Tests cover every start on small rectangles, random official-size shapes, full-int sequences, thin layouts, overflow rejection and ownership.

Before coding, state the start, direction, whether movement may leave the grid, and whether output contains values, coordinates or a new layout. A change to that sentence can require a new state model.

[Comparison](../comparisons/shrinking-vs-expanding-spirals.md) | [Pattern](../patterns/four-boundary-traversal.md) | [Source note](../04-arrays/notes/27-spiral-matrix.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
