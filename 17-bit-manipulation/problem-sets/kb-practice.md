[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: Powers of Four and Gaps Between Ones

## What the two problems ask

- 342, Power of Four, gives an integer and asks whether it is four raised to a whole power.
- 868, Binary Gap, gives a positive integer and asks for the longest distance between two neighbouring set bits.

Both are answered by asking about one position at a time, which is what this row teaches.

## Why they belong to this row

- In 342 a power of four is a value with exactly one bit, sitting at an even position, so the answer is two masks and two ands.
- In 868 the positions are asked in order and each set bit is remembered, so the answer is a walk over positions.
- Neither needs a table of positions, and both are answered without moving the value.

## How to approach 342

- A power of four is a power of two, so first ask whether the value has exactly one bit.
- That one bit has to sit at an even position, so ask whether the value shares any bit with the even places.
- Answer true only when both hold, and answer false for zero and for negative numbers, which are not powers of four.

## How to approach 868

- Ask about each position from zero up to the value's width.
- Remember the last position that answered set, and the longest distance seen so far.
- Answer the longest distance, and answer zero when fewer than two bits were set.
- Refuse zero and negative numbers, which have no set bits to measure between.

## What the tests check

- All three official examples of 342, which answer true, false and true.
- Zero and a negative number, which answer false, one and four, which answer true, and eight and two, which answer false.
- The largest power of four and the largest integer, which answer true and false.
- The agreement of 342 with a division by four on five hundred random numbers.
- All three official examples of 868, which answer 2, 0 and 2.
- One and two, which answer 0, three and six, which answer 1, and a value with a gap of twenty-nine.
- Zero and a negative number, refused.
- The agreement of 868 with a written-out bit string on five hundred random numbers.

## What to say about the cost

- 342 costs two ands and two comparisons, whatever the number.
- 868 costs one pass over the value's positions, which is at most thirty-one steps.
- Neither keeps a table, and neither moves the value.

![Diagram: a power of four, a gap, both by mask](../diagrams/kb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A power of four"]
 A --> B["One bit, at an even place"]
 B --> C["A gap between two ones"]
 C --> D["Both read by a mask"]
```

</details>
