[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for a flatten

## Two problems, two rewrites

Both problems rearrange a search tree in place, and they differ in what they do with the order.

- [897, Increasing Order Search Tree](https://leetcode.com/problems/increasing-order-search-tree/) keeps the inorder and turns the tree into a right chain, so the smallest value becomes the root.
- [1038, Binary Search Tree to Greater Sum Tree](https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/) keeps the shape and changes every value to itself plus the sum of the values greater than it.

## How to work them

For 897, walk the tree in inorder, and append each node to the chain as it is met: clear its left child, and point the last node's right child at it. The first node met becomes the head.

For 1038, walk the tree in reverse inorder, right, node, left, and carry a running sum. At each node add its own value to the sum, and the sum is that node's new value. The right subtree is finished before the node, which is why the sum already holds every value greater than it.

## Order

Do 897 first, because it is the flattening of this row written as an inorder append. Then do 1038, which uses the same reverse order to accumulate rather than to rewire.

## What to watch

- 897 must clear every left child, and its chain must be in increasing order.
- 897's head is the smallest value, not the original root.
- 1038 must add the node's own value to the sum before it is written.
- 1038 keeps the shape, so the answer is compared as a tree rather than as a chain.

![Diagram: two problems on one order](../diagrams/flat-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[897 appends in inorder] --> B[One right chain]
  B --> C[1038 sums in reverse inorder]
  C --> D[Values only, shape kept]
```

</details>
