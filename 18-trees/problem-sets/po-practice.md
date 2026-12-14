[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the preorder walk

## Two problems, one idea

Both problems read a node before its children, which is what preorder means.

- [144, Binary Tree Preorder Traversal](../solutions/binary-tree-preorder-traversal-144.md) asks for the list of values in preorder, which is the row's walk with nothing added.
- [257, Binary Tree Paths](../solutions/binary-tree-paths-257.md) asks for the path to every leaf, which is the same walk carrying a prefix down.

## How to work them

For 144, the recursion is three lines and the stack form is four. Either answers the question, and writing both is the cheapest way to see that the order agrees. The empty tree answers an empty list, which is the base case that has to be handled before the walk starts.

For 257, the walk carries the path so far as a string, adding this node's value before descending. A leaf ends a path, so the leaf is where the string is recorded; every other node passes the longer string to its two children. The order the paths come out in is preorder, left before right.

## Order

Do 144 first, because it is the walk itself. Then do 257, which adds one piece of state and the same recursion. Together they cover the row's two techniques; the stack form is practised on the [worked ledger](../worked-examples/po-ledger.md), where the same six nodes are walked twice.

## What to watch

- 144 must not record an empty child, and must return an empty list for an empty tree.
- 257 must record a path only at a leaf, not at every node.
- 257 must not put an arrow before the first value or after the last.

![Diagram: the two problems](../diagrams/po-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[144 lists the nodes in preorder] --> B[257 writes the path to every leaf]
  B --> C[Both read the node before its children]
  C --> D[Both keep a prefix as they descend]
```

</details>
