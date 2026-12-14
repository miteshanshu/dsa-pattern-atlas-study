[Stack](../README.md) | [Repository root](../../README.md)

# The three bar shapes

## Why the shapes matter

The stack costs one push per bar and at most one pop, whatever the bars are, but the shape decides whether any basin closes and how deep the water gets.

## A rising run

One, two, three. Every bar is taller than the one before it, so each arrival pops the bar below, but a floor with no left wall holds nothing.

- Two pops, both with an empty stack underneath.
- Water zero, because nothing is ever enclosed.
- The stack never holds more than one bar.

## A falling run

Three, two, one. No bar is taller than the one before it, so nothing ever closes.

- No pops at all.
- Water zero, because the only walls are on the left.
- The stack grows to the length, which is the worst case for space.

## A valley

Three, zero, three. The zero is the floor, the first three is the left wall and the second three is the right wall.

- One pop, of the floor.
- Water three, which is the width of one cell times the depth of three.
- The walls are equal, so the lower wall is either one and the depth is the same.

## What the shapes share

Every bar is pushed exactly once in all three, and the pops never exceed the pushes. A reader who predicts the water from the shape is reading the right thing here, unlike the matrix row, where the counts came from the cells and the shape only moved the areas.

![Diagram: Rising holds nothing](../diagrams/tr-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rising holds nothing"]
 A --> B["Falling holds nothing"]
 B --> C["A valley fills"]
```

</details>

