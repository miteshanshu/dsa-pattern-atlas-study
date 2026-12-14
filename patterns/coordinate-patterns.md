# Coordinate predicates for generated output

## Central idea

Describe the output cell at row r and column c with a predicate. Derive the predicate from the shape rather than memorising loops.

## Why it works

The output is correct if each legal coordinate is visited once and the predicate matches the requested symbol there. This separates traversal from the rule defining the shape.

## Recognition clues

Grid drawings, textual patterns, board initialisation and output defined by positions or boundaries.

## Preconditions

State the coordinate range and exact output format, including spaces and line separators. Limit explicit output size if the utility has an allocation bound.

## Typical problem types

Diagonals, borders, checkerboards and coordinate-dependent matrix construction.

## Template implementation

```java
  public static String diagonalPattern(int n) {
    if (n < 0 || n > 1000) throw new IllegalArgumentException("Expected size 0..1000");
    StringBuilder out = new StringBuilder();
    for (int row = 0; row < n; row++) {
      for (int column = 0; column < n; column++) out.append(row == column ? '*' : '.');
      out.append('\n');
    }
    return out.toString();
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/TraversalPatterns.java). This class provides `TraversalPatterns.diagonalPattern`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

The diagonal predicate r == c produces three rows: *.., .*., and ..*.

## Step-by-step dry run

For each row 0 through 2, inspect columns 0 through 2. Emit a star exactly at equality. Append one newline after the row.

## Pattern-specific diagram

![Diagram: coordinate patterns](diagrams/coordinate-patterns.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Row r, column c"] --> B{"r equals c?"}
 B -->|yes| C["Emit star"]
 B -->|no| D["Emit dot"]
 C --> E["After final column, emit newline"]
 D --> E
```

</details>

[Editable source](diagrams/coordinate-patterns.mmd).

## Complexity

An n by n explicit drawing needs O(n²) time and returned characters. Loop state is O(1). A sparse coordinate-list output would have a different bound.

## Common variants

Anti-diagonal r + c == n - 1, border predicates and alternating parity for checkerboards.

## Common mistakes

Hard-coding a few example rows, printing a newline per cell or claiming subquadratic work while emitting every square-grid character.

## Failure conditions

A coordinate predicate alone does not solve a pattern whose cell depends on earlier generated state. Such output may need recurrence or simulation.

## Alternative patterns

Use state simulation when the next symbol depends on previous output rather than position alone.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/fizz-buzz.md). 

## Related patterns

[Matrix traversal with an explicit shape contract](matrix-traversal.md) | [Step-by-step state simulation](state-simulation.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
