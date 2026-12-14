[Stack](../README.md) | [Repository root](../../README.md)

# The three expression shapes

## Why the shapes matter

The loop is the same for every expression, but the shape decides how deep the stack goes and how many values are waiting at once.

## A single operation

`23+`.

- Two pushes and one operator, so the stack holds two values and then one.
- The answer is five, and the stack is emptied of everything but the result.

## A chain

`34+2*`.

- The plus finishes before the two is read, so the stack never holds more than two values.
- The answer is fourteen, because the multiplication applies to the sum and the two, not to three and four.

## A nested pair

`23+4*`.

- The plus leaves one value, then the four is pushed, so the stack holds two again.
- The answer is twenty, and the deep structure is invisible in the string because the order already says it.

## What the shapes share

The reads are the length of the expression, the pushes equal the reads, and the pops are twice the number of operators. One value is left at the end in every case, which is the answer.

![Diagram: Three shapes](../diagrams/ev-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A single operation"]
 A --> B["A chain"]
 B --> C["A nested pair"]
```

</details>

