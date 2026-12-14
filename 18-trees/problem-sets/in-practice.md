[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the inorder walk

## Two problems, one idea

Both problems produce the inorder order; one produces all of it at once and the other hands it out a value at a time.

- [94, Binary Tree Inorder Traversal](../solutions/binary-tree-inorder-traversal-94.md) asks for the whole list, which is the row's walk with nothing added.
- [173, Binary Search Tree Iterator](../solutions/binary-search-tree-iterator-173.md) asks for the same order one value per call, which is the stack form paused between values.

## How to work them

For 94, the recursion is three lines and Morris is the version worth writing once by hand, because it is the only walk in this chapter that changes the tree while it runs. Either way the empty tree answers an empty list.

For 173, the constructor pushes the left spine of the root, `next` pops the top, records it and pushes the left spine of its right child, and `hasNext` reports whether the stack still holds anything. The stack is the state, which is why the iterator can stop between values and carry on later.

## Order

Do 94 first, then 173. The first is the order itself; the second is the same order turned into a machine with a state. Together they cover the row's three techniques, with Morris practised on the [worked ledger](../worked-examples/in-ledger.md).

## What to watch

- 94 must record the node between the two subtrees, not before them.
- 173 must not push the whole tree up front, only the left spine.
- 173 must refuse `next` once the stack is empty, rather than answering a value that is not there.

![Diagram: the two problems](../diagrams/in-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[94 lists the values in inorder] --> B[173 hands them out one at a time]
  B --> C[Both walk left as far as they can]
  C --> D[Both record a node before its right subtree]
```

</details>
