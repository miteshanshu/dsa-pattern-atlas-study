[Stack](../README.md) | [Repository root](../../README.md)

# The three encoding shapes

## Why the shapes matter

The parser reads every character once whatever the encoding is, but the shape decides how deep the stack goes and how many repetitions happen.

## Plain text

Three letters and no brackets.

- No pushes and no pops, because no frame is ever opened.
- The answer is the input, and the stack is never used.

## Nesting

Three of a, then two of c, all inside one bracket.

- Two pushes and two pops, because the inner bracket opens inside the outer one.
- The inner repeat happens first, so the outer count multiplies a string that is already expanded.
- The answer is six c in the right places, not two.

## Side by side

Three of a, then two of b c, with nothing around them.

- Two pushes and two pops, but the second frame opens after the first one closed.
- The stack never holds more than one frame.
- The answer is the two expansions joined in order.

## What the shapes share

The pushes equal the pops in all three, and the reads are the length of the encoding. The depth of the stack is the depth of the nesting, so a flat encoding uses one frame at a time and a nested one uses as many frames as there are brackets open.

![Diagram: Three shapes](../diagrams/dc-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain text passes through"]
 A --> B["Nesting repeats inside first"]
 B --> C["Two frames side by side"]
```

</details>

