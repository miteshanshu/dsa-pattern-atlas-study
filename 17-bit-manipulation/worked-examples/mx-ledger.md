[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: three, ten, five, twenty five, two, eight

## The values

Six values under thirty-two, so five bits matter and the rest are zero for all of them.

## The greedy

- The answer starts at zero.
- At each bit from the top, the prefixes are collected and the wanted prefix is tested against them.
- The pair that wins is five and twenty-five, whose XOR is twenty-eight, `11100`.

## The trie

- Every value is inserted from the top bit down.
- Every value is then asked for its best partner, and twenty-five's answer is three, whose XOR is also twenty-eight.

## What the counters say

The greedy reports one hundred and eighty-six steps, the trie three hundred and seventy-two, both over thirty-one bits, and both answer twenty-eight. The pair-comparing oracle reaches the same twenty-eight.

## The same search on other arrays

- One value answers zero, because it has no partner but itself.
- Equal values answer zero.
- Zero and four thousand and ninety-five answer all ones, because every bit differs.

![Diagram: both routes answer twenty-eight](../diagrams/mx-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Six values] --> B[Greedy steps one hundred eighty six]
  B --> C[Trie steps three hundred seventy two]
  C --> D[Both answer twenty eight]
```

</details>
