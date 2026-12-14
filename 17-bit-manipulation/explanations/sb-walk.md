[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# The walk, step by step

## Thirteen

Thirteen is `1101`, with three set bits, so it has eight submasks. The walk visits thirteen, twelve, nine, eight, five, four, one and zero.

## Why each step stays inside

- Thirteen minus one is twelve, which is still inside the mask.
- Twelve minus one is eleven, and eleven and-ed with thirteen is nine, because bit one is not in the mask.
- Nine minus one is eight.
- Eight minus one is seven, and seven and-ed with thirteen is five.
- The walk finishes at zero, which is the empty submask.

## What the counters say

The counters report eight submasks, eight steps and three bits. The step count equals the submask count because each visit is one step, and the submask count is two to the number of set bits, not two to the width.

## Where it goes wrong

- Counting the width instead of the set bits when predicting the number of submasks.
- Forgetting the final zero, which is a valid submask.
- Writing the step as a plain decrement, which leaves the mask.

![Diagram: thirteen down to zero](../diagrams/sb-walk.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sub is thirteen] --> B[Twelve, nine, eight]
  B --> C[Five, four, one]
  C --> D[Zero ends the walk]
```

</details>
