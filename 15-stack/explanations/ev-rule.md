[Stack](../README.md) | [Repository root](../../README.md)

# The rule that replaces two values with one

## The invariant

The stack holds the values that have been read and not yet used, in the order they were written. Everything below the top two is already finished, and the top two are the operands of the next operator that arrives.

## The loop

For each character:

- A digit is a value, so it is pushed and counts as a push.
- An operator pops the right operand and then the left one, applies itself and pushes the result, which counts as two pops and one push.

## Why the top two are the right two

Postfix writes an operator only after both of its operands, and an operand is a single value once it is evaluated. So the two values written last are its operands, and they are the two on top of the stack.

## Why the order of the pops matters

The right operand is written second, so it is on top. Popping it first and the left one second keeps subtraction and division the right way round: `52-` is five minus two, and `25-` is two minus five.

## Why nothing else is needed

There is no precedence to compare and no bracket to match, because the writer of the expression already decided the order. The evaluator only has to keep the unfinished values in a stack, which is why the whole pass is one loop and one stack.

## Why the work is linear

Every character is read once, and every value is pushed once and popped at most once, so the time is the length of the string and the space is the number of values waiting at the same time, which is the nesting depth of the expression.

## What the rule cannot do

It does not check that the expression is valid. An operator with fewer than two values, a digit in a multi digit number or an expression that leaves more than one value all fail here, and a question that needs to reject them has to check the count as it reads.

![Diagram: Two values in, one out](../diagrams/ev-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A number waits on the stack"]
 A --> B["An operator takes the top two"]
 B --> C["The result waits in their place"]
```

</details>

