# A shrinking rectangle, one edge at a time

Use this 3-by 4 matrix:

```text
1   2   3   4
5   6   7   8
9  10  11  12
```

The requested order is clockwise from the top-left position. Values are copied into fresh output. They are never replaced with visited markers.

## First layer

Start with top 0, bottom 2, left 0 and right 3. The unvisited rectangle contains all twelve positions.

The top edge emits 1,2,3,4. Increment top to 1. The old top-right 4 is now outside the rectangle, so the next edge starts below it.

The right edge emits 8,12. Decrement right to 2. The old bottom-right 12 is excluded from the bottom pass.

A row remains because top 1 is at most bottom 2. The bottom edge emits 11,10,9. Decrement bottom to 1.

A column remains because left 0 is at most right 2. The left edge emits 5. Increment left to 1. The bottom-left 9 was already removed, so it does not repeat.

![Diagram: grid boundary trace](diagrams/grid-boundary-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Bounds 0 2 0 3; output empty"] --> B["Top 1 2 3 4; top 1"]
  B --> C["Right 8 12; right 2"]
  C --> D["Bottom 11 10 9; bottom 1"]
  D --> E["Left 5; left 1"]
  E --> F["Remaining row 1, columns 1..2: 6 7"]
  F --> G["Top 6 7; top 2 exceeds bottom 1"]
  G --> H["Stop; twelve values emitted exactly once"]
```

</details>

[Editable source](diagrams/grid-boundary-trace.mmd).

## Final inner row

The remaining bounds are top 1, bottom 1, left 1 and right 2. Emit 6,7 along the top and increment top to 2. The right loop has no row to visit. Decrementing right to 1 does not create another row.

The bottom guard now fails because top 2 exceeds bottom 1. The left loop also has no row. The outer loop ends. Result:

```text
[1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
```

The direct visited simulation in [GridWalks.java](../04-arrays/src/main/java/atlas/arrays/GridWalks.java) produces the same result by marking each visited coordinate. The boundary version needs no table because the remaining positions stayed rectangular throughout.

## The thin-column trap

Take `[[1],[2],[3],[4]]`. Top emits 1. The right edge emits 2,3,4. Decrementing right changes it from 0 to-1. There is no remaining column.

A bottom loop from right -1 down to left 0 has no iteration. The left-column guard must fail. Without that guard, an unconditional upward pass can repeat cells that the right edge already consumed. On a single row, the corresponding danger is an unconditional bottom pass after the top edge has consumed everything.

A square example with several full layers can hide both bugs. That is why tests include all shapes from 0..35 rows and 0..35 columns, with position-unique values. They also include random duplicate values and extreme ints, since values are not coordinates.

## Independent check

Agreement between two similar boundary loops is weak evidence. The tests instead assign each coordinate a ring number using its minimum distance to an outside edge. Within that ring, a separate perimeter-distance formula orders top, right, bottom and left positions. Sorting the coordinate records by those two keys gives an independent expected sequence.

This oracle is intentionally not the production algorithm. It uses extra storage and sorting, which is fine for small test shapes. Its job is to challenge the boundary state transitions, not replace the implementation.

## Cost and revision

Twelve values require twelve emissions, not four times twelve. Each completed edge removes cells from future passes. For R rows and N cells, validation plus traversal takes O(R+N) time. Output is O(N), auxiliary state beyond it is O(1). On positive rectangular dimensions this is O(R*C).

Explain why 4,12,9 and 5 each have one owner pass. Then repeat the argument for a single cell. This worked example supports Atlas 04.26 only; the separate Spiral Matrix source row 04.27 remains unfinished.

[Main note](../04-arrays/notes/26-matrix-traversal.md) · [Boundary pattern](../patterns/shrinking-grid-boundaries.md) · [Arrays](../04-arrays/README.md) · [Root](../README.md)
