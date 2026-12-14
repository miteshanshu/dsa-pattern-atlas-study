[Trees](../README.md) | [Repository root](../../README.md)

# Two tree tables side by side

| | Robber | Coins |
| --- | --- | --- |
| Table | two numbers | one number |
| Meaning | taken, skipped | surplus or shortfall |
| Combines with | both entries | absolute values |
| Why | a choice at each node | a flow across edges |

## What stays the same

Both are postorder walks that return a fact per subtree and combine it at the parent, so each node is solved once. The [ledger](../worked-examples/tdp-ledger.md) walks one tree through both.

## What changes

The robber's question is a choice, so the table has to carry both outcomes and the parent picks. The coin question is a flow, so one signed number carries everything and only its absolute value is added to the count.

![Diagram: two tables, one shape](../diagrams/tdp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The robber's table has two numbers] --> B[The coin count carries one]
  B --> C[Both are postorder tables]
  C --> D[Both answer in one pass]
```

</details>
