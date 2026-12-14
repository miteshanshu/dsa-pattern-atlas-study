[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Encoding a position

## The walk

Take position five, which is `101`. Shift it down one place: `10`, which is two. Xor the two: five against two gives seven, `111`. So the fifth code is seven, and the sequence for three bits confirms it at index five.

## Why the xor gives one bit of change

The half of a position is the same bits moved down one place, so bit `k` of the half is bit `k+1` of the position. The xor therefore pairs every bit with its neighbour and answers one exactly where they differ, which is the boundary of the position's bits. Moving from one position to the next changes that boundary in one place, so the codes step one bit at a time.

## What the counters say

The sequence for three bits is `[0, 1, 3, 2, 6, 7, 5, 4]`, the build reports eight values and seven neighbours that differ by one bit, and encoding five gives seven while decoding seven gives five again. The oracle that builds the sequence by reflection matches the formula at every width up to ten bits.

## Where it goes wrong

- Shifting up, which pairs each bit with the one below and reverses the order of the sequence.
- Shifting by more than one place, which makes neighbouring codes differ in more than one bit.
- Reading the code as the position, which is the other direction and needs the fold.

![Diagram: five becomes seven](../diagrams/gc-encode.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Five is one zero one] --> B[Shift it down one: two]
  B --> C[Xor: five becomes seven]
  C --> D[Seven is the fifth code]
```

</details>
