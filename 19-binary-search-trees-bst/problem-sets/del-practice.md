[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: remove a key, then build from links

Both problems are free on the judge. The first removes a key from a search tree, and the second builds a tree from the links it is given.

## 450. Delete Node in a BST

Find the key, then answer with the same three cases: no left child returns the right, no right child returns the left, and two children are replaced by the successor and the successor is removed again.

- Difficulty: Medium.
- What it teaches: the replacement is the only case that is not a link change, and it is two removals in one.
- What to watch: a key that is not present must leave the tree exactly as it was, and the root can change.

## 2196. Create Binary Tree From Descriptions

Each row names a parent, a child and a side, so every child is linked to its parent as the row says, and the root is the one value that is never a child.

- Difficulty: Medium.
- What it teaches: a link is all a tree is, which is why a removal can rewire one and why a description can rebuild the whole shape.
- What to watch: the descriptions may not be in any order, so both the parent and the child have to be created on first sight.

## The order to try them

1. Read [the note](../notes/04-delete-in-bst.md) and write the three cases from memory.
2. Do 450 first, because it is the removal alone.
3. Do 2196 second, because it is the link work the removal depends on.
4. Compare both against the [ledger](../worked-examples/del-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/del-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Delete one key] --> B[Replace with the successor]
  B --> C[Descriptions name each parent]
  C --> D[The child is linked where it is named]
  D --> E[The root is the one never a child]
```

</details>

## Where to read next

[450](../solutions/delete-node-in-a-bst-450.md) and [2196](../solutions/create-binary-tree-from-descriptions-2196.md) each have three hints before their solution.
