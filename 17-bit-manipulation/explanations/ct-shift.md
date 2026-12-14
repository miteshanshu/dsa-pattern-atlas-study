[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Counting by Shifting

## The count the chapter already had

Reading the low bit and shifting the value down is the count every earlier row was already able to write: one and for the bit, one shift to move the next bit into place, and a stop when the value is empty. It costs one step per position up to the highest set bit, which is the width of the value rather than the number of ones.

## What it reads

- The low bit decides whether to add one to the count.
- The shift moves every bit down one place, so the next position becomes the low bit.
- The loop stops when the value is empty, which is when there is no bit left to read.
- The counters read one step per position, so the steps are the width of the value.

## What it costs and when to use it

- One step per position, so a value of one high bit costs thirty-one steps.
- It is the simplest count to read and the one a reader can check by hand.
- It is also the only count that says how wide the value is, because its steps are the width.
- The row keeps it as the baseline the other two counts are checked against.

## What the numbers say

- Thirteen is `01101` and the count reads four positions, answering three ones.
- Thirty-one is `11111` and the count reads five positions, answering five ones.
- A single bit at position thirty is one one and thirty-one positions.

## Where it goes wrong

- Shifting a signed value with a sign fill, which never empties and loops for ever.
- Counting the position rather than the bit, so the count becomes the width.
- Reading a negative value, whose high bits are all ones and would answer the word's width.
- Forgetting that the steps are the width and reporting them as the number of ones.

![Diagram: read the low bit, shift, one step per position](../diagrams/ct-shift.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the low bit"]
 A --> B["Shift the value down"]
 B --> C["One step per position"]
 C --> D["Up to the width"]
```

</details>
