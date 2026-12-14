# Physical turns, copies and views

Before choosing a rotation algorithm, I ask what must change. The same visible grid can come from rewriting cells, returning new arrays or changing only an index view. A method that returns the right values with the wrong ownership can still violate the problem.

![Diagram: physical turns and views](diagrams/physical-turns-and-views.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the required contract"] --> B["Mutate square: constant working space"]
 B --> C["Reject shared row objects"]
 C --> D["Fresh rectangle: new columns by rows"]
 D --> E["Zero outer rows lose width"]
 E --> F["Equality: read four coordinate maps"]
 F --> G["View: check direction and aliasing"]
```

</details>

## Compare the contracts

### Transpose plus reverse

Changes cell values in the same square, with O(1) auxiliary storage. Choose it when the caller requires the original square storage.

### Four-cell layers

Changes cell values in the same square, also with O(1) auxiliary storage. Choose it when small disjoint permutation cycles are easy to explain.

### Fresh coordinate copy

Does not change input. Rectangular shapes are allowed. It allocates the full output and its row headers. Choose it when the rotated result must be independent.

### Coordinate equality

Does not change either square. It needs O(1) auxiliary storage because it only compares values at four possible destinations. Choose it when the result is a decision rather than a matrix.

### Library view

Often shares backing storage instead of copying the payload. Shape rules and metadata costs belong to the library contract. Choose it only when the caller accepts shared data and that view's direction convention.

The O(1) in-place bounds include our O(n^2)-time pairwise row-alias validation. An alternative identity set would add O(n) auxiliary space. The fresh-copy cost includes its output, and the comparison cost includes reading each relevant cell.

## Direction is part of the API

The local methods use positive clockwise turns. NumPy rot90 defaults to counterclockwise for axes (0,1), and its documentation says the result is a rotated view. A hosted old MATLAB reference also uses positive counterclockwise turns. None of those conventions changes the official 48 request for clockwise mutation.

Use a small asymmetric labeled grid before translating between APIs. With [[1,2],[3,4]], clockwise is [[3,1],[4,2]] and counterclockwise is [[2,4],[1,3]]. A symmetric binary grid may not reveal that the wrong convention was used.

## Java references change the safety argument

An outer clone produces a new int[][] but retains its row references. Writing clone[0][0] then changes the original's first row. A real independent copy must allocate or clone each row as well. The fresh rotation allocates every output row, so it never shares a row with the input or another output row.

A logical square with rows 0 and 2 referring to the same int[] is not safe for our physical in-place algorithm. Moving one logical cell changes another at the same time. Both in-place methods reject duplicate row identities before writes. Read-only comparison and fresh output can accept such input because they only read the shared rows.

## Rectangles and zero-area dimensions

For rows r and columns c, a clockwise result has c rows and r columns. Existing Java arrays cannot change their lengths. The square transpose loop cannot simply be reused for rectangles. Other in-place rectangular permutations exist in other storage models, but this lesson does not claim to implement them.

When a 3-by-0 input becomes an output with zero outer rows, plain int[][] cannot remember the intended width 3. Rotating it back cannot reconstruct that shape from row arrays alone. Preserve dimensions separately if such distinctions matter. This prevents an overbroad claim that every rectangular shape always roundtrips after four copies.

## Performance without invented rankings

Both square in-place techniques have quadratic time and constant working state. The count of assignments differs, and memory-access patterns differ, but neither fact proves a wall-clock ranking. The university systems source explicitly studies hardware- and size-sensitive performance in a different C representation. Its speed ratios are not Java benchmarks and are not repeated here.

A view can be cheap to construct because no payload moves. Reading through it or requiring contiguous output is a separate cost. Compare like-for-like ownership before calling one method faster or smaller.

See [the main lesson](../04-arrays/notes/28-matrix-rotation.md), [transpose and reverse](../patterns/transpose-and-reverse.md), [layers](../patterns/layer-by-layer-rotation.md), [the trace](../worked-examples/square-turn-trace.md) and [practice](../problem-sets/matrix-turn-contracts.md).
