[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two Ways to Flip a Bit

## The two forms

- The XOR form: XOR the value with a mask of one bit, which flips that bit whatever it was.
- The adding and subtracting form: add the mask when the bit is clear and take it away when it is set.

Both reach the same value, and the row picks the XOR because it needs no check and cannot carry or borrow.

## What each form says

- The XOR form says the position is a bit and the flip is one operation, so it reads as a toggle.
- The adding form says the position is worth a number, so it reads as a sum that a reader has to work out.
- The first reads as a flip, and the second reads as two operations chosen by a condition.

## What each form costs

- The XOR form costs one shift to build the mask and one XOR, with no branch.
- The adding form costs one shift, one check and one add or subtraction, so it is longer and it branches.
- Both are constant time, and neither needs memory.
- The adding form needs its check on every flip, because adding to a set bit carries and subtracting from a clear one borrows.

## Where they differ

- The XOR form is one instruction whatever the bit was; the adding form is two instructions chosen by a condition.
- The XOR form cannot carry or borrow, because no position above the mask can change.
- On a value whose top bit is set, the adding form could carry past the width while the XOR form stays inside it.
- The row keeps the adding form only as the oracle the tests compare against.

## What the row keeps

The row flips with the XOR and reuses the XOR guide, and both practice problems cancel by XOR rather than adding. The adding form appears in the tests as the independent answer, not as the answer itself.

![Diagram: xor with a mask, or add and take away](../diagrams/tg-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two ways to flip"]
 A --> B["Xor with a mask"]
 B --> C["Add or take the mask"]
 C --> D["Both reach the same value"]
```

</details>
