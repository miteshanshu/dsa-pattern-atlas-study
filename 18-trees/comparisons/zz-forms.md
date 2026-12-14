[Trees](../README.md) | [Repository root](../../README.md)

# The two zigzag forms side by side

| | Flip form | Front insert |
| --- | --- | --- |
| Walk | level by level | depth first |
| Container | one queue | one list per level |
| Turning | reverse the odd level | add at the front |
| Cost | linear, one reversal per odd level | linear, one insert per odd value |

## What stays the same

Both forms visit every node once and both produce the same alternating lists, which is why a check that runs both and compares is the cheapest test of either. The [ledger](../worked-examples/zz-ledger.md) walks the lesson tree through both.

## What changes

The flip form keeps the queue and pays for a reversal. The front insert form drops the queue and pays for the front inserts. On a tree whose widest level is large, the flip form's queue is the larger cost; on a chain, both are trivial and the difference is only which counter moves.

![Diagram: two forms, one answer](../diagrams/zz-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The queue form reads a level then flips it] --> B[The depth form builds each level in place]
  B --> C[Odd levels take their values at the front]
  C --> D[So no level is ever reversed]
  D --> E[Both give the same lists]
```

</details>
