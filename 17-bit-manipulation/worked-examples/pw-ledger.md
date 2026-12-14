[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: sixteen over five bits

## The value

Sixteen is `10000` over five bits: one one at the highest position and four zeros below it.

## Three counts

- Clearing the lowest set bit: one step, and the value is empty. One one.
- Shifting and counting: five steps, because the loop shifts until the value is empty. One one.
- The built-in count: no steps. One one.

The oracle reads the written-out string `10000` and finds one one, so it agrees with all three.

## What the counters say

The three forms agree on the answer and disagree on the cost: one step, five steps and none. A power of two is the best case for the clearing form and the worst case for the shift form, because there is nothing to clear and everything to shift.

## The same check on other values

- Three is `11`, so the clearing step reaches `10` and then `00`: two steps, two ones, not a power.
- Zero has no ones, so the clearing form takes no steps and is not a power.
- One is `1`, so the clearing form takes one step and one is a power.

![Diagram: sixteen counted three ways](../diagrams/pw-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sixteen over five bits] --> B[Clearing: one step]
  B --> C[Shifting: five steps]
  C --> D[Built in: no steps]
  D --> E[One one]
  E --> F[Oracle: a power]
```

</details>
