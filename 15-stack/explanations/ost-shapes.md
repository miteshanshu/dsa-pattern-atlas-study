[Stack](../README.md) | [Repository root](../../README.md)

# The four expression shapes

## Why the shapes matter

The loop is the same for every expression, but the shape decides how deep the stack goes, when a pop happens, and which part of the rule is doing the work.

## A plain chain

`a+b*c` with no brackets.

- The `*` is pushed first, because it is read first, and the `+` sits above it without popping it.
- The stack holds at most two operators, and the drain writes them in the order that reverses into the answer.

## Brackets lift

`a*(b+c)` with one bracket.

- The closing bracket is the marker that is read first, and the `+` is pushed above it.
- The opening bracket drains back to its marker, so the `+` is written before the `*` even though the `*` was read last.

## Nested brackets

`(a+b)*(c-d)` with two brackets side by side.

- The right bracket closes before the left one opens, so the stack never holds two open markers at once.
- The answer is `*+ab-cd`: each group is complete before the multiplication that joins them.

## Power to the right

`a^b^c` with two equal operators.

- The second power is read after the first and pops it, because the power is right associative and the left one is the outer operator.
- The answer is `^a^bc`, which evaluates as `a` raised to the value of `b` raised to `c`.

## What the shapes share

The reads are the length of the expression in all four, and the pushes are the operators plus the closing brackets. The pops equal the pushes once the final drain is counted, because every operator and every marker leaves the stack exactly once.

![Diagram: Four shapes](../diagrams/ost-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A plain chain"]
 A --> B["Brackets lift"]
 B --> C["Nested brackets"]
 C --> D["Power to the right"]
```

</details>

