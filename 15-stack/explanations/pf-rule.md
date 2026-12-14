[Stack](../README.md) | [Repository root](../../README.md)

# The rule that decides when an operator waits

## The invariant

The stack holds operators that have been read but not yet written. Every operator on the stack is waiting for an operator that has not been read yet, and the operators are ordered so that a tighter one sits above a looser one. The output holds operands and the operators that are already decided.

## The loop

For each character:

- A letter or digit is an operand, so it is appended to the output at once.
- An opening bracket is pushed and counts as a push.
- A closing bracket pops operators to the output until the opening bracket, which is then popped and thrown away.
- An operator pops every operator on top that is tighter, or equal and not `^`, then pushes itself.
- The end of the input pops everything that is left.

## Why the top of the stack is the only operator that can move

An operator can be written only when nothing that binds tighter is still coming. The stack is ordered, so the operator that is most likely to be ready is the one on top, and the ones below it are looser and therefore have to wait longer.

## Why the comparison is two-sided

Tighter on top pops, because `a+b*c` must write the `*` before the `+`. Equal on top pops too, because `a-b-c` must write the first `-` before the second. The one exception is the right associative power, where the second `^` must stay above the first.

## Why brackets need no precedence of their own

An opening bracket is a promise that everything inside it is decided before anything outside it. So a closing bracket pops until its opening bracket, and the opening bracket itself is never written out. Inside a bracket the same rule runs unchanged, which is what makes nesting free.

## Why the work is linear

Every character is read once, and every operator is pushed once and popped once, so the loop is linear in the input and the stack is as deep as the number of operators waiting at the same time.

## What the rule cannot do

It does not check that the expression is valid. A stray closing bracket, two operands in a row or an operator with no operand all produce some string here, and a question that needs to reject them has to check the shape as it reads.

![Diagram: The three parts of the rule](../diagrams/pf-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Looser operators wait"]
 A --> B["Tighter ones go first"]
 B --> C["Equal ones go left to right"]
```

</details>

