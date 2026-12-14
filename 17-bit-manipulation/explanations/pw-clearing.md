[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Clearing the lowest set bit

## What the step does

One less than a value turns its lowest set bit into a zero and every bit below it into ones. The and of the value with one less than itself therefore keeps every bit above that lowest one and clears the lowest one. One step removes exactly one one, so counting the steps until the value is empty counts the ones.

## Thirteen, step by step

- Thirteen is `1101`, and one less is `1100`, so the and is `1100`.
- Twelve's one less is `1011`, so the and is `1000`.
- Eight's one less is `0111`, so the and is `0000`.
- Three steps, so three ones.

For a power of two the first step already reaches zero, so the cost is one step. That is why the same step is both the count of ones and the check for a power: a power is the value whose first step empties it.

## Where it goes wrong

- Writing the step as the value minus one, which does not clear anything.
- Counting the loop's last comparison as a step, which adds one.
- Looping while the value is not zero without clearing, which never ends.

![Diagram: thirteen cleared three times](../diagrams/pw-clearing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Thirteen 1101] --> B[And with twelve]
  B --> C[Twelve 1100]
  C --> D[And with eleven]
  D --> E[Eight 1000]
  E --> F[And with seven]
  F --> G[Zero, three steps]
```

</details>
