[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Shifting both ends together

## The walk

Start with five and seven. Shift both right one place: two and three. Shift both right again: one and one. They agree, so the shared prefix is one, and the walk took two shifts.

## Shifting back

The shared prefix sits two places higher in the original numbers, so the answer is one shifted left twice, which is four. That is the AND of five, six and seven, because six is `110` and its middle bit is cleared.

## What the counters say

The walk reports two steps, a shared part of one and a result of four. The steps are the number of shifts, which is also the number of low bits that differ between the two ends.

## Where it goes wrong

- Shifting until one end reaches zero, which overshoots the shared prefix.
- Shifting back by a different count than the number of shifts.
- Treating the shared prefix as the answer without restoring its place.

![Diagram: five and seven meeting at one](../diagrams/cp-shift.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Five is one zero one] --> B[Seven is one one one]
  B --> C[Shift both: two and three]
  C --> D[Shift both: one and one]
  D --> E[Shift back twice: four]
```

</details>
