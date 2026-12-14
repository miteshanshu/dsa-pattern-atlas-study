# Direct access starts with a known index

## Central idea

If the exact array index is already known, read that cell. There is no need to search through earlier cells to reach it in the random-access array model.

## Why it works

The array stores equal-sized int elements in an indexed sequence. Selecting index i does not require visiting indices 0..i-1. Java also checks that the reference and index are valid.

## Recognition clues

A query gives an array position, a precomputed answer table has a known key-to-index mapping, or a bounded-domain lookup can be prepared once and reused.

## Preconditions

The index must exist. A value is not automatically an index, and a linked list does not provide this array-access cost model. Account for any work used to obtain the index.

## Typical problem types

Array retrieval, dynamic-programming table lookup, fixed-domain frequency arrays and constant-time access inside a larger loop.

## Template implementation

```java
  public static int readAt(int[] values, int index) {
    Objects.requireNonNull(values, "values");
    return values[index];
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/BoundPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

In [40,-8,12], readAt(values,1) returns -8 directly. Asking where -8 appears is a search problem unless another data structure has already stored its position.

## Step-by-step dry run

Check the array reference, check 0<=1<3, then return values[1]. The conceptual operation count does not grow if the same valid index is used in a longer array.

## Pattern-specific diagram

![Diagram: direct access](diagrams/direct-access.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What does the query supply?"] --> B["Known index 1"]
 B --> C["Validate bounds<br/>read values[1] = -8"]
 A --> D["Value -8<br/>index unknown"]
 D --> E["Search or a prepared index<br/>is needed"]
```

</details>

[Editable source](diagrams/direct-access.mmd).

## Complexity

Theta(1) time and O(1) auxiliary storage for one int lookup. Building a table or reading the whole input is not part of that one lookup and must be reported separately.

## Common variants

Flatten a rectangular matrix with a checked row/column mapping. Use a compact lookup table for a genuinely bounded alphabet, not for arbitrary unbounded keys.

## Common mistakes

Calling an entire loop constant because each array access is constant, silently excluding table construction, or using an input value as an unchecked index.

## Failure conditions

This pattern fails when the position is unknown, the access is on a linked structure, or the table cannot fit in memory. HashMap lookup has a different model and guarantee.

## Alternative patterns

Use binary search on sorted values when the index is unknown. Use a hash-based index for repeated arbitrary-key lookups when its space tradeoff fits.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/binary-search.md).

## Related patterns

[Related reasoning guide](mathematical-formulas.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
