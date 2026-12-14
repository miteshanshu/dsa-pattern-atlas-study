[Stack](../README.md) | [Repository root](../../README.md)

# The three array shapes

## Why the shapes matter

The stack's cost is one push per position and at most one pop per position, and the shape of the array decides when the pops fall. Reading the shape is how the linear claim becomes something you can see on a small array.

## A rising array

One, three, five, seven, nine. Every arrival is greater than the top, so nothing is popped and the top answers it.

- No pops at all.
- Every position after the first is answered at the position before it.
- The stack grows to the length of the array, which is the worst case for space.

## A falling array

Nine, seven, five, three, one. Every arrival is smaller than the top, so the top is popped and the arrival waits alone.

- Four pops over five positions, one at each position after the first.
- No position is answered, because nothing to its left is smaller.
- The stack never holds more than one value.

## A run of equal values

Four, four, four. Each arrival pops the one before it, because an equal value is not smaller, so only the last position stays on the stack and none is answered.

- Two pops over three positions.
- The answers are all nothing.
- The comparison is what decides this case, and greater than or equal is the right one here.

![Diagram: Rising values pop nothing](../diagrams/ps-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rising values pop nothing"]
 A --> B["Falling values pop everything"]
 B --> C["Equal values pop the top"]
```

</details>

