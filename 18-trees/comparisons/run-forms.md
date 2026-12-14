[Trees](../README.md) | [Repository root](../../README.md)

# Three carried states side by side

| | Sum | Mask | Bounds |
| --- | --- | --- | --- |
| Carries | a total | odd digits | low and high |
| Reads | one compare | bit count | one gap |
| Costs | one add | one flip | two compares |
| Grows with | the values | nine bits | the values |

## What stays the same

All three travel down the same walk, each child receives the parent's state with its own value applied, and a leaf is where the state is read. The [ledger](../worked-examples/run-ledger.md) walks one tree through them.

## What changes

The sum and the bounds are arithmetic on the values, so they grow with the numbers in the tree. The mask is a record of parity, so it stays inside nine bits whatever the values are.

![Diagram: three carried states](../diagrams/run-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The sum compares] --> B[The mask remembers parity]
  B --> C[The pair remembers bounds]
  C --> D[All three travel down]
```

</details>
