[Trees](../README.md) | [Repository root](../../README.md)

# Diameter and maximum sum side by side

| | Diameter | Max sum |
| --- | --- | --- |
| Counts | edges | values |
| Upward | larger height | larger gain |
| Clamp | none | negatives to zero |
| Answer | best pair | best total |

## What stays the same

Both are one postorder pass, both return a single number upward, and both keep a candidate at every node, so a check that runs one against the other costs nothing. The [ledger](../worked-examples/diam-ledger.md) walks the lesson tree through both.

## What changes

The diameter's numbers are heights, which are never negative, so nothing needs clamping. The sum's numbers can be negative, and a branch that loses value must be dropped before it is offered upward, which is why the second form has a clamp the first does not need.

![Diagram: one pass, two questions](../diagrams/diam-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The diameter counts edges] --> B[The maximum sum counts values]
  B --> C[Both use one postorder pass]
  C --> D[Only the number kept on the way up differs]
```

</details>
