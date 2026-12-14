# Conditional Statements

Conditional reasoning divides a problem into cases that cover the allowed input. The branches should follow those cases, including equality and boundary behaviour.

## Why this concept exists

Many failures come from an omitted case rather than a wrong loop. A condition can be locally correct and still leave a gap between less-than and greater-than branches.

## Prerequisites

Read the operators note and understand true, false and comparison operators.

## Mapped techniques and recognition

### Case Analysis

Write the mathematical partition first. Comparing a value with a threshold has three cases: smaller, equal and larger. These are disjoint and cover every pair of int values. See the [case analysis guide](../../patterns/case-analysis.md).

### Conditional Branching

Translate the partition into an if/else chain or a direct comparison result. For overlapping predicates, choose an intentional priority. In Fizz Buzz, the combined divisibility case must not be hidden by an earlier single-divisor branch. See the [conditional branching guide](../../patterns/case-analysis.md).

### Edge Case Handling

Derive boundaries from the contract. Equality is not an afterthought. Neither are empty input and the smallest supported value. Put checks before operations that assume those conditions. See the [edge case handling guide](../../patterns/case-analysis.md).

## Visual explanation

![Diagram: 03 conditional statements](../diagrams/03-conditional-statements.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Compare value with threshold 7"] --> B{"value less than 7?"}
 B -->|yes| C["negative comparison result"]
 B -->|no| D{"value greater than 7?"}
 D -->|yes| E["positive comparison result"]
 D -->|no| F["equal: result 0"]
```

</details>

[Editable diagram](../diagrams/03-conditional-statements.mmd).

## Step-by-step dry run

For threshold 7, values 6, 7 and 8 produce comparison results -1, 0 and 1. Replacing `Integer.compare` with `value - threshold` is unsafe: comparing Integer.MIN_VALUE with Integer.MAX_VALUE would overflow the subtraction.

## Baseline, optimisation and alternatives

One approach uses two explicit comparisons and an equality fallback. `Integer.compare` expresses the same three-way contract directly. They have the same constant asymptotic cost. The library operation avoids a common subtraction-based comparator bug.

## Why it works

Exactly one of smaller, equal and larger holds for two integers under their total order. A branch chain that implements those exact predicates returns the required result without overlap or gaps.

## Java implementation

Use `NumericPatterns.compareToThreshold` in [NumericPatterns.java](../src/main/java/atlas/basics/NumericPatterns.java). Its extreme-value test proves that this implementation is not relying on overflowing subtraction.

Build and test from the repository root with `mvn -pl 01-programming-fundamentals test`. The classes are independent of the notes; JUnit examples provide executable input and expected output.

## Complexity

A bounded number of comparisons gives O(1) time and auxiliary space. An if statement inside an n-element loop would contribute work per iteration, not make the whole method constant.

## Edge cases

Test below, equal and above the boundary. Also test the two integer extremes and a threshold of zero. For a different category, derive its actual partition rather than reusing these cases mechanically.

## Common mistakes and failure conditions

Independent if statements can execute more than one branch. Else-if order can make a later overlapping case unreachable. Returning a default answer for invalid input silently changes the input contract.

## Practice

[Fizz Buzz](../../problem-sets/fizz-buzz.md) has overlapping divisibility cases. [Robot Bounded In Circle](../../problem-sets/robot-bounded.md) separates bounded and unbounded outcomes using a proven criterion.

Each linked problem has increasing hints and a separate original solution explanation. The topic README groups the verified references by difficulty.

## Revision notes

Derive smaller, equal and larger cases explicitly. Test a boundary value, not only values far from it. Branch priority is a correctness decision.

## Interview questions

1. How can you show that your cases are exhaustive?
2. Why is subtracting two ints not a safe general comparator?

## Related concepts

[Operators](02-operators.md) | [For Loops](04-for-loops.md)

[Parent topic](../README.md) | [Repository root](../../README.md)
