# Tight bounds use two separate inequalities

## Central idea

Theta means that the upper and lower growth bounds match for the same cost function. It is more precise than offering a loose upper bound and stopping.

## Why it works

Counting every occurrence runs the enhanced for-loop once for each element. The number of equality tests is exactly n on every input. For n>=1, n is both an upper and a lower linear bound.

## Recognition clues

A scan always consumes its complete input, or an exact loop count can be sandwiched between constant multiples of one growth function.

## Preconditions

Use the same input cases and variable on both sides. A best-case Omega(1) and worst-case O(n) do not combine into Theta(n) for the best case.

## Typical problem types

Complete reductions, occurrence counting, full input parsing and recurrences whose upper and lower work can both be justified.

## Template implementation

```java
  public static int countMatches(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    int matches = 0;
    for (int value : values) if (value == target) matches++;
    return matches;
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/BoundPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

On [3, 3, 8, 3], target 3 is tested four times and found three times. Changing the array to [8,8,8,8] changes the answer to zero but not the number of equality tests.

## Step-by-step dry run

Start matches=0. Read 3, then 3, then 8, then 3. The accumulator moves 0,1,2,2,3 while the visit count moves 0,1,2,3,4.

## Pattern-specific diagram

![Diagram: tight bound analysis](diagrams/tight-bound-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["four elements; matches 0"] --> B["3: matches 1"]
 B --> C["3: matches 2"]
 C --> D["8: matches stay 2"]
 D --> E["3: matches 3; four tests total"]
```

</details>

[Editable source](diagrams/tight-bound-analysis.mmd).

## Complexity

Theta(n) time for n>=1, or Theta(n+1) including empty-input setup. Auxiliary storage is Theta(1). An input-dependent answer does not imply an input-dependent running time.

## Common variants

An early-exit membership scan has different tight bounds for its best and worst cases. A full reduction can keep one tight bound across all values.

## Common mistakes

Treating O and Theta as interchangeable, assuming a tight operation-count bound supplies an exact duration, or confusing returned count with executed work.

## Failure conditions

If the loop body performs variable-cost work, n visits alone is not a complete runtime proof. BigInteger arithmetic and callbacks need their own cost model.

## Alternative patterns

Use separate case analysis when early exit matters. Use output-sensitive notation when the amount emitted depends on the answer size.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/contains-duplicate.md).

## Related patterns

[Related reasoning guide](input-case-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
