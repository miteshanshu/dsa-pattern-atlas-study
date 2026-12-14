[Trees](../README.md) | [Repository root](../../README.md)

# Three questions about the edges

| | Boundary | Right view | Bottom left |
| --- | --- | --- | --- |
| Returns | the outline | one per depth | one value |
| Walks | three parts | right first | left first |
| Depth | any | every level | the last |
| Cost | the nodes | the nodes | the nodes |

## What stays the same

All three read the edges of a tree rather than its middle, and all three cost one visit per node in the worst case. The [ledger](../worked-examples/bnd-ledger.md) walks one tree through the boundary.

## What changes

The boundary needs all three parts and the order between them. The right view needs only the last node met at each depth, and the bottom left needs only the first node of the deepest row, so each is one walk with a single rule.

![Diagram: three edge questions](../diagrams/bnd-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The boundary walks three parts] --> B[The right view takes one per depth]
  B --> C[The bottom left takes one per tree]
  C --> D[All three read the edges]
```

</details>
