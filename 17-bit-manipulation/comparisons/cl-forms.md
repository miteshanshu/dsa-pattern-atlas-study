[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two Ways to Clear a Bit

## The two forms

- The and form: and the value with the width's ones less the named bit, which drops that bit whatever it was.
- The subtracting form: take the mask away when the bit is set, and take nothing away when it is not.

Both reach the same value, and the row picks the and because it needs no check and cannot borrow from a neighbour.

## What each form says

- The and form says the position is a bit and the width is a row of bits, so the operation is a bit operation.
- The subtracting form says the position is worth a number, so the operation is arithmetic on a sum of powers of two.
- The first reads as a clear, and the second reads as a subtraction a reader has to work out.

## What each form costs

- The and form costs one shift, one complement inside the width and one and, with no branch.
- The subtracting form costs one shift, one check and one subtraction, so it is longer and it branches.
- Both are constant time, and neither needs memory.
- The subtracting form borrows into a higher position when the bit is not set, which is why it needs the check.

## Where they differ

- The and form is safe to repeat; the subtracting form without its check borrows and changes the value.
- The and form cannot borrow, because every position above the gap is already one in the mask.
- On a value whose top bit is set, the subtracting form could borrow past the width while the and form stays inside it.
- The row keeps the subtracting form only as the oracle the tests compare against.

## What the row keeps

The row clears with the and and writes with the or, and both practice problems ask about bits rather than subtracting them. The subtracting form appears in the tests as the independent answer, not as the answer itself.

![Diagram: and with a complement, or take the mask away](../diagrams/cl-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two ways to clear"]
 A --> B["And with a complement"]
 B --> C["Take the mask away"]
 C --> D["Both reach the same value"]
```

</details>
