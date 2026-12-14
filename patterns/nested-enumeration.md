# Brute force through explicit candidate enumeration

## Central idea

Define every legal candidate, generate each once, and test it. A small correct baseline is useful both as a solution and as a test oracle for a faster approach.

## Why it works

For unordered distinct index pairs, every pair has one unique smaller index and one larger index. The bounds i < j therefore cover the candidate space without self-pairs or reversed duplicates.

## Recognition clues

Small constraints, pair conditions, a need to establish a baseline or a faster algorithm that needs independent checking.

## Preconditions

Define whether the answer counts indices, values, ordered pairs or unordered pairs. Those are different search spaces.

## Typical problem types

Pair sums, counting index pairs, exhaustive checks and bounded candidate generation.

## Template implementation

```java
  public static long pairCount(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    long count = 0;
    for (int i = 0; i < values.length; i++)
      for (int j = i + 1; j < values.length; j++)
        if ((long) values[i] + values[j] == target) count++;
    return count;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/TraversalPatterns.java). This class provides `TraversalPatterns.pairCount`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

Three equal values create three index pairs: (0,1), (0,2), and (1,2). The count is 3, not 1.

## Step-by-step dry run

At i = 0, test j = 1 and 2. At i = 1, test j = 2. No inner iteration is needed at i = 2.

## Pattern-specific diagram

![Diagram: nested enumeration](diagrams/nested-enumeration.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Indices 0, 1, 2"] --> B["i 0: test pairs 01 and 02"]
 B --> C["i 1: test pair 12"]
 C --> D["3 candidates; none repeated"]
```

</details>

[Editable source](diagrams/nested-enumeration.mmd).

## Complexity

There are n(n - 1)/2 candidates, giving O(n²) time. Counting uses O(1) auxiliary storage; listing every candidate could need quadratic output space.

## Common variants

Ordered pair loops, combination enumeration, early exit for existence, and a brute-force oracle checked against random faster-method inputs.

## Common mistakes

Starting j at zero for unordered pairs, allowing i = j, using overflowing int sums or deduplicating values when index multiplicity matters.

## Failure conditions

Large n can make the complete candidate space too expensive. Early exit changes best-case time but not the worst-case search space.

## Alternative patterns

Use hashing for complement lookup or sorted two-pointer elimination when their preconditions and output requirements fit.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/two-sum.md). The connection is specific: compare enumeration, complement lookup and sorted elimination rather than assuming they have the same preconditions.

## Related patterns

[Two-pointer elimination on a sorted pair space](two-pointers.md) | [Matrix traversal with an explicit shape contract](matrix-traversal.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
