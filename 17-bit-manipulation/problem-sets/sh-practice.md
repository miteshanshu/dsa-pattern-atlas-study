[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: Flips and Alternation

## What the two problems ask

- 2220, Minimum Bit Flips to Convert Number, gives two numbers and asks for the fewest single-bit flips that turn one into the other.
- 693, Binary Number with Alternating Bits, gives a positive number and asks whether every pair of adjacent bits differs.

Both are answered by reading a value one bit at a time with a right shift, which is what this row teaches.

## Why they belong to this row

- In 2220 the differing positions are the ones where XOR answers one, and the count is read by shifting the result right and adding its low bit.
- In 693 the bits are read from the low end, and each one is compared with the one before it, which is a shift and a mask per step.
- Neither needs a table of positions, and both stop as soon as the value is empty.

## How to approach 2220

- XOR the two numbers, which leaves a one in every position that differs.
- Shift the result right one place at a time and add its low bit to a count.
- Stop when the value is empty, and answer the count.

## How to approach 693

- Read the low bit, then shift right and read the next one.
- Compare each bit with the one before it, and answer false the moment they are equal.
- Answer true when the value is empty, and refuse a number below one.

## What the tests check

- Both official examples of 2220, which answer 3 and 3.
- Equal numbers, which answer 0, a zero against a one, which answers 1, and a zero against five ones, which answers 5.
- A negative number on either side, refused.
- The agreement of 2220 with a shift and compare count on five hundred random pairs.
- All three official examples of 693, which answer true, false and false.
- One, two and ten, which alternate, and three, which does not.
- Zero and a negative number, refused.
- The agreement of 693 with a written-out bit string on five hundred random numbers.

## What to say about the cost

- 2220 costs one pass over the wider of the two numbers, which is at most thirty steps.
- 693 costs one pass over the number's own bits, and stops at the first repeat.
- Neither keeps a table, and neither reads a bit twice.

![Diagram: 2220 flips, 693 compares](../diagrams/sh-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2220 flips the differences"]
 A --> B["693 checks neighbours"]
 B --> C["Both read one shift"]
```

</details>
