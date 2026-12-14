# Replace enumeration only when the task needs an aggregate

## Central idea

A proven formula can compute an aggregate without generating every object contributing to it. I check what must be returned before deciding that enumeration is removable.

## Why it works

Among n indices there are n(n-1) ordered choices of distinct indices. Each unordered pair is counted twice, so the number is n(n-1)/2. This counts pairs without listing them.

## Recognition clues

The answer depends only on a small summary, repeated work follows a known identity, or a loop accumulates a regular arithmetic sequence.

## Preconditions

n is a nonnegative int and the task asks for a count. Cast before multiplication. The int-domain product fits a long, but the same claim would not hold for arbitrary long n.

## Typical problem types

Arithmetic sums, counts of index combinations, parity-based decisions and digit invariants such as the separate Add Digits exercise.

## Template implementation

```java
  public static long pairCountFormula(int n) {
    requireNonnegative(n);
    return (long) n * (n - 1L) / 2;
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/BoundPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For n=5 the formula computes 5*4/2=10. The pair loop reaches the same answer after ten candidate visits. If the caller needs the ten pairs themselves, returning only 10 is insufficient.

## Step-by-step dry run

Validate n>=0. Promote n to long, multiply by n-1L, then divide by 2. One of the consecutive factors is even, so the integer division is exact.

## Pattern-specific diagram

![Diagram: mathematical formulas](diagrams/mathematical-formulas.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n = 5; count only"] --> B["5 ordered starts times 4<br/>partners"]
 B --> C["20 ordered choices"]
 C --> D["divide by two orientations"]
 D --> E["10 unordered pairs; no pair list"]
```

</details>

[Editable source](diagrams/mathematical-formulas.mmd).

## Complexity

Theta(1) time and O(1) workspace in the fixed-width model. The returned number can grow quadratically while the work stays constant. Arbitrary-precision inputs require bit-complexity analysis.

## Common variants

Use n(n+1)/2 for 1..n, not for unordered pairs. If multiplying general long inputs, factor before multiplication or use checked/BigInteger arithmetic with a stated domain.

## Common mistakes

Multiplying ints before casting, using the formula with negative sizes, or presenting a formula as an algorithm that actually emits all combinations.

## Failure conditions

A count formula does not solve listing, filtering by arbitrary values or returning particular witness pairs. The identity must match the exact counting contract.

## Alternative patterns

Enumerate when every output object is required. Use a one-pass reduction when values matter and no small sufficient summary or formula is established.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/add-digits.md).

## Related patterns

[Related reasoning guide](dominant-term-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
