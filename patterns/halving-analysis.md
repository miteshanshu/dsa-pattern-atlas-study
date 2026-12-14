# Count reductions rather than original values

## Central idea

When each step cuts the remaining positive size by a fixed factor, count how many cuts are possible before the base case. That count grows logarithmically.

## Why it works

After k integer halvings, the remaining value is floor(n/2^k). For positive n, reaching zero takes floor(log2(n))+1 steps. Zero needs zero steps and is handled separately.

## Recognition clues

A loop divides its positive state by two, or a search discards a constant fraction of a candidate interval every round.

## Preconditions

The factor must stay greater than one and each iteration must make progress. State whether work inside a step is constant, linear in the remainder, or something else.

## Typical problem types

Binary digit processing, binary search depth and exponentiation by squaring. The shared reduction does not make all their complete runtimes identical.

## Template implementation

```java
  public static int halvingSteps(int n) {
    requireNonnegative(n);
    int steps = 0;
    while (n > 0) {
      n /= 2;
      steps++;
    }
    return steps;
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/BoundPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

Starting at 13, the positive states are 13,6,3,1. Four divisions reach zero. Subtracting one instead would need thirteen steps.

## Step-by-step dry run

steps=0,n=13. Divide to 6 and increment to 1. Then 3 and 2, then 1 and 3, then 0 and 4. Stop before another division.

## Pattern-specific diagram

![Diagram: halving analysis](diagrams/halving-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["13; steps 0"] --> B["6; steps 1"]
 B --> C["3; steps 2"]
 C --> D["1; steps 3"]
 D --> E["0; steps 4; stop"]
```

</details>

[Editable source](diagrams/halving-analysis.mmd).

## Complexity

Theta(1+log(n+1)) runtime for nonnegative n, including constant setup at n=0. O(1) auxiliary space.

## Common variants

Division by any fixed b>1 gives the same asymptotic class for positive inputs. Repeated squaring grows instead of shrinks and needs a different termination boundary.

## Common mistakes

Reporting log(0), using floating-point logs to control an exact integer loop, or multiplying a doubling loop variable until it overflows and stops progressing.

## Failure conditions

A decrease of one is linear, not logarithmic. Two recursive calls on halves produce a branching tree, so root-to-leaf depth alone does not bound total work.

## Alternative patterns

Use a recurrence or recursion-tree sum when each reduction creates multiple children. Use a direct formula only when the required answer permits it.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/binary-search.md).

## Related patterns

[Related reasoning guide](recurrence-relations.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
