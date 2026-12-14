[Trees](../README.md) | [Repository root](../../README.md)

# The two checks on two subtrees

## Side by side

| Check | Pairing | On the mirror tree |
| --- | --- | --- |
| Same tree | left with left | true only if both sides are equal |
| Mirror | left with right | true when the sides are reflections |
| Flip equivalent | either pairing | true after any number of swaps |

## What separates them

All three walk two trees together and compare values. The same-tree check keeps the sides aligned, the mirror check crosses them at every level, and the flip check tries the aligned and the crossed pairing at each node, because a flip may be applied at some nodes and not others.

## When to choose which

Choose the same-tree check when the question is whether two trees are equal, as in the next row. Choose the mirror check when one tree must be its own reflection. Choose the flip check when the question allows swaps anywhere, which is the practice problem of this row.

![Diagram: left with left, or left with right](../diagrams/sym-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Same tree check] --> B[Left against left]
  B --> C[Mirror check]
  C --> D[Left against right]
```

</details>
