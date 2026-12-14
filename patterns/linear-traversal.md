# Linear traversal, indexed access and updates

## Central idea

Visit the sequence in its required order and retain only the state needed for the result. Choose indexed or value iteration from the operation, not habit.

## Why it works

For the basic one-pass sum, an invariant describes the processed prefix. Processing the next element extends that prefix by one, so every value contributes once. A separate preprocessing pass can supply wider context, but its work and state must be counted separately.

## Recognition clues

Totals, extrema, counts, transformations of every element and output whose index matches the input index.

## Preconditions

Know the collection's access cost and mutation rules. Under the usual random-access DSA model, array indexing is constant-time; arbitrary List indexing is not guaranteed to be.

## Typical problem types

Array sum, checked incremented copies, frequency passes and prefix accumulation.

## Template implementation

```java
  public static long sum(int[] values) {
    Objects.requireNonNull(values, "values");
    long total = 0;
    for (int v : values) total += v;
    return total;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/TraversalPatterns.java). This class provides `TraversalPatterns.sum`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

For 3, -1 and 4, the running totals are 3, 2 and 6.

## Step-by-step dry run

Initialise total to zero. Read index 0, add 3. Read index 1, add -1. Read index 2, add 4. Stop at length.

## Pattern-specific diagram

![Diagram: linear traversal](diagrams/linear-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["total 0, unprocessed [3, -1, 4]"] --> B["consume 3; total 3"]
 B --> C["consume -1; total 2"]
 C --> D["consume 4; total 6"]
 D --> E["processed prefix is whole array"]
```

</details>

[Editable source](diagrams/linear-traversal.mmd).

## Complexity

The sum takes Theta(n) time for nonempty input and constant work for emptiness. It needs O(1) auxiliary state. A transformed returned array adds O(n) output storage. Direction does not change this accounting when each visited position still costs constant work.

## Common variants

Forward or reverse indexed traversal, enhanced for, iterators and constructing fresh output rather than mutating input.

## Common mistakes

Reading index length, assuming a copied reference is new storage, or counting only loop variables while ignoring an allocated result.

## Failure conditions

One scalar aggregate is insufficient if later decisions need discarded history. Indexed traversal can be inefficient on a linked structure.

## Alternative patterns

Store needed history, use a map for associative state, or use a data structure designed for repeated range operations.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/running-sum.md). 

## A separate two-pass pivot context

The source label Linear Scan also appears in the Arrays chapter. Here one total is prepared before scanning candidates. That extra context is not information obtained from the processed left prefix alone. The earlier one-pass sum template remains unchanged.

For [Find Pivot Index](../problem-sets/find-pivot-index.md), before candidate i, left is the sum strictly before i and total covers the entire unchanged input. Subtract left and the current value from total to obtain the strict-right sum. Compare before extending left. The first equality in forward order is the leftmost answer.

```java
  public static int pivotWithTotal(int[] values) {
    Objects.requireNonNull(values, "values");
    long total = 0;
    for (int value : values) total += value;
    long left = 0;
    for (int i = 0; i < values.length; i++) {
      long right = total - left - values[i];
      if (left == right) return i;
      left += values[i];
    }
    return -1;
  }
```

The actual owner is [ArrayTraversalPatterns](../04-arrays/src/main/java/atlas/arrays/ArrayTraversalPatterns.java), not the earlier Fundamentals class. Keep its Objects import and run `mvn -pl 04-arrays -am test` for this context. Null is rejected; empty input returns minus one; all int values are accepted. Long sums are safe under the int-array length/value bound proved in the [source note](../04-arrays/notes/01-array-traversal.md).

On `[2,1,-1]`, total is two. At candidate zero, left is zero and right is two minus zero minus two, also zero. Return zero before adding the current value. On `[1,2,3]`, the candidates fail in order and the method returns minus one. Neither sorting nor an assumed monotonic balance is justified by these positional sums, particularly when negative values are allowed.

Repeatedly summing both sides can take quadratic time. Preparing total and scanning candidates takes Theta(n) for nonempty input and O(1) auxiliary state. It is two passes, including when candidate zero qualifies, not a single-pass claim. A reverse scan that immediately returns its first match answers rightmost instead of leftmost; `[0,0]` exposes that difference. The [direction comparison](../comparisons/forward-vs-reverse-traversal.md) explains the selection and [reverse traversal](reverse-traversal.md) handles a genuinely right-dependent output.

## Related patterns

[Brute force through explicit candidate enumeration](nested-enumeration.md) | [Modular reasoning through helper contracts](method-contracts.md)

[Arrays context](../04-arrays/README.md) | [Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
