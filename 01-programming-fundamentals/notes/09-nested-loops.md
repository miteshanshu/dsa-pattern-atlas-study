# Nested Loops

Nested loops often mean that the search space has more than one coordinate. Count the combinations the loops actually visit before looking for a shortcut.

## Why this concept exists

Pair enumeration gives a correct baseline. Brute force makes the search space and validity test explicit. Matrix traversal visits cells rather than index pairs from one sequence. They may all use two loops, but their domains differ.

## Prerequisites

Understand loop bounds, zero-based indexing and safe addition.

## Mapped techniques and recognition

### Pair Enumeration

For unordered pairs of distinct indices, use i from 0 to n - 1 and j from i + 1 to n - 1. This visits each pair once, avoids pairing an element with itself and does not confuse equal values with equal positions. See the [pair enumeration guide](../../patterns/nested-enumeration.md).

### Brute Force

Enumerate every legal candidate and test the condition. This is a useful small-input solution and an oracle for checking faster algorithms. It is not a synonym for careless code. See the [brute force guide](../../patterns/nested-enumeration.md).

### Matrix Traversal

For a rectangular R by C matrix, visit each row and each column. This has R times C cells, not n choose 2 pairs. The implementation validates each row's length before traversing that row. See the [matrix traversal guide](../../patterns/matrix-traversal.md).

## Visual explanation

![Diagram: 09 nested loops](../diagrams/09-nested-loops.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["indices 0, 1, 2; values 2, 2, 2"] --> B["i 0: j 1 and j 2"]
 B --> C["pairs (0,1) and (0,2)"]
 C --> D["i 1: j 2"]
 D --> E["pair (1,2); total count 3"]
 E --> F["No self-pairs and no reversed duplicates"]
```

</details>

[Editable diagram](../diagrams/09-nested-loops.mmd).

## Step-by-step dry run

For `[2, 2, 2]` and target 4, the legal index pairs are (0,1), (0,2) and (1,2), so the count is 3. For matrix `[[1,2],[3,4]]`, row traversal visits 1, 2, 3, 4 and gives total 10.

## Baseline, optimisation and alternatives

The pair baseline needs n(n - 1)/2 tests. For pair existence in sorted input, two pointers can eliminate candidates in O(n) time. For pair counting in unsorted input, a frequency map can count previously seen complements. Those alternatives need different reasoning about duplicates and required output. A matrix sum still needs every cell when no precomputed information is supplied.

## Why it works

Every distinct unordered index pair has a unique smaller index i and larger index j, so the loop bounds are exhaustive and nonduplicating. A long accumulator stores the count; n(n - 1)/2 fits long for Java array lengths. The comparison widens before adding two ints, preventing false matches from int overflow.

## Java implementation

Use `pairCount` and `matrixSum` in [TraversalPatterns.java](../src/main/java/atlas/basics/TraversalPatterns.java). The matrix sum uses checked long addition and rejects ragged rows.

Build and test from the repository root with `mvn -pl 01-programming-fundamentals test`. The classes are independent of the notes; JUnit examples provide executable input and expected output.

## Complexity

Pair enumeration is O(n²) time and O(1) auxiliary space for a count. Matrix traversal is O(RC) time and O(1) auxiliary state. Returning all matching pairs could require quadratic output storage, which would change the space claim.

## Edge cases

Check zero or one element, repeated values, no matches and values whose sum exceeds int range. For matrices, check zero rows, zero columns, a null row and unequal row lengths. The code rejects null input.

## Common mistakes and failure conditions

Starting j at 0 double-counts unordered pairs and includes self-pairs. Using value uniqueness when the output asks for index pairs loses valid duplicates. Calling every nested loop O(n²) ignores unequal dimensions and nonrectangular loop ranges.

## Practice

[Two Sum](../../problem-sets/two-sum.md) develops enumeration into hashing and sorted pointers. [Running Sum of 1d Array](../../problem-sets/running-sum.md) removes repeated prefix enumeration by retaining the previous result.

Each linked problem has increasing hints and a separate original solution explanation. The topic README groups the verified references by difficulty.

## Revision notes

Write the exact candidate domain. Unordered distinct pairs use i < j. Matrix cells use separate row and column dimensions. Equal values can occupy different indices.

## Interview questions

1. Why are three equal values able to create three different pairs?
2. How does listing every pair change the output-space requirement?

## Related concepts

[Arrays & Basic Collections](08-arrays-and-basic-collections.md) | [Basic Simulation](10-basic-simulation.md)

[Parent topic](../README.md) | [Repository root](../../README.md)
