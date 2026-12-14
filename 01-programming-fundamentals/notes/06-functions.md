# Functions

A helper method should isolate one decision that can be specified and tested. I want to reuse reasoning, not just move lines into another file.

## Why this concept exists

Modular problem solving separates a larger task into contracts. Helper functions implement those contracts. Parameter passing determines what information and mutation can cross each boundary. These are different parts of the same design decision.

## Prerequisites

Understand variables, return values and simple conditions. Arrays are reference values, which matters when a helper updates them.

## Mapped techniques and recognition

### Modular Problem Solving

Identify independent responsibilities such as parsing, validating and calculating. Each part should have a stated input and promised result. Do not let hidden mutable fields carry essential inputs between supposedly independent operations. See the [modular problem solving guide](../../patterns/method-contracts.md).

### Helper Functions

Name a meaningful operation. `clamped(value, lower, upper)` returns the closest allowed boundary when value lies outside the interval and otherwise returns value. It validates the interval once at the boundary. See the [helper functions guide](../../patterns/method-contracts.md).

### Parameter Passing

Java copies argument values into parameters. An int update is local. An array reference copy can still reach the caller's array. Returning a fresh incremented array, as this topic does, makes the nonmutation contract clear. See the [parameter passing guide](../../patterns/method-contracts.md).

## Visual explanation

![Diagram: 06 functions](../diagrams/06-functions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["clamped value 9, lower 3, upper 8"] --> B{"lower at most upper?"}
 B -->|no| C["Reject invalid interval"]
 B -->|yes| D["min of 9 and 8 gives 8"]
 D --> E["max of 3 and 8 gives 8"]
 E --> F["Return 8; caller inputs unchanged"]
```

</details>

[Editable diagram](../diagrams/06-functions.mmd).

## Step-by-step dry run

For `clamped(9, 3, 8)`, first verify 3 <= 8. The inner minimum gives 8, and the outer maximum keeps 8. For `clamped(5, 3, 8)`, both operations keep 5. For a reversed interval, the method throws before calculating a misleading result.

## Baseline, optimisation and alternatives

The direct branch form checks below-lower and above-upper separately. The min/max form expresses the same closed-interval projection. Both are constant time. Extracting the helper does not change the algorithmic complexity. It removes repeated contract reasoning at call sites.

## Why it works

If value is below lower, the outer maximum returns lower. If it is within the interval, both min and max leave it unchanged. If it is above upper, the inner minimum returns upper and the outer maximum keeps it. The lower <= upper precondition makes the cases consistent.

## Java implementation

Use `clamped` in [NumericPatterns.java](../src/main/java/atlas/basics/NumericPatterns.java). Use `incremented` in [TraversalPatterns.java](../src/main/java/atlas/basics/TraversalPatterns.java) to inspect a helper that deliberately returns new storage.

Build and test from the repository root with `mvn -pl 01-programming-fundamentals test`. The classes are independent of the notes; JUnit examples provide executable input and expected output.

## Complexity

Clamping uses O(1) time and auxiliary space. A helper wrapping a scan still costs O(n). Returning an incremented copy uses O(n) time and O(n) output storage. Method boundaries do not erase those costs.

## Edge cases

Test equality with each boundary, an interval with one allowed value, values outside either end and a reversed interval. For an array helper, test input preservation as well as output values.

## Common mistakes and failure conditions

Do not assume object mutation means pass-by-reference. Do not ignore a return value and expect the caller's primitive to change. Do not claim a helper is pure if it reads or changes hidden mutable state.

## Practice

[Two Sum](../../problem-sets/two-sum.md) uses a result contract that must preserve original indices. [Add Digits](../../problem-sets/add-digits.md) separates simulation from the formula so both can be checked.

Each linked problem has increasing hints and a separate original solution explanation. The topic README groups the verified references by difficulty.

## Revision notes

State valid inputs, side effects and return values at a helper boundary. Extraction improves organisation, not automatically asymptotic complexity.

## Interview questions

1. What makes a helper boundary useful rather than arbitrary?
2. How does returning a new array affect ownership and space analysis?

## Related concepts

[While Loops](05-while-loops.md) | [Input & Output](07-input-and-output.md)

[Parent topic](../README.md) | [Repository root](../../README.md)
