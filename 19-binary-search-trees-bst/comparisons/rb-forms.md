[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Rebuild, rotate or insert in order

## Three ways to make a tree balanced

| Reading | What it keeps | What it costs |
| --- | --- | --- |
| Rebuild from the order | the values | the whole order in space |
| Rotations | the nodes | the links on the path |
| Insert in a better order | nothing | the order of insertion |

All three produce a balanced search tree of the same values, and only the first two are useful on a tree that already exists.

## What separates them

The rebuild replaces every node, so it costs the tree in space and one pass in time. The rotation reading keeps every node and changes only the links that have to move, so it costs nothing extra in space and more in the number of steps. Inserting the values again in a better order is the third answer, and it is the one to avoid on a tree that exists: it allocates everything and it needs the order first, which is exactly what the rebuild already has.

## Where each one is the wrong tool

- The rebuild is the wrong tool when the tree must stay in place or is too large to copy.
- Rotations are the wrong tool when the answer only has to be balanced and the shorter argument matters more than the memory.
- Reinsertion is the wrong tool on an existing tree, because it is the rebuild with an extra search on every value.

## The pair with the previous row

The row before this one builds a balanced tree from a sorted array, and this row reaches that same array by reading a tree in order. The two fit together: whatever produced the shape, the order is one walk away and the rebuild is one recursion away.

![Diagram: the three ways to balance](../diagrams/rb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Rebuild from the order] --> B[Rotate the existing links]
  B --> C[Insert the values in a better order]
  C --> D[All three balance the same values]
  D --> E[Only the first two keep an existing tree usable]
```

</details>

## Where to read next

- [Why the order is the part worth keeping](../explanations/rb-order.md)
- [The ledger of this row](../worked-examples/rb-ledger.md)
- [The row that teaches the rebuild](../notes/18-balance-bst.md)
