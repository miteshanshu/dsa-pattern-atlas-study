[Trees](../README.md) | [Repository root](../../README.md)

# The three readings of one distance walk

## Side by side

| Reading | Rule | On the lesson tree |
| --- | --- | --- |
| Top view | first value wins | 4, 2, 1, 3, 6 |
| Bottom view | last value wins | 4, 2, 5, 3, 6 |
| Column listing | every value kept | 4, 2, 1 5, 3, 6 |

## What separates them

All three carry the same distance beside each node in the same queue, so the walk, the visits and the distance range are identical. Only the rule for writing the map changes: the top view writes when a distance is new, the bottom view writes every time, and the column listing keeps a list per distance and sorts it by depth.

## When to choose which

Choose the bottom view when the question is what is visible from below, which is the deepest node at each distance. Choose the top view when the question is what is visible from above. Choose the column listing when the question is every node in a column, as in the [vertical order row](../notes/17-vertical-order-traversal.md), or when a tie inside a column has to be broken by value.

![Diagram: the two views differ by one rule](../diagrams/btm-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One distance walk] --> B[First value wins: top view]
  B --> C[Last value wins: bottom view]
  C --> D[The two differ by one rule]
```

</details>
