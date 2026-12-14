# Numeric conversion before calculation

## Central idea

Choose a representation that preserves every value the operation needs. Convert an operand before arithmetic if the original width is too small.

## Why it works

Java selects the arithmetic width from the operands, not from the variable receiving the result. Widening one int operand to long makes the product a long calculation. Widening an already-computed int result cannot restore discarded bits.

## Recognition clues

Counts, products, accumulated sums, dimensions or constraints near an integer limit.

## Preconditions

The destination representation must actually contain the required range. Converting to floating-point can lose integer precision. Narrowing needs a separate range check.

## Typical problem types

Pair counts, coordinate products, prefix totals and mixed-width arithmetic.

## Template implementation

```java
  public static long widenedProduct(int a, int b) {
    return (long) a * b;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/NumericPatterns.java). This class provides `NumericPatterns.widenedProduct`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

With sides 50000 and 50000, the exact product is 2500000000. That exceeds int but fits long.

## Step-by-step dry run

Read two int values. Convert the first to long. Promote the second for the multiplication. Store the exact long result.

## Pattern-specific diagram

![Diagram: numeric conversion](diagrams/numeric-conversion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["50000 stored as int"] --> B["Convert operand to long"]
 B --> C["Multiply by 50000 as long arithmetic"]
 C --> D["2500000000 preserved"]
```

</details>

[Editable source](diagrams/numeric-conversion.mmd).

## Complexity

O(1) time and auxiliary space for these fixed-width primitive operations. Arbitrary-precision conversion and arithmetic need a digit-sensitive analysis.

## Common variants

Exact narrowing with Math.toIntExact, arbitrary-precision BigInteger, and decimal arithmetic when decimal rather than binary exactness is required.

## Common mistakes

Casting the final expression after overflow, assuming all long products fit, or treating double as an exact replacement for long.

## Failure conditions

No fixed primitive width is enough for unbounded mathematical values. A conversion can also preserve range while losing precision, as with sufficiently large long values converted to double.

## Alternative patterns

Checked arithmetic reports an unsupported range instead of widening the return contract.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/two-sum.md). 

## Related patterns

[Arithmetic with an explicit overflow policy](checked-arithmetic.md) | [Step-by-step state simulation](state-simulation.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
