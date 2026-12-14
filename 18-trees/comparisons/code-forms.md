[Trees](../README.md) | [Repository root](../../README.md)

# Three ways to write a tree out

## The forms

The same tree has three codes, and they differ in what a reader needs besides the values.

| Form | What a reader needs | Tokens for five values |
| --- | --- | --- |
| Depth-first | One token per step | Eleven |
| Level order | Two tokens per waiting node | Eleven |
| Search-tree preorder | Bounds, no markers | Five |

## Depth-first

The writer emits a value or a marker at every place, so the reader follows one token at a time. The text is exactly twice the nodes plus one, whatever the shape, which makes it the most predictable of the three.

## Level order

The writer emits a row at a time and drops the markers at the end, so the text is shorter for trees that lean to the left. The reader has to keep a queue of nodes waiting for children, and it consumes two tokens per node rather than one.

## Search-tree preorder

A search tree's preorder is enough on its own, because every value below a node is bounded by the values above it. The reader carries the bounds down and rebuilds the tree without a marker, which makes the text as short as the list of values.

## Which to choose

The depth-first code is the default, because it needs nothing but the text. The level code is worth writing when the text has to be short and the tree is wide rather than deep. The search-tree form is worth writing when the ordering is guaranteed, since it halves the text.

![Diagram: three codes](../diagrams/code-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Depth-first: one token per step] --> B[Level: two per waiting node]
  B --> C[Search tree: bounds instead of markers]
  C --> D[Shortest text of the three]
```

</details>
