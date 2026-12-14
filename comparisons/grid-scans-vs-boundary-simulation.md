# Grid scans versus boundary simulation

Both methods can read every cell once. Their difference is what tells me which cell comes next. A nested scan follows a fixed row or column order. Boundary simulation follows the edges of a remaining rectangle.

## What stays the same

Both use explicit row and column coordinates. Neither needs sorted values or unique values. Both can leave the source unchanged and return fresh output. Both need a shape contract. Our row scan accepts nonnull ragged rows; our column and boundary methods require a rectangle.

For R rows and N cells, each complete traversal takes O(R+N) time including validation and returns O(N) values. On positive rectangular dimensions, this is O(R*C). Calling the boundary method optimised refers to its state compared with a visited simulation, not an asymptotic time improvement over a row scan.

## Choose by order, not by appearance

Use a row scan when processing each row in sequence matches the question. Use a column scan when the question groups vertical values. Use shrinking boundaries when the required next edge surrounds all remaining unvisited cells. Use a direction-and-visited baseline when you want an explicit simulation or when you are still proving whether compressed state is valid.

![Diagram: grid scans vs boundary simulation](diagrams/grid-scans-vs-boundary-simulation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Need fixed row or column order? Use a nested scan."] --> B["Use actual row lengths, or validate a rectangle for column order."]
  B --> C["Need outside-in edges? Prove the remaining cells form a rectangle."]
  C --> D["If true: four bounds and collapsed-edge guards."]
  D --> E["If false: retain explicit state and prove the actual walk."]
  E --> F["Boundary: O(1) auxiliary. Visited: O(R+N) extra. Both return O(N) values."]
```

</details>

[Editable diagram](diagrams/grid-scans-vs-boundary-simulation.mmd).

## Shared input, different results

For `[[1,2,3],[4,5,6]]`, row order is `[1,2,3,4,5,6]`. Column order is `[1,4,2,5,3,6]`. The clockwise boundary order is `[1,2,3,6,5,4]`. The value multiset agrees, but the sequences do not. A test that only sorts the outputs cannot check the requested order.

The [main note](../04-arrays/notes/26-matrix-traversal.md) embeds the full implementation. [GridWalks.java](../04-arrays/src/main/java/atlas/arrays/GridWalks.java) contains row, column, boundary and visited methods. [Tests](../04-arrays/src/test/java/atlas/arrays/GridWalksTest.java) compare the spiral methods against a coordinate-rank oracle that orders each cell independently by layer and perimeter distance.

## Why not use one generic template?

A row scan does not know when to turn at an outside edge. A boundary walk assumes that the remaining cells have a rectangular shape. A diagonal reduction should not scan every position once the required coordinate equations are known. A transpose writes a new coordinate, which neither read-only order alone performs.

A visited simulation stores which positions have been seen. Shrinking bounds store which rectangle remains. Removing the table is justified only when those two descriptions contain the same information needed by the next move. Obstacles and disconnected cells can break that equivalence.

## Space and representation

A returned N-element array is output, not free storage. Boundary traversal uses constant auxiliary state beyond that output. A visited baseline additionally allocates a boolean array-of-arrays. For nonempty rectangular input it needs O(R+N) storage including row references. Zero-cell traversal exits before that table is allocated.

Java row arrays can be separate objects or even share references. Logical row-major order does not promise a single contiguous allocation. No benchmark or universal faster-order claim is made here.

## Practice and revision

Easy 867 Transpose Matrix practises coordinate mapping. Easy 1572 Matrix Diagonal Sum practises choosing only required coordinates and avoiding a double-counted center. Medium 54 Spiral Matrix practises boundary compression. Read [increasing hints and separate original solutions](../problem-sets/matrix-traversal-contracts.md).

This comparison supports only source 04.26. Later Spiral Matrix, Matrix Rotation and Search in Matrix entries remain independent work. To revise, explain what state each approach retains and show a case where replacing it with a different state loses the required order.

[Nested scans](../patterns/nested-grid-scans.md) · [Boundaries](../patterns/shrinking-grid-boundaries.md) · [Arrays](../04-arrays/README.md) · [Root](../README.md)
