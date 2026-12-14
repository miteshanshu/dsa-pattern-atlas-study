[Stack](../README.md) | [Repository root](../../README.md)

# Prefix Evaluation

## The row and what it asks

Two rows ago the pass moved operators behind their operands, and the row before this one moved them in front. This row reads the second of those forms: a prefix string, where every operator stands before the two values it applies to, and the value is found by walking the string from the right end with a stack of numbers.

The question is the value of a prefix expression: a string of single digits and the operators `+ - * /`, separated by spaces, where the first token of any subtree is its operator and the next two complete subtrees are its left and right sides.

The row's mapped technique is Reverse Traversal + Stack, and that label had no guide before this row, so this row creates [Reverse Traversal + Stack](../../patterns/reverse-traversal-stack.md) with its own diagram.

## Why the walk starts at the right end

In a prefix expression the operator comes first, so reading from the left means meeting an operator before either of its operands is known. Reading from the right fixes that: the rightmost token is an operand, and by the time an operator is reached, both of its sides have already been reduced to single values.

So the pass is the postfix pass with the direction reversed. An operand is pushed at once, an operator applies to the two values most recently produced, and the pass ends when the whole string has been read.

## Why the left side is popped first

The two values an operator needs are on top of the stack, and the order they come off decides the answer for subtraction and division. The first pop is the left operand and the second is the right, because in a prefix expression the left side is the token group nearest to the operator when the string is read from the right.

That is the mirror of the postfix rule, where the right operand is popped first. Reading the direction and the pop order as one rule keeps both rows straight.

## What the row counts

- One read per token, which is the whole input.
- One push per operand and one push per computed result.
- Two pops per operator.
- The values left waiting at the end, which is one for a valid expression.

## The lesson expression

Five tokens: `*`, `+`, `2`, `3`, `4`.

- The `4` is pushed.
- The `3` is pushed above it.
- The `2` is pushed above that.
- The `+` pops the `2` as its left side and the `3` as its right side, adds them and pushes `5`.
- The `*` pops the `5` as its left side and the `4` as its right side, multiplies them and pushes `20`.

The answer is `20`, in five reads, five pushes and four pops, with one value left waiting. The recursive route reads the same five tokens from the left, takes the operator first and descends into its two sides, and reaches the same `20` with two pushes and four pops, because only the operators it applies are counted.

## What the answer has to keep true

- Both routes agree on the lesson, on the shapes and on four hundred random expressions, and the span reference that splits the string at subtree boundaries agrees with both.
- `+ 2 3` gives five, and the chain `- + 5 * + 1 2 4 3` gives fourteen, because the innermost operator applies first.
- `- 7 4` gives three and `- 2 7` gives minus five, which is the operand order the pops decide.
- `* 3 - 1 2` gives minus three, because the right side of the product is a subtraction that runs first.
- One value is left on the stack at the end, and the pushes minus the pops is that one value.

## Where this goes next

The next row leaves expressions behind and returns to a tree, where the same children first order gives a bottom up evaluation with a value stack. The practice problems here fill keys in a bracket string from the left and check a bracket string that can be repaired from both ends.

![Diagram: One pass from the right end](../diagrams/20-prefix-evaluation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read right to left"]
 A --> B["A number is pushed"]
 B --> C["An operator pops two"]
 C --> D["The first pop is the left side"]
 D --> E["One value remains"]
```

</details>

