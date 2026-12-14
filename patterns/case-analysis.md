# Case analysis and guarded branching

## Central idea

Partition the legal inputs into explicit cases, then translate that partition into branches. Boundary cases and branch priority are part of the reasoning.

## Why it works

If the cases are exhaustive, every valid input has an outcome. If they are disjoint, a branch choice is unambiguous. For overlapping predicates, a documented order or composition rule provides that meaning.

## Recognition clues

Piecewise rules, thresholds, signs, divisibility, optional data and operations valid only after a guard.

## Preconditions

Know the input domain and evaluation rules. A guard must execute before the dereference or division it protects.

## Typical problem types

Three-way comparison, validation, Fizz Buzz and selecting a transition from an input command.

## Template implementation

```java
  public static int compareToThreshold(int value, int threshold) {
    return Integer.compare(value, threshold);
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/NumericPatterns.java). This class provides `NumericPatterns.compareToThreshold`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

Relative to threshold 7, inputs 6, 7 and 8 must be assigned negative, zero and positive outcomes.

## Step-by-step dry run

Test smaller. Otherwise test larger. If neither holds, equality is the remaining case. Integer.compare expresses this safely without subtracting.

## Pattern-specific diagram

![Diagram: case analysis](diagrams/case-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["value and threshold"] --> B{"smaller?"}
 B -->|yes| C["negative result"]
 B -->|no| D{"larger?"}
 D -->|yes| E["positive result"]
 D -->|no| F["zero: equality covered"]
```

</details>

[Editable source](diagrams/case-analysis.mmd).

## Complexity

O(1) time and auxiliary space for one three-way comparison. Branches containing scans inherit the scans' costs.

## Common variants

If/else chains, switches for discrete commands, and independent predicates whose outputs are intentionally composed.

## Common mistakes

Omitting equality, putting a broad case before a special case, using subtraction as a comparator, or replacing short-circuit && with &.

## Failure conditions

A neat branch chain is still wrong if its cases do not model the problem. Nonlocal decisions can require state or dynamic programming rather than a local threshold rule.

## Alternative patterns

A lookup table fits a small fixed mapping. A state machine fits rules that depend on previous actions as well as current input.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/fizz-buzz.md). 

## Related patterns

[Step-by-step state simulation](state-simulation.md) | [Arithmetic with an explicit overflow policy](checked-arithmetic.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
