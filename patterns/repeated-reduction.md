# Repeated reduction with a decreasing measure

## Central idea

Consume part of a state and replace it with a smaller remaining state. The decreasing measure proves that the loop eventually finishes.

## Why it works

For positive decimal n, integer division by 10 removes the final digit and makes n smaller. The processed digits and remaining quotient describe disjoint parts of the original representation.

## Recognition clues

Digit extraction, repeated division, halving and algorithms where a representation is consumed from one end.

## Preconditions

State the sign and zero policy. Positive reduction arguments do not automatically cover negative division semantics.

## Typical problem types

Digit sum, digit count, base conversion and later binary exponentiation.

## Template implementation

```java
  public static int digitSum(int n) {
    if (n < 0) throw new IllegalArgumentException("Expected nonnegative input");
    int sum = 0;
    while (n > 0) {
      sum += n % 10;
      n /= 10;
    }
    return sum;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/NumericPatterns.java). This class provides `NumericPatterns.digitSum`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

38 gives digit 8 and remaining 3, then digit 3 and remaining 0. The sum is 11.

## Step-by-step dry run

Start total at zero. Add the final digit. Divide by 10. Repeat until the quotient is zero.

## Pattern-specific diagram

![Diagram: repeated reduction](diagrams/repeated-reduction.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n 38, total 0"] --> B["extract 8; n becomes 3; total 8"]
 B --> C["extract 3; n becomes 0; total 11"]
 C --> D["Stop because no digits remain"]
```

</details>

[Editable source](diagrams/repeated-reduction.mmd).

## Complexity

O(d) time for d digits and O(1) auxiliary state for fixed-width input. For positive numeric n, the iteration count is O(log n). Zero is handled without taking a logarithm.

## Common variants

Division by another base, halving for binary digits and keeping an additional accumulator for a reconstructed result.

## Common mistakes

Forgetting the reduction, taking an absolute value that overflows at MIN_VALUE, or using a logarithmic formula without treating zero separately.

## Failure conditions

A transition that can increase the measure needs another termination argument. Repeated reduction also cannot discard digits needed later unless they are stored or summarised.

## Alternative patterns

Use a direct mathematical invariant to remove the loop when a proven formula exists, as in the digital-root practice problem.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/add-digits.md). 

## Related patterns

[Step-by-step state simulation](state-simulation.md) | [Two-pointer elimination on a sorted pair space](two-pointers.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
