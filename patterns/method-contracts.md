# Modular reasoning through helper contracts

## Central idea

Split a larger operation where a smaller result can be stated and checked independently. A helper is a contract boundary, not a promise of lower complexity.

## Why it works

Once the helper guarantees its result for a valid input, callers can reason using that result rather than repeating its internal proof. Correct composition still requires every caller to satisfy the preconditions.

## Recognition clues

Repeated meaningful operations, separate parsing and calculation, or a step whose boundary cases deserve independent tests.

## Preconditions

Document inputs, output, side effects and failure behaviour. Java copies argument values, including reference values.

## Typical problem types

Clamping, validation, parsing helpers and pure transformations.

## Template implementation

```java
  public static int clamped(int value, int lower, int upper) {
    if (lower > upper) throw new IllegalArgumentException("Lower bound exceeds upper bound");
    return Math.max(lower, Math.min(value, upper));
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/NumericPatterns.java). This class provides `NumericPatterns.clamped`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

Clamping 9 to the inclusive interval [3,8] gives 8 without changing any caller variable.

## Step-by-step dry run

Validate lower <= upper. Take min(value, upper), then max(lower, that result). Return the projected value.

## Pattern-specific diagram

![Diagram: method contracts](diagrams/method-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["caller provides 9, 3, 8"] --> B["validate interval"]
 B --> C["helper computes clamp = 8"]
 C --> D["return value 8; arguments remain caller-owned"]
```

</details>

[Editable source](diagrams/method-contracts.mmd).

## Complexity

The clamp helper is O(1) time and auxiliary space. A helper containing a traversal retains that traversal's cost.

## Common variants

Branch-based clamping, helpers returning new arrays and explicitly documented in-place helpers.

## Common mistakes

Inventing hidden mutable inputs, ignoring a returned primitive or believing that an object mutation means Java passes variables by reference.

## Failure conditions

A helper boundary is unhelpful if it hides a dependency the caller must understand or splits one simple update across many arbitrary methods.

## Alternative patterns

Keep a small local expression inline when extraction adds no reusable reasoning or clearer name.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/add-digits.md). 

## Related patterns

[Linear traversal, indexed access and updates](linear-traversal.md) | [Parsing a declared token grammar](input-parsing.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
