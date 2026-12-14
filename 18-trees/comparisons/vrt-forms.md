[Trees](../README.md) | [Repository root](../../README.md)

# Three questions about a node's place

| | Columns | Width | Complete |
| --- | --- | --- | --- |
| Carries | a column | a position | a queue slot |
| Reads | every value | two ends | the first gap |
| Answers | a list per column | one number | one verdict |
| Cost | the nodes | the nodes | the nodes |

## What stays the same

All three walk level by level and carry a position with each node, so each costs one visit per node. The [ledger](../worked-examples/vrt-ledger.md) walks one tree through the columns.

## What changes

The column walk keeps every value and groups them. The width question keeps only the first and last position of each level. The completeness question keeps only whether a gap has been seen, so its state is a single flag.

![Diagram: three position questions](../diagrams/vrt-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Columns group the values] --> B[Width measures between two ends]
  B --> C[Completeness looks for a gap]
  C --> D[All three carry a position]
```

</details>
