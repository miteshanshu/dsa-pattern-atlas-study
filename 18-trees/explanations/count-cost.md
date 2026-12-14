[Trees](../README.md) | [Repository root](../../README.md)

# What a height count costs

## The two loops

The walk visits at most one node per level, so the number of visits is the height. Each visit reads two heights, and a height reading follows one left spine, so each reading costs the height. The time is therefore the height squared, which on a complete tree of `n` nodes is about the logarithm of `n` squared.

## Against a plain walk

A walk over every node is linear in `n` and needs nothing but a counter. The height count is better only when the tree is large: for a thousand nodes the height is ten, so the count takes about a hundred steps against a thousand.

## Space

The recursion holds one path, so the extra space is the height. The plain walk holds the same path, so neither form wins on space.

## The lesson's numbers

The six-node tree takes three visits, a perfect seven-node tree takes three, and a twelve-node tree takes four. A plain walk over the same trees visits six, seven and twelve nodes. The gap grows with the size of the tree, which is the whole reason the technique exists.

## When it does not apply

On a tree that is not complete neither subtree need be perfect, so the shortcut is wrong and the answer has to come from a plain walk. The completeness verdict in the same engine is what tells the two cases apart.

![Diagram: what a count costs](../diagrams/count-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Visits equal the height] --> B[Each visit reads two heights]
  B --> C[Height squared in all]
  C --> D[Better than a plain walk when large]
```

</details>
