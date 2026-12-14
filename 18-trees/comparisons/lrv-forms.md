[Trees](../README.md) | [Repository root](../../README.md)

# The two ways to read an edge

## Side by side

| Walk | Order | On the lesson tree |
| --- | --- | --- |
| Level walk | one level at a time | left 1, 2, 4 and right 1, 3, 6 |
| Depth first, left first | down the left side | left 1, 2, 4 |
| Depth first, right first | down the right side | right 1, 3, 6 |

## What separates them

All three visit every node once and answer with one value per level. The level walk knows a whole row at a time, so it can read either end of that row. The depth-first walk knows one path at a time, so it reads an edge only when it arrives there first, and the order of its two calls decides which edge.

## When to choose which

Choose the level walk when the question is about a row, such as an edge, a sum or a check on every value of a level. Choose the depth-first walk when the question is about a path, when the tree is deep and narrow, or when the walk already carries something down such as the largest value on the path.

![Diagram: two walks, one answer](../diagrams/lrv-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two walks over one tree] --> B[The level walk reads rows]
  B --> C[The depth walk reads edges]
  C --> D[Both give the same answers]
```

</details>
