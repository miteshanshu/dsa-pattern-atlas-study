# Matrix traversal with an explicit shape contract

## Central idea

Treat a matrix cell as a row-column coordinate. Validate the shape that the algorithm assumes before using that assumption for the current row.

## Why it works

Nested row and column traversal reaches every cell of a rectangular matrix once. Shape validation prevents an algorithm for R by C data from accidentally accepting different row lengths with an unclear meaning.

## Recognition clues

Grids, tables, cell aggregates and problems that reference row or column neighbours.

## Preconditions

Decide whether ragged rows are legal. This implementation accepts only rectangular arrays and rejects null rows.

## Typical problem types

Matrix totals, cell transforms and groundwork for grid algorithms.

## Template implementation

```java
  public static long matrixSum(int[][] matrix) {
    Objects.requireNonNull(matrix, "matrix");
    int columns = matrix.length == 0 ? 0 : Objects.requireNonNull(matrix[0], "row").length;
    long total = 0;
    for (int[] row : matrix) {
      if (row == null || row.length != columns)
        throw new IllegalArgumentException("Expected rectangular matrix");
      for (int value : row) total = Math.addExact(total, value);
    }
    return total;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/TraversalPatterns.java). This class provides `TraversalPatterns.matrixSum`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

The row-major values 1, 2, 3 and 4 produce totals 1, 3, 6 and 10.

## Step-by-step dry run

Read the expected column count from the first row when it exists. For each row, validate its length, then consume every value with checked long addition.

## Pattern-specific diagram

![Diagram: matrix traversal](diagrams/matrix-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["row 0: 1 then 2; total 3"] --> B["row 1: 3 then 4; total 10"]
 B --> C["All four cells consumed once"]
```

</details>

[Editable source](diagrams/matrix-traversal.mmd).

## Complexity

O(RC) time for a rectangular R by C matrix and O(1) auxiliary state. Empty dimensions require no cell work. Input and any returned matrix storage must be stated separately.

## Common variants

Column-major traversal, boundary traversal and coordinate transformations. Grid DFS adds visitation state and is not merely the same nested scan.

## Common mistakes

Using row count as the column bound, dereferencing row zero in an empty matrix or silently treating ragged input as rectangular.

## Failure conditions

A single visit per cell is not enough when the task concerns paths or reachability. Those tasks need graph-style state and transition rules.

## Alternative patterns

Use BFS or DFS for connectivity, or prefix precomputation for many repeated rectangle sums.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/richest-customer-wealth.md). 

## Related patterns

[Brute force through explicit candidate enumeration](nested-enumeration.md) | [Coordinate predicates for generated output](coordinate-patterns.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
