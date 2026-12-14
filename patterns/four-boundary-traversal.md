# Four-boundary traversal

The clue is that every completed side leaves another rectangle. I can keep four inclusive limits instead of a separate visited flag per cell. This is the mapped technique for source 04.27 Spiral Matrix. The earlier [Boundary Simulation](shrinking-grid-boundaries.md) remains its shared foundation, not a document to rename or replace.

## Recognition and preconditions

Look for a full rectangle, an outside corner start and straight complete sides in a fixed order. Typical tasks read values, generate numbered layouts or place a supplied sequence around nested rings. What happens at a coordinate can change without changing the coordinate order.

The Java writer requires nonnegative dimensions, an int-sized cell count and enough heap. A supplied sequence must contain exactly N values. The reader validates rectangular nonnull rows. Arbitrary ragged rows, holes and an expanding interior start break this pattern's rectangular remainder.

## Corner ownership

![Diagram: four boundary traversal](diagrams/four-boundary-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Corner ownership for a complete ring"] --> B["Top owns both upper corners"]
 B --> C["Right starts below top-right; owns bottom-right"]
 C --> D["Bottom starts left of bottom-right; owns bottom-left"]
 D --> E["Left starts above bottom-left; stops below top-left"]
 E --> F["Each side retires its bound immediately"]
 F --> G["Updated guards skip a vanished opposite side"]
```

</details>

[Editable source](diagrams/four-boundary-traversal.mmd).

Top owns both upper corners. Right starts below top-right and owns bottom-right. Bottom starts left of bottom-right and owns bottom-left. Left starts above bottom-left and stops below top-left. Retire each side before beginning the next one. On a collapsed shape, the updated guard suppresses a side that no longer exists.

## Implementation and internal roles

The complete [SpiralLayouts.java](../04-arrays/src/main/java/atlas/arrays/SpiralLayouts.java) template is embedded in the [source note](../04-arrays/notes/27-spiral-matrix.md). Public numbered and fromOrder validate contracts, then call one private fill loop. Bounds choose coordinates; next chooses which input or consecutive value goes there. No stored value controls movement.

The [existing GridWalks reader](../04-arrays/src/main/java/atlas/arrays/GridWalks.java) is reused rather than copied under a new name. A write operation still needs its own fresh-output contract. Geometry alone does not tell a caller whether an input gets changed.

The validated public methods allocate the result first. This private template then assigns every coordinate. A null values argument is an internal mode for consecutive numbering, not permission for callers to pass null to fromOrder. The complete class remains linked above.

## Template implementation

```java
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
```

## Correctness

At each outer-loop entry, every position outside the inclusive rectangle has been handled once, and none inside has been handled. Top handles a complete unvisited row and retires it. Right handles a complete side using updated top, so it cannot repeat top-right. Its decrement retires that side.

If top<=bottom, a bottom side remains. Updated right excludes bottom-right. After bottom decreases, a valid left side excludes both left corners. Each completed side therefore preserves the invariant for a smaller rectangle. If the remainder collapses, the guards or empty loops skip nonexistent sides instead of repeating cells.

Every entered iteration increases top and handles at least one position. Bounds never expand, so the algorithm terminates. When either pair crosses, the rectangle is empty. By the invariant, all original positions were handled exactly once. Numbering assigns exactly 1..N; fromOrder assigns input index i at the ith coordinate in that order.

Why is no second explicit guard needed before right? If top just crossed bottom, its row loop is empty. The right index was valid at layer entry and is never accessed when no row remains. Do not move updates without repeating this argument.

## Thin-column dry run

For 4-by-1, bounds start top=0, bottom=3, left=0, right=0. Top writes 1 at (0,0), then becomes 1. Right writes 2,3,4 at rows 1,2,3 and becomes -1. Bottom has no column because right<left. The left guard fails. The next outer test fails. No upward revisit is allowed.

For 1-by-4, top writes all four cells and becomes 1. Right has no row, bottom is skipped and left has no row. The same invariant handles the center of a 3-by-3 shape. No special marker or parity branch is needed. The [full trace](../worked-examples/spiral-placement-trace.md) shows a complete ring and a smaller rectangular remainder.

## Costs and variants

For positive shapes, edge lengths sum to N, not N times the number of layers. Every coordinate belongs to exactly one side in one layer. Time is O(N), with O(1) auxiliary state beyond output. Public Java allocation and zero-column shapes require O(R+N) time and returned storage.

Recursive peeling has O(min(R, C)) stack. Reversing output gives inside-out reverse order, not counterclockwise from top-left. A counterclockwise variant needs different corner ownership and tests. An explicit coordinate-list helper stores O(N) intermediate coordinates. Those variants are discussed, not silently claimed as implemented.

## Failures and alternatives

A direction-plus-seen baseline makes next-cell reasoning explicit while deriving the order. Four bounds remove that state only when completed cells are complete outside sides. Arbitrary obstacles may need a different traversal specification. An expanding walk uses position, direction and growing leg lengths and continues outside the grid. Read [the comparison](../comparisons/shrinking-vs-expanding-spirals.md) before trying to patch a shrink loop.

For current Medium problems 54 and 59, shrinking bounds fit. Current Medium 885 is the case that should make me reject this pattern. [Practice](../problem-sets/spiral-contracts.md) has increasing hints and original solutions. Neither a reused practice link nor this pattern guide alone completes another source row.

[Source note](../04-arrays/notes/27-spiral-matrix.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
