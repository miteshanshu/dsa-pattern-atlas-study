[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What a Single-Bit Mask Is

## A mask built from a position

A mask with one bit is one shifted left by the position it names. Bit zero is one, bit three is eight, and bit thirty is a number just over a billion. The mask is built from the position alone, so it says which bit is being asked about without saying anything about the value it will be used on.

## Why the position counts from zero

- The lowest bit is the one worth one, and it is position zero because it is zero places above the bottom.
- A value's highest position is its width minus one, so a width of five has positions zero to four.
- Counting from zero is what makes one shifted by the position equal the mask for that bit.
- A position equal to the width is outside the value, which is why it is refused rather than answered clear.

## What a width of ones is

A mask of five ones is thirty-one, and it is built by shifting one by the width and taking one away. That mask has a different job from a single-bit mask: it keeps a whole value inside a width, where a single-bit mask keeps one bit and drops the rest.

The two are easy to confuse, so this row keeps them apart: the single-bit mask asks a question, and the width of ones keeps an answer.

## What the numbers say

- Bit zero is one, bit one is two, bit two is four, bit three is eight, bit four is sixteen.
- The mask of five bits is thirty-one, which is one less than thirty-two.
- A value of thirteen and the mask of bit three give eight, and the same value with the mask of bit four gives zero.

## Where it goes wrong

- Building the mask from the value instead of the position, so the question changes with the answer.
- Counting positions from one, which puts every mask one place too high.
- Forgetting that a width of thirty-one ones is a negative number when it is read as a signed integer, which is why the width is capped at thirty-one here.
- Treating a mask as a value and adding it, when the only operation this row needs is the and.

![Diagram: a position becomes a mask of one bit](../diagrams/kb-mask.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A position, counted from zero"]
 A --> B["One shifted to it"]
 B --> C["A mask of one bit"]
 C --> D["The mask names the question"]
```

</details>
