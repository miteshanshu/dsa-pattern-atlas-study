[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What a Toggle Mask Is

## The mask the chapter keeps rebuilding

A toggle uses the mask every single-bit row uses: one shifted left by the position, so bit zero is one, bit three is eight and bit four is sixteen. The mask names the position, and the operation decides what happens to it: and asks, or sets, and with a complement clears, and XOR flips.

## Why XOR is the flipping operation

- The XOR answers one where the two sides differ, so a one in the mask turns that position over and a zero leaves it as it was.
- That is exactly a flip: a set bit becomes clear and a clear bit becomes set.
- It is also the reason a toggle is its own inverse, because applying the same mask twice returns the original bit.
- No other single operation does both directions, which is why the chapter's four single-bit rows use four different operations on the same mask.

## What the counters have to say

A set and a clear each have one direction, so a write that changed nothing is a repeat. A toggle always changes its bit, so a repeat is impossible and the counters instead say which way each flip went. That is why this row counts set-to-clear and clear-to-set rather than changed and unchanged.

## What the numbers say

- Bit zero is one, bit one is two, bit two is four, bit three is eight, bit four is sixteen.
- Thirteen XOR two is fifteen, thirteen XOR sixteen is twenty-nine and thirteen XOR eight is five.
- Thirteen XOR eight XOR eight is thirteen again, which is the inverse in one line.

## Where it goes wrong

- Building the mask from the value instead of the position, so the flip changes with the value.
- Counting positions from one, which flips the bit above the one that was meant.
- Using or to flip, which only ever sets, or and to flip, which only ever clears.
- Treating a toggle as a write that cannot repeat, when the same position twice is a repeat that returns the value.

![Diagram: a position, a mask, a xor, a flip](../diagrams/tg-mask.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A position"]
 A --> B["A mask with one bit"]
 B --> C["Xor with the value"]
 C --> D["That bit flips"]
```

</details>
