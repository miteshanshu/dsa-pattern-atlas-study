# Variables & Data Types

The first choice is how to represent the state without losing information. A type is useful only if the input, every intermediate value and the output fit its contract.

## Why this concept exists

Type conversion and overflow handling answer different questions. Conversion changes representation. Overflow handling decides what happens when the mathematical value cannot be represented. Simulation then applies those decisions repeatedly to changing state.

## Prerequisites

Start here. Basic integer arithmetic is enough for the examples. The operators note below explains expression rules in more detail.

## Mapped techniques and recognition

### Type Conversion

If two valid int operands can produce a result beyond int range, widen before the operation. `NumericPatterns.widenedProduct(50_000, 50_000)` returns 2500000000. A cast after the multiplication preserves an already-wrapped result instead. See the [type conversion guide](../../patterns/numeric-conversion.md).

### Overflow Handling

Choose a policy from the problem. `checkedProduct` throws on an out-of-range int product. A wider result is a different contract. Modular arithmetic is another contract again, not a generic repair for overflow. See the [overflow handling guide](../../patterns/checked-arithmetic.md).

### Basic Simulation

Keep a state value and apply the specified update one step at a time. `energyAfter` uses exact increments and decrements, so it cannot silently wrap at a long boundary. See the [basic simulation guide](../../patterns/state-simulation.md).

## Visual explanation

![Diagram: 01 variables and data types](../diagrams/01-variables-and-data-types.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["int operands 50000 and 50000"] --> B["Widen before multiply"]
 B --> C["Exact long result 2500000000"]
 D["energy 10, commands ++-"] --> E["11 after first +"]
 E --> F["12 after second +"]
 F --> G["11 after -"]
```

</details>

[Editable diagram](../diagrams/01-variables-and-data-types.mmd).

## Step-by-step dry run

For product operands 50000 and 50000, widening first keeps the mathematical value 2500000000. For energy 10 and commands `++-`, the state changes 10, 11, 12, 11. These are separate examples because arithmetic representation and update order solve different parts of the problem.

## Baseline, optimisation and alternatives

The direct simulation is already the clearest baseline for a short command list. If only the final energy matters and no intermediate overflow policy matters, counting plus and minus commands is an alternative. Under checked intermediate arithmetic, regrouping updates can change whether the computation fails, so that shortcut needs an explicit contract change.

## Why it works

The multiplication is exact because the product of two signed 32-bit integers fits in a signed 64-bit integer. The simulation invariant says the stored energy equals the initial energy after the commands already processed. Exact arithmetic preserves that statement or reports failure before a wrapped state is stored.

## Java implementation

[NumericPatterns.java](../src/main/java/atlas/basics/NumericPatterns.java) provides widened and checked multiplication. [SimulationPatterns.java](../src/main/java/atlas/basics/SimulationPatterns.java) provides the stepwise state update.

Build and test from the repository root with `mvn -pl 01-programming-fundamentals test`. The classes are independent of the notes; JUnit examples provide executable input and expected output.

## Complexity

A fixed-width product is O(1) time and auxiliary space. A simulation over n commands is O(n) time because every command is inspected, with O(1) extra state. A larger type does not make an arbitrary-precision operation constant time.

## Edge cases

Use zero, opposite signs, both int limits and a product just beyond int range. For simulation, use no commands and an update at Long.MAX_VALUE. Null command strings and unknown commands are rejected.

## Common mistakes and failure conditions

Do not widen after overflow. Do not use double when exact integer equality is required. Do not replace a checked sequence with a regrouped formula without proving the same intermediate-failure behaviour.

## Practice

[Two Sum](../../problem-sets/two-sum.md) needs a safe complement calculation. [Robot Bounded In Circle](../../problem-sets/robot-bounded.md) makes the state representation explicit.

Each linked problem has increasing hints and a separate original solution explanation. The topic README groups the verified references by difficulty.

## Revision notes

Choose the result range and overflow policy before writing the update. A widened product and a checked int product intentionally have different contracts.

## Interview questions

1. When is widening enough, and when is a checked operation required?
2. Why can a final total fit even though an intermediate update overflows?

## Related concepts

[Operators](02-operators.md)

[Parent topic](../README.md) | [Repository root](../../README.md)
