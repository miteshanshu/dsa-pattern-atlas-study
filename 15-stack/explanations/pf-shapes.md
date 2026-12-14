[Stack](../README.md) | [Repository root](../../README.md)

# The four expression shapes

## Why the shapes matter

The loop is the same for every expression, but the shape decides how deep the stack goes, when a pop happens, and which part of the rule is doing the work.

## A plain chain

`a+b*c` with no brackets.

- The `+` waits while the tighter `*` is pushed above it, then both drain at the end.
- The stack holds at most two operators, and the pops happen in the drain rather than during the read.

## Brackets lift

`a*(b+c)` with one bracket.

- The opening bracket is pushed, then the `+` above it, then the closing bracket pops the `+` out before the `*` is written.
- The bracket is the thing that lets the looser `+` go first: without it, `a*b+c` would be `ab*c+`.

## Nested brackets

`(a+b)*(c-d)` with two brackets side by side.

- The first bracket closes before the second opens, so the stack never holds two open brackets at once.
- The answer is `ab+cd-*`: each group is complete before the multiplication that joins them.

## Power to the right

`a^b^c` with two equal operators.

- The second `^` is tighter than or equal to the first, but it does not pop it, because the power is right associative.
- The answer is `abc^^`, which evaluates as `a` raised to the value of `b` raised to `c`.

## What the shapes share

The reads are the length of the expression in all four, and the pushes are the operators plus the opening brackets. The pops equal the pushes once the final drain is counted, because every operator and every bracket leaves the stack exactly once.

![Diagram: Four shapes](../diagrams/pf-shapes.png)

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

