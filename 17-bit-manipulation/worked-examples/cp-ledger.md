[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: five to seven

## The range

Three numbers: five is `101`, six is `110` and seven is `111`.

## The shifts

- Five and seven shifted once are two and three.
- Shifted twice they are one and one, so the shared prefix is one.
- Shifted back twice, the answer is four, `100`.

## The AND itself

Five and six is `100`, and that and-ed with seven is still `100`, which is four. The walk reached it without touching six.

## What the counters say

The walk reports two steps, a shared part of one and a result of four, and the masking route reports the same three numbers. The oracle that ANDs the range agrees.

## The same walk on other ranges

- One value answers itself, with no shifts.
- One and two share nothing, so the answer is zero.
- Eight and nine share everything but the last bit, so the answer is eight.

![Diagram: two shifts, shared one, answer four](../diagrams/cp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Five to seven] --> B[Two shifts]
  B --> C[Shared high bits: one]
  C --> D[Shift back: four]
```

</details>
