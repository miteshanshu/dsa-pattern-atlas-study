[Stack](../README.md) | [Repository root](../../README.md)

# The rule that decides when an operator waits

## The invariant

The stack holds operators that have been read but not yet written, and it is read from the right end of the expression, so every operator on it has its right operand already read. An operator is written only when nothing tighter can still arrive to its left, which is what keeps the operators in the order their operands need.

## The loop

For each character, from the right:

- A letter or digit is an operand, so it is appended to the working string at once.
- A closing bracket is pushed as a marker and counts as a push.
- An opening bracket pops operators to the working string until its marker, which is then dropped.
- An operator pops every operator on top that is strictly tighter, or equal and the right associative power, then pushes itself.
- The end of the input pops everything that is left, and the working string is reversed into the answer.

## Why the comparison is strict

An operator on top that is only as tight as the arrival belongs to the left side of the arrival, so it must be written after the arrival, not before. That is why the equal top stays: it is exactly the case where a chain of equal operators has to come out in the order it was read.

## Why the power is the exception

The power groups to the right, so in `a^b^c` the outer operator is the left one and it has to be written first. When the second power arrives from the right, the first is already on the stack, and it must be written before the second power's operands are final, so the equal power pops where an equal minus would not.

## Why the answer is reversed at the end

The working string is built in the order the operators are written, which is the reverse of the prefix order, because reading right to left meets the rightmost operator first. One reversal at the end turns the working string into the answer, and it costs one pass over the output.

## Why the work is linear

Every character is read once, and every operator and marker is pushed once and popped once, so the loop is linear in the input and the stack is as deep as the number of operators waiting at the same time.

## What the rule cannot do

It does not check that the expression is valid. A stray bracket, two operands in a row or an operator with no left operand all produce some string here, and a question that needs to reject them has to check the shape as it reads.

![Diagram: The three parts of the rule](../diagrams/ost-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Scan from the right"]
 A --> B["Pop only tighter tops"]
 B --> C["Equal tops stay"]
```

</details>

