[Stack](../README.md) | [Repository root](../../README.md)

# Infix to Postfix

## The row and what it asks

The previous row parsed a language where a count repeated a bracket. This row parses arithmetic written the way people write it, with the operator between its two operands, and rewrites it the way a machine evaluates it, with the operator after both operands.

The question is the postfix form of an expression: a string of single characters, where a letter or digit is an operand, `+ - * /` are operators of increasing tightness, `^` is tighter still, and brackets group. The answer is the same expression with every operator moved after the operands it applies to.

The row's mapped technique is Operator Precedence Stack, and that label had no guide before this row, so this row creates [Operator Precedence Stack](../../patterns/operator-precedence-stack.md) with its own diagram.

## Why the order changes but the meaning does not

Infix leaves the grouping implicit: `a+b*c` means `a+(b*c)` because multiplication binds tighter, and `a-b-c` means `(a-b)-c` because equal operators group to the left. Postfix has no brackets and no precedence at all, because the position of the operator already says what it applies to.

So converting is not rewriting the expression, it is recording the grouping that infix only implies. `a+b*c` becomes `abc*+`, and reading that left to right with a stack of values evaluates it without ever looking at a table of precedences.

## Why a stack of operators

Operands go out immediately: when a letter is read, nothing later can come before it. Operators are the ones that have to wait, because an operator cannot be written until the operator that binds tighter has been written, and that one may not have been read yet.

So the stack holds operators in the order they were read, and the rule is that a new operator pops every operator on top that is at least as tight, because those must be written first. The popped operators go out, then the new one is pushed. A closing bracket pops until its opening bracket, and the end of the input drains the stack.

## Why equal operators pop

`a-b-c` is `(a-b)-c`, so the first minus must go out before the second one is written. That is what "at least as tight" means: equal tightness also pops. The exception is `^`, which is right associative, so `a^b^c` is `a^(b^c)` and the second power must stay on the stack above the first. The rule keeps the one comparison that flips.

## What the row counts

- One read per character, which is the whole input.
- One push per operator and per opening bracket.
- One pop per operator written out and per bracket closed.
- The operators still waiting at the end, which the final drain clears.

## The lesson expression

Five characters: `a`, `+`, `b`, `*`, `c`.

- The `a` is an operand, so it goes out at once.
- The `+` is pushed, because the stack is empty.
- The `b` goes out.
- The `*` is tighter than the `+` on top, so nothing is popped and it is pushed.
- The `c` goes out, and the end of the input drains the stack: the `*` first, then the `+`.

The answer is `abc*+`, in five reads, two pushes and two pops, with nothing left waiting. The recursive route reads the same five characters and keeps no explicit stack at all, because the call stack is the stack.

## What the answer has to keep true

- Both routes agree on the lesson, on the bracket shapes and on two hundred random expressions.
- `a*(b+c)` becomes `abc+*`, because the bracket lifts the plus above the multiplication.
- `(a+b)*(c-d)` becomes `ab+cd-*`, because each bracket is finished before the other is read.
- `a-b-c` becomes `ab-c-` and `a^b^c` becomes `abc^^`, which is the whole difference between left and right grouping.
- Converting and then evaluating gives the same value as evaluating the infix form.

## Where this goes next

The next rows use the same operator stack with more state per frame: a calculator that evaluates as it converts, and expressions with functions and brackets of several kinds. The practice problems here apply the same left to right discipline to two questions that are not expression trees at all.

![Diagram: The operator stack in one pass](../diagrams/17-infix-to-postfix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the input in order"]
 A --> B["A number is written out"]
 B --> C["An operator waits"]
 C --> D["A closer drains"]
 D --> E["The order is postfix"]
```

</details>

