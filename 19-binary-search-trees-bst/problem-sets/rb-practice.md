[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the order of a tree, and two orders of a tree

Both problems rebuild a tree. The first has a search tree whose order is sorted, so the rebuild is a balance; the second has two orders and no ordering rule at all.

## 1382. Balance a Binary Search Tree

Medium. Read the tree in order, then rebuild from the middle of that order.

- Balance the chain 1, 2, 3 and 4 and check that the order in order is unchanged.
- Then balance a tree that is already balanced and check that the height does not change.
- Say why the rebuild cannot be an insertion of the sorted values.

## 889. Construct Binary Tree from Preorder and Postorder Traversal

Medium. The first value of the preorder is the root, and the value after it is the root of the left subtree, whose position in the postorder says how large that subtree is.

- Rebuild from the orders 1, 2, 4, 5, 3, 6, 7 and 4, 5, 2, 6, 7, 3, 1, and check that both orders come back.
- Then rebuild from a single value.
- Say why two orders without the inorder can leave more than one tree, and why the judge accepts any of them.

## The order to try them

1. Read [why the order is the part worth keeping](../explanations/rb-order.md) and write 1382 without looking at the solution.
2. Solve 889, then say what replaced the sorted order.
3. Compare the two: one rebuilds a shape from values, the other recovers values from a shape.
4. Come back to [the row](../notes/18-balance-bst.md) and write the rebuild from memory.

![Diagram: the practice route](../diagrams/rb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A search tree with a bad shape] --> B[1382 reads its order and rebuilds]
  A --> C[889 rebuilds from two orders]
  B --> D[Both return a tree whose orders match]
  C --> D
```

</details>

## Where to read next

- [Balance a Binary Search Tree](../solutions/balance-a-binary-search-tree-1382.md)
- [Construct Binary Tree from Preorder and Postorder Traversal](../solutions/construct-binary-tree-from-preorder-and-postorder-traversal-889.md)
- [The guide this row writes](../../patterns/inorder-balanced-reconstruction.md)
