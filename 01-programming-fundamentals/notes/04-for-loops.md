# For Loops

A for loop is a useful representation when the work has an explicit traversal or index range. The update rule still needs a reason, not just a familiar loop header.

## Why this concept exists

Linear traversal visits a sequence once. Nested iteration visits combinations of positions. Pattern generation uses coordinates to decide which output belongs at each position. These are related control structures with different work counts.

## Prerequisites

Understand variables, comparisons and array indices. The arrays note below explains ownership and updates.

## Mapped techniques and recognition

### Linear Traversal

Visit each element once when each contributes independently to an aggregate. `TraversalPatterns.sum` keeps one running long total. The invariant is the sum of the processed prefix. See the [linear traversal guide](../../patterns/linear-traversal.md).

### Nested Iteration

Use an outer index for one dimension and an inner index for another only when both dimensions are part of the work. A square n by n output really has n² positions. See the [nested iteration guide](../../patterns/nested-enumeration.md).

### Pattern Generation

Derive a coordinate predicate. For a diagonal star pattern, print a star when row equals column and a dot otherwise. Avoid memorising a different loop trick for each picture. See the [pattern generation guide](../../patterns/coordinate-patterns.md).

## Visual explanation

![Diagram: 04 for loops](../diagrams/04-for-loops.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n = 3: examine each row and column"] --> B["row 0: star at column 0; *.."]
 B --> C["row 1: star at column 1; .*."]
 C --> D["row 2: star at column 2; ..*"]
 D --> E["9 cells and 3 newlines emitted"]
```

</details>

[Editable diagram](../diagrams/04-for-loops.mmd).

## Step-by-step dry run

For n = 3, row 0 tests columns 0, 1 and 2, producing `*..`. Row 1 produces `.*.` and row 2 produces `..*`. A newline terminates each row. The result contains nine visible cells and three newlines.

## Baseline, optimisation and alternatives

A coordinate-driven nested loop is the direct solution because every output cell must be emitted. Trying to avoid all n² cell decisions cannot reduce the size of the required explicit output. For a sparse coordinate-list output, the representation would be different and only the n diagonal positions might be needed.

## Why it works

At each coordinate, the equality predicate matches exactly the diagonal definition. The loop visits each legal row-column pair once and emits its character followed by one newline per row, so no cell is skipped or duplicated.

## Java implementation

Use `sum` and `diagonalPattern` in [TraversalPatterns.java](../src/main/java/atlas/basics/TraversalPatterns.java). The output method caps n at 1000 to keep this educational utility from allocating an uncontrolled square string.

Build and test from the repository root with `mvn -pl 01-programming-fundamentals test`. The classes are independent of the notes; JUnit examples provide executable input and expected output.

## Complexity

Summing n entries is O(n) time and O(1) auxiliary state. An n by n explicit pattern requires O(n²) time and O(n²) returned text. Loop counters are O(1). This is output-sensitive reasoning, not merely counting nested loop keywords.

## Edge cases

A size-zero pattern returns an empty string. Size one is a single star and newline. Negative sizes and sizes beyond the stated utility limit are rejected. Empty arrays sum to zero and null arrays are rejected.

## Common mistakes and failure conditions

Using a less-than-or-equal end condition adds an extra row or column. Printing the newline inside the inner loop makes one character per line. Claiming O(1) space while returning a square string ignores output storage.

## Practice

[Running Sum of 1d Array](../../problem-sets/running-sum.md) practises a linear invariant. [Fizz Buzz](../../problem-sets/fizz-buzz.md) uses a counted traversal with conditional output.

Each linked problem has increasing hints and a separate original solution explanation. The topic README groups the verified references by difficulty.

## Revision notes

Count required output cells before claiming a faster algorithm. A coordinate predicate explains the generated pattern more clearly than memorised rows.

## Interview questions

1. When is quadratic work unavoidable because of output size?
2. How would a coordinate predicate change for the anti-diagonal?

## Related concepts

[Conditional Statements](03-conditional-statements.md) | [While Loops](05-while-loops.md)

[Parent topic](../README.md) | [Repository root](../../README.md)
