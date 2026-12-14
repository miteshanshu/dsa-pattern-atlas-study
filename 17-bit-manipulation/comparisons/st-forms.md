[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two Ways to Set a Bit

## The two forms

- The or form: or the value with a mask of one bit, which turns that bit on whatever it was.
- The adding form: add the mask when the bit is clear, and add nothing when it is already set.

Both reach the same value, and the row picks the or because it needs no check and cannot overflow into a neighbour.

## What each form says

- The or form says the position is a bit, so the operation is a bit operation and the width is a width of bits.
- The adding form says the position is worth a number, so the operation is arithmetic on a value that happens to be a sum of powers of two.
- The first reads as a write to a bit, and the second reads as a sum that a reader has to work out.

## What each form costs

- The or form costs one shift to build the mask and one or, with no branch.
- The adding form costs one shift, one check and one add, so it is longer and it branches.
- Both are constant time, and neither needs memory.
- The adding form can carry into a position above the one it writes when the bit is already set, which is why it needs the check.

## Where they differ

- The or form is safe to repeat; the adding form without its check adds twice and changes the value.
- The or form cannot carry, because no position above the mask can change.
- On a width where the top bit is already one, the adding form would carry past the width while the or form stays inside it.
- The row keeps the adding form only as the oracle the tests compare against, which is where a different form belongs.

## What the row keeps

The row writes with the or and reads with the mask, and both practice problems ask about bits rather than adding them. The adding form appears in the tests as the independent answer, not as the answer itself.

![Diagram: or with a mask, add when clear](../diagrams/st-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to write"]
 A --> B["Or with a mask"]
 B --> C["Add the mask when clear"]
 C --> D["Both reach the same value"]
```

</details>
