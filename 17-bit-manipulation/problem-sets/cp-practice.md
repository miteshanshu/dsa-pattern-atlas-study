[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: a range, and a growing width

Two problems, both Medium, both free, neither used earlier in this repository.

## 201. Bitwise AND of Numbers Range

[Solution](../solutions/bitwise-and-of-numbers-range-201.md)

The AND of every value between two ends, which is the row's own route. The official examples answer four, zero and zero, the last of them for a range that spans every value a 32-bit integer holds.

## 1680. Concatenation of Consecutive Binary Numbers

[Solution](../solutions/concatenation-of-consecutive-binary-numbers-1680.md)

The number formed by writing one to n in binary and reading the result, modulo a prime. Each value is shifted in by its own width, so the answer grows a bit at a time in the same way the range route strips bits a bit at a time. The official examples answer one, twenty-seven and five hundred and five million.

## How to work them

- For 201, write the bits of five, six and seven and say which bit the AND clears.
- For 1680, write the concatenation of one to four by hand and check the answer.
- Then read both solutions and say where each one changes its width.

![Diagram: the practice route](../diagrams/cp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[201 AND of a range]
  B --> C[1680 Concatenated binary]
  C --> D[Both read bit positions]
```

</details>
