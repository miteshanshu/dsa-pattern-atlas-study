[Stack](../README.md) | [Repository root](../../README.md)

# Infix to Prefix

## The row and what it asks

The previous row moved every operator after its operands. This row moves every operator in front of them instead, which is the form a Lisp expression already uses: `+ a * b c` is `a + b * c` written with the operator first.

The question is the prefix form of an expression: a string of single characters, where a letter or digit is an operand, `+ - * /` are operators of increasing tightness, `^` is tighter still, and brackets group. The answer is the same expression with every operator moved in front of the operands it applies to.

The row's mapped technique is Operator Stack + Expression Transformation, and that label had no guide before this row, so this row creates [Operator Stack + Expression Transformation](../../patterns/operator-stack-expression-transformation.md) with its own diagram.

## Why prefix is not postfix reversed

Prefix is postfix read backwards, character by character, and that is the whole reason this row is a separate lesson. `a+b*c` is `abc*+` in postfix and `+a*bc` in prefix, and reversing the postfix string gives the prefix string exactly.

So the conversion can be done two ways: convert to postfix and reverse, or read the infix from right to left and build the answer in the order that a later reversal turns into prefix. This row does the second, because it makes the change in the rule visible.

## Why the rule flips when the reading direction flips

Reading left to right for postfix, a new operator pops every operator on top that is at least as tight, because those must be written first. Reading right to left for prefix, the operator that must be written first is the one whose operands are already complete, and the operand of an operator is everything to its right, which has already been read.

So a new operator pops only the operators on top that are strictly tighter than itself. An equal operator on top stays, because it belongs to the left side of the arrival and has to be written after it.

The one exception is the right associative power. `a^b^c` means `a^(b^c)`, and in prefix that is `^a^bc`: the outer power is the left one, so the left power has to be written before the right power's operands are final. That is why the equal power pops where the equal minus does not.

## What the row counts

- One read per character, which is the whole input.
- One push per operator and per closing bracket, because a closing bracket is a marker in this direction.
- One pop per operator written out and per marker dropped.
- The operators still waiting at the end, which the final drain clears.

## The lesson expression

Five characters: `a`, `+`, `b`, `*`, `c`, read from the right.

- The `c` is an operand, so it goes out at once.
- The `*` is pushed, because the stack is empty.
- The `b` goes out.
- The `+` is looser than the `*` on top, so nothing is popped and it is pushed.
- The `a` goes out, and the end of the input drains the stack: the `*` first, then the `+`.
- The written order is the answer reversed, so the answer is `+a*bc`.

The counts are five reads, two pushes and two pops, with nothing left waiting. The recursive route reads the same five characters and reaches the same string by returning the operator before its two sides.

## What the answer has to keep true

- Both routes agree on the lesson, on the bracket shapes and on two hundred random expressions.
- `a*(b+c)` becomes `*a+bc`, because the bracket lifts the plus in front of the multiplication.
- `(a+b)*(c-d)` becomes `*+ab-cd`, because each bracket is complete before the multiplication that joins them.
- `a-b-c` becomes `--abc` and `a^b^c` becomes `^a^bc`, which is the whole difference between left and right grouping.
- Converting and then evaluating gives the same value as evaluating the infix form.

## Where this goes next

The next row evaluates a prefix or postfix string with a stack of values instead of converting between forms. The practice problems here apply the same left to right discipline to two grammars that are not arithmetic at all: a Lisp expression with nested scopes, and a nested list written with brackets.

![Diagram: The operator stack read from the right](../diagrams/18-infix-to-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read from the right"]
 A --> B["A number is written out"]
 B --> C["An operator waits"]
 C --> D["A bracket drains"]
 D --> E["The order is prefix"]
```

</details>

