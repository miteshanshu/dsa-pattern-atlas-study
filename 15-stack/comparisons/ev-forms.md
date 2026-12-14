[Stack](../README.md) | [Repository root](../../README.md)

# Two ways to evaluate, and one that does not work

## The forms

- One pass from the left with a stack of values, which is the standard evaluation.
- A walk from the right, where the last character is the outermost operator and each side is evaluated before it.
- A route that rewrites the string instead of using a stack, replacing a value value operator triple with its result until one value is left, which is correct but quadratic.

## On the lesson

- The left to right pass reads five characters, makes five pushes and four pops, and leaves one value.
- The walk from the right reads the same five characters and makes the same four pops, and it keeps no explicit stack because the call stack is the stack.
- The rewrite route needs several passes over the string, because each replacement shortens it by two characters.

## What separates them

The left to right pass is the one to write, because it reads the input once and needs nothing but a stack. The walk from the right is the same algorithm written in the other direction, and it is useful when the expression arrives backwards.

The rewrite route is the definition written out: it shows why the order is enough, and it is the slowest of the three because every pass copies the string again.

## When each is the answer

- The left to right pass whenever the input is a postfix string, which is the interview default.
- The walk from the right when the input is a prefix string, which is the next row.
- The rewrite route when the expression is tiny and the point is to show the definition.
- A real interpreter when the operators are functions, the values have types or the input is not a single string.

![Diagram: Two routes, one value](../diagrams/ev-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One left to right pass"]
 A --> B["A walk from the right"]
 B --> C["Both give one value"]
```

</details>

