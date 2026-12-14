# Arithmetic with an explicit overflow policy

## Central idea

Decide whether arithmetic must stay exact, wrap, use a larger representation or operate modulo a given modulus. The policy belongs to the problem contract.

## Why it works

A wrapped primitive result can still look like an ordinary number. Checked operations detect that the mathematical answer is outside the chosen type rather than silently teaching the wrong state transition.

## Recognition clues

Exact counts, money-like integer totals, products, safe index calculations and tests near numeric limits.

## Preconditions

Define the permitted numeric range and the required response to an out-of-range result. Do not catch overflow and return a legitimate-looking answer unless the problem requires that sentinel.

## Typical problem types

Safe multiplication, aggregate updates and simulations with bounded machine integers.

## Template implementation

```java
  public static int checkedProduct(int a, int b) {
    return Math.multiplyExact(a, b);
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/NumericPatterns.java). This class provides `NumericPatterns.checkedProduct`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

12 times 7 returns 84. 50000 times 50000 throws because the API promises an int result.

## Step-by-step dry run

Read operands. Perform multiplyExact. Either obtain the exact int or receive ArithmeticException before a wrapped value is returned.

## Pattern-specific diagram

![Diagram: checked arithmetic](diagrams/checked-arithmetic.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["checkedProduct with two ints"] --> B{"Exact product fits int?"}
 B -->|yes| C["Return exact product"]
 B -->|no| D["Throw; do not return wrapped value"]
```

</details>

[Editable source](diagrams/checked-arithmetic.mmd).

## Complexity

O(1) time and auxiliary space for checked fixed-width multiplication. A scan using checked addition still performs one operation per element.

## Common variants

Math.addExact, subtractExact, multiplyExact, explicit pre-operation bounds, and a widened intermediate followed by an exact narrowing conversion.

## Common mistakes

Testing the sign of an already-wrapped result, swallowing ArithmeticException, or assuming a final fitting result makes all intermediate orders equivalent.

## Failure conditions

Exactness with a larger mathematical domain may require BigInteger rather than repeated exceptions. Checked arithmetic is also the wrong semantics for deliberately modular algorithms unless the modular multiplication itself is implemented safely.

## Alternative patterns

Widen the result contract or derive overflow-safe modular arithmetic, according to the actual problem.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/two-sum.md). 

## Related patterns

[Numeric conversion before calculation](numeric-conversion.md) | [Ordered event processing](event-processing.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
