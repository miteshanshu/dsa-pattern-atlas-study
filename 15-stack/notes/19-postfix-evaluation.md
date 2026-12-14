[Stack](../README.md) | [Repository root](../../README.md)

# Postfix Evaluation

## The row and what it asks

The two rows before this one moved operators around. This row reads the form that needs no order at all: a postfix string where every operator stands after the two values it applies to, so a single pass with a stack of values evaluates it without a precedence table and without brackets.

The question is the value of a postfix expression: a string of single digits and the operators `+ - * /`, read left to right, where a digit is a value and an operator takes the two most recent values, applies itself and leaves the result in their place.

The row's mapped technique is Operand Stack, and that label had no guide before this row, so this row creates [Operand Stack](../../patterns/operand-stack.md) with its own diagram.

## Why one stack is enough

An operator in postfix is always applied to the two values that were written most recently and not yet used. That is exactly what the top of a stack holds, so the operator pops two, computes, and pushes the result, and the number of values on the stack falls by one.

The order matters: the first value popped is the right operand and the second is the left, because the right one was pushed later. Reading them the other way round turns every subtraction and division around.

## Why the string is read once

Every character is either a value to push or an operator to apply, and nothing has to be looked back at. That is the whole promise of postfix: the position of the operator already says what it applies to, so the pass never needs to compare precedences or match brackets.

## What the row counts

- One read per character, which is the whole input.
- One push per digit and one push per computed result.
- Two pops per operator.
- The values left waiting at the end, which is one for a valid expression.

## The lesson expression

Five characters: `2`, `3`, `+`, `4`, `*`.

- The `2` is pushed.
- The `3` is pushed above it.
- The `+` pops the `3` and the `2`, adds them and pushes `5`.
- The `4` is pushed.
- The `*` pops the `4` and the `5`, multiplies them and pushes `20`.

The answer is `20`, in five reads, five pushes and four pops, with one value left waiting. The route that walks the string from the right reaches the same value, because the last character is the outermost operator and each of its sides is evaluated first.

## What the answer has to keep true

- Both routes agree on the lesson, on the shapes and on two hundred random expressions.
- `23+` gives five and `34+2*` gives fourteen, because the chain applies from the left.
- `52-` gives three and `25-` gives minus three, which is the operand order the pops decide.
- The pushes equal the reads, because every character pushes exactly one value, and the pops are twice the operators.
- One value is left on the stack at the end, which is the answer.

## Where this goes next

The next row evaluates the same expression written the other way round, where the operator comes first and the walk has to start from the right. The practice problems here apply the same stack of values to a boolean tree and the same depth counting to a split of a bracket string.

![Diagram: One pass, one stack of values](../diagrams/19-postfix-evaluation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read left to right"]
 A --> B["A number is pushed"]
 B --> C["An operator pops two"]
 C --> D["Its result is pushed"]
 D --> E["One value remains"]
```

</details>

