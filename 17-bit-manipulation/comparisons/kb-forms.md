[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Three Ways to Ask About One Bit

## The three forms

- The mask form: and the value with a mask of one bit, and test the answer against zero.
- The shift form: shift the value right by the position, and test its low bit.
- The arithmetic form: divide the value by a power of two, and test the remainder.

All three answer the same question, and the row picks the first because it is the only one that leaves the value and the position both intact.

## What each form says

- The mask form says which bit is being asked about in the mask, so a reader can see the position without tracing the code.
- The shift form says how far the value moved, and the position survives only as the size of the move.
- The arithmetic form says the value was divided, and the bit survives only as a remainder.
- The first reads as a question about a bit, and the other two read as operations on a number.

## What each form costs

- The mask form costs one shift to build the mask, one and, and one comparison.
- The shift form costs one shift and one comparison, but the shifted value cannot be used for anything else without a second shift back.
- The arithmetic form costs one division, which is the slowest of the three on most machines even though the answer is the same.
- None of them needs memory, and all three are constant time.

## Where they disagree

- On a negative value the shift form depends on whether the shift fills with zeros or with the sign, and the mask form does not.
- The arithmetic form on a negative value answers a negative remainder in some languages, which is a different answer for the same question.
- A position of thirty-one is expressible as a mask of ones but not as a mask of one bit in a signed integer, which is why the row caps the position at thirty.
- The mask form refuses a position outside the width, and the other two quietly answer zero.

## What the row keeps

The row keeps the mask form for the walk and for the guide, and both practice problems read bits with it. The other two appear only as the slower checks the tests compare against, which is where a different form belongs: as evidence that the answer is right, not as the answer itself.

![Diagram: three ways, one answer](../diagrams/kb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to ask"]
 A --> B["And with a mask"]
 B --> C["Shift the value down"]
 C --> D["Divide by a power of two"]
 D --> E["All three answer alike"]
```

</details>
