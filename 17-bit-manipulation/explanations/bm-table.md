[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# One Row per Pair of Bits

## What the table holds

The table holds four rows, one for each pair of bits, and three columns for the operations that take two bits. Every other fact in this chapter is a consequence of those twelve cells, which is why the row starts here rather than with a trick.

## Why four rows are enough

- Two bits have four possible pairs, and no pair is left out.
- An operation on whole values applies the same rule to every position independently, so a rule that holds for one pair holds for all of them.
- NOT takes one bit, so it needs two rows rather than four, and it is the swap of zero and one.

## What each column means

- AND answers one only where both bits are one, so it is the operation that keeps a position.
- OR answers one where either bit is one, so it is the operation that fills a position.
- XOR answers one where the bits differ, so it is the operation that flips a position and the one that detects a difference.

## What the numbers say

On the lesson AND with ten keeps one bit of twelve, OR with three fills two, and XOR with five flips two. The chain reads four steps and sixteen bits, because each step reads the whole width.

## Where it goes wrong

- Reading XOR as "either bit is one", which is OR and differs from XOR in the row where both are one.
- Applying NOT to a whole word and expecting a small answer, which is why the width has to be carried.
- Assuming AND of two numbers is their smaller one, which is true only when one number's bits sit inside the other's.
- Testing one operation on one pair and concluding it for every pair.

![Diagram: two bits make a row, four rows cover the pairs](../diagrams/bm-table.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two bits make a row"]
 A --> B["Four rows cover the pairs"]
 B --> C["The table is the rule"]
```

</details>
