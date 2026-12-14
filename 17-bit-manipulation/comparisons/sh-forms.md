[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Three Ways to Move a Value

## Multiplying and dividing

- A left shift is a multiplication by a power of two, and a right shift is a division by one.
- It says the value is a number, and it hides the width: nothing in a multiplication says that a high bit has left.
- It is the form to reach for when the question is about scale rather than about bits.

## Shifting inside a width

- The bits move, the width is applied as a mask, and the loss is counted.
- It says the value is a row of bits, and it names both the move and the truncation.
- It is the form this row's guide writes, and the one the tests check against the scaling form.

## Writing the bits out

- The value is turned into its run of bits over the width, and the run is moved as text.
- It is the slowest of the three and the only one that shows a reader what happened to each bit.
- It is the form to use when a move has to be explained rather than computed.

## Which is which

- The scaling form answers the value, and it is the shortest to write.
- The shift form answers the value and the loss, which is what a width needs.
- The written form answers what each bit did, which is what a lesson needs.

## What all three keep

All three agree on every value the row uses. On the lesson the chain gives `13 26 20 5 2` and the scaling oracle gives the same five results, with two bits lost across the four moves.

![Diagram: scale, shift, write out](../diagrams/sh-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Multiply by two"]
 A --> B["Shift the bits"]
 B --> C["Write the bits out"]
```

</details>
