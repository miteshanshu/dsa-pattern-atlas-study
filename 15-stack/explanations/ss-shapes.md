[Stack](../README.md) | [Repository root](../../README.md)

# The three price shapes

## Why the shapes matter

The stack costs one push per day and at most one pop per day, and the shape of the prices decides when the pops fall and how tall the stack gets. Reading the shape is how the linear claim becomes something visible on a small array.

## A rising run

Ten, twenty, thirty, forty, fifty. Every price is above the top, so every waiting day is popped and its span added.

- Four pops over five days.
- The spans are one, two, three, four and five, so each day reaches back to the start.
- One day is left waiting at the end, the last one.
- The stack never holds more than one pair.

## A falling run

Fifty, forty, thirty, twenty, ten. Every price is below the top, so nothing is popped and every span is one.

- No pops at all.
- The stack grows to the length of the array, which is the worst case for space.
- All five days are left waiting at the end.

## A run of equal prices

Thirty, thirty, thirty. Each price is at or below the one before it, so each pops the one before and adds its span.

- Two pops over three days.
- The spans are one, two and three, so an equal price still reaches back over the run.
- One pair is left waiting, holding the whole run.

![Diagram: Rising prices pop all](../diagrams/ss-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rising prices pop all"]
 A --> B["Falling prices pop none"]
 B --> C["Equal prices chain"]
```

</details>

