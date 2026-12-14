# Two-pointer elimination on a sorted pair space

## Central idea

Keep endpoints of a sorted candidate range. Use an inequality to prove which endpoint cannot participate in a solution, then discard only that endpoint.

## Why it works

If the smallest remaining value plus the largest is too small, every partner for that smallest value is also too small. The symmetric argument eliminates the largest value when the sum is too large.

## Recognition clues

Sorted pair search, a target sum and an existence or pair result whose ordering contract is clear.

## Preconditions

Values must be nondecreasing. Use distinct indices and widen the sum before addition. Preserve original indices separately if sorting input for an index-returning problem.

## Typical problem types

Pair existence in sorted arrays and the inner search of later fixed-element combination problems.

## Template implementation

```java
  public static boolean sortedPairExists(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    int left = 0, right = values.length - 1;
    while (left < right) {
      long total = (long) values[left] + values[right];
      if (total == target) return true;
      if (total < target) left++;
      else right--;
    }
    return false;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/TraversalPatterns.java). This class provides `TraversalPatterns.sortedPairExists`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

1 + 6 is 7, so discard 1. Then 2 + 6 is 8 and a valid pair is found.

## Step-by-step dry run

left = 0, right = 3. Compare widened sum with 8. Increment left once. Equality returns true before either endpoint can be reused as both elements.

## Pattern-specific diagram

![Diagram: two pointers](diagrams/two-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[1,2,4,6], endpoints 1 and 6"] --> B["sum 7 below target 8"]
 B --> C["Eliminate left endpoint 1"]
 C --> D["endpoints 2 and 6; sum 8"]
 D --> E["Return a distinct-index pair"]
```

</details>

[Editable source](diagrams/two-pointers.mmd).

## Complexity

O(n) time because the interval length decreases with every nonterminal iteration. Auxiliary space is O(1) for already-sorted input. Sorting first adds its own cost.

## Common variants

Same-direction read/write pointers are a different invariant, not this same proof. Duplicate handling also changes for counting pairs versus merely finding one.

## Common mistakes

Applying the endpoint rule on unsorted input, pairing an index with itself or returning sorted positions when original indices are required.

## Failure conditions

Without ordering or another monotonic elimination rule, a pointer move can discard a valid answer. Arbitrary two-variable loops are not automatically linear.

## Alternative patterns

Use full enumeration for small n or hashing for expected linear-time complement lookup without sorting.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/two-sum.md). The connection is specific: compare enumeration, complement lookup and sorted elimination rather than assuming they have the same preconditions.

## Related patterns

[Brute force through explicit candidate enumeration](nested-enumeration.md) | [Linear traversal, indexed access and updates](linear-traversal.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
