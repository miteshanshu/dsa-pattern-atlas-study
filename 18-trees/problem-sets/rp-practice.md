[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the two forms

## Two problems, one idea

Both problems are about rewriting references rather than reading values, which is why they belong to the row that fixes what a reference is.

- [226, Invert Binary Tree](../solutions/invert-binary-tree-226.md) swaps the two references of every node, so the tree becomes its own mirror.
- [617, Merge Two Binary Trees](../solutions/merge-two-binary-trees-617.md) adds the values where both trees have a node and keeps the node where only one does.

## How to work them

For 226, the walk visits every node and exchanges its two references. The order does not matter for the answer, because the swaps are independent of one another, which is why the recursion can invert the children first or last. A node with no children is unchanged, and the empty tree stays empty.

For 617, the walk descends both trees at once. Where both nodes exist, a new node holds their sum; where only one exists, that node and its whole subtree are kept as they are, which is what makes the merge cheap when one tree is much smaller.

## Order

Do 226 first, because it changes nothing but references. Then do 617, which adds a second tree to the walk and has to decide what a missing side means. Together they cover the pointer form; the array form is practised on the [worked ledger](../worked-examples/rp-ledger.md), where the same tree is written both ways.

## What to watch

- 226 must return the empty tree for an empty input, not a node holding nothing.
- 617 must not copy the tree that is missing a side, because that would cost time for no reason.
- Both must leave the shape alone: a reference moves, a value does not.

![Diagram: the two problems](../diagrams/rp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[226 swaps the two references of every node] --> B[617 adds the values where both trees have a node]
  B --> C[Both rewrite references rather than values]
  C --> D[Both keep the shape they were given]
```

</details>
