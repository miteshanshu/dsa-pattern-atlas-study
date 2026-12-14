[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: mask thirteen

## The mask

Thirteen is `1101`: bits zero, two and three are set, and bit one is not.

## The walk

- Sub thirteen, used as it is.
- Subtract one: twelve, still inside.
- Subtract one and mask: eleven and thirteen is nine.
- Subtract one and mask: eight.
- Subtract one and mask: five.
- Subtract one and mask: four.
- Subtract one and mask: one.
- Subtract one and mask: zero, which ends the walk.

Eight submasks, eight steps, three set bits.

## What the counters say

The counters report eight submasks, eight steps and three bits, and the oracle that takes or skips each set bit reaches the same eight values. The walk descends and the oracle ascends, which is why the tests compare them sorted.

## The same walk on other masks

- Mask zero has one submask, itself, and the walk ends immediately.
- Mask eight has two, eight and zero.
- Mask fifteen has sixteen, from fifteen down to zero, because all four bits are set.

![Diagram: eight submasks, eight steps](../diagrams/sb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Mask thirteen] --> B[Three bits]
  B --> C[Eight submasks]
  C --> D[Eight steps]
  D --> E[Last one is zero]
```

</details>
