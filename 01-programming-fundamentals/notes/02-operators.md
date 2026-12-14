# Operators

An operator is part of the algorithm, not decoration around it. The same expression can mean arithmetic, a condition or a bit update depending on its operands.

## Why this concept exists

Recognition starts by asking what kind of state the question describes. Counts and totals suggest arithmetic. Preconditions suggest logical predicates. Independent on/off flags suggest bitwise operations.

## Prerequisites

Read variables and data types first. This note uses primitive int and boolean values.

## Mapped techniques and recognition

### Arithmetic Operations

Use addition, multiplication, quotient or remainder because they model the required relation. Parity uses `n % 2 == 0`, including negative even values. Promote before an operation if the int range is too small. See the [arithmetic operations guide](../../patterns/checked-arithmetic.md).

### Logical Conditions

A guard must establish safety before the protected expression runs. In `array != null && index >= 0 && index < array.length`, short-circuiting prevents later checks from dereferencing null. Boolean `&` does not skip its right side. See the [logical conditions guide](../../patterns/case-analysis.md).

### Bitwise Operations

Represent membership of flag k using bit k. `state | (1 << k)` sets a flag without changing other bits. The int implementation validates k from 0 through 31 because Java masks larger shift distances rather than growing the type. See the [bitwise operations guide](../../patterns/bit-flags.md).

## Visual explanation

![Diagram: 02 operators](../diagrams/02-operators.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["state: 0010"] --> C["OR each bit"]
 B["mask for bit 3: 1000"] --> C
 C --> D["result: 1010, decimal 10"]
 D --> E["Set bit 3 again: still 1010"]
```

</details>

[Editable diagram](../diagrams/02-operators.mmd).

## Step-by-step dry run

With state 2, binary 0010, setting bit 3 creates mask 1000. Bitwise OR produces 1010, decimal 10. Setting the same bit again leaves 10 unchanged. For -3, remainder by 2 is -1, so checking oddness with remainder equal to 1 would fail.

## Baseline, optimisation and alternatives

A boolean array is a direct alternative for many flags. It uses explicit indexing and avoids packing bits. An int mask gives compact constant-sized state when there are at most 32 positions. It is not suitable for an unbounded collection, where a BitSet or another representation is needed.

## Why it works

OR sets a bit whenever either operand has that bit set. The mask has exactly the requested bit set, so all other bits retain their old values. Guarding the shift index ensures that the mask corresponds to the requested position.

## Java implementation

[NumericPatterns.java](../src/main/java/atlas/basics/NumericPatterns.java) implements parity, checked arithmetic and validated flag updates. The tests include bit 31, whose set mask is negative as a signed int.

Build and test from the repository root with `mvn -pl 01-programming-fundamentals test`. The classes are independent of the notes; JUnit examples provide executable input and expected output.

## Complexity

All operations here use a fixed number of int or long values, giving O(1) time and auxiliary space. A BitSet operation on many machine words needs a different analysis.

## Edge cases

Check zero, negative parity inputs, flags already set, bit 0 and bit 31. Reject -1 and 32 as int bit positions. The sign bit is still a usable bit even though the decimal state becomes negative.

## Common mistakes and failure conditions

Do not confuse assignment with equality, reference equality with content equality, or short-circuit logic with bitwise operations. Do not write `1 << 32` expecting a larger mask. Avoid side effects inside a complicated condition.

## Practice

[Fizz Buzz](../../problem-sets/fizz-buzz.md) practises remainder conditions. [Two Sum](../../problem-sets/two-sum.md) shows why subtraction also needs range analysis.

Each linked problem has increasing hints and a separate original solution explanation. The topic README groups the verified references by difficulty.

## Revision notes

Read operand types before choosing arithmetic, logic or bitwise operations. A set-bit operation is idempotent; a toggle is not. Guard every int bit index.

## Interview questions

1. Why can setting bit 31 produce a negative int without being an error?
2. Why does changing && to & affect safety?

## Related concepts

[Variables & Data Types](01-variables-and-data-types.md) | [Conditional Statements](03-conditional-statements.md)

[Parent topic](../README.md) | [Repository root](../../README.md)
