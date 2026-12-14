[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the depth walk

## Two problems, one walk

Both problems are answered by the same depth walk, which is why they are paired here.

- [104, Maximum Depth of Binary Tree](../solutions/maximum-depth-of-binary-tree-104.md) asks for the depth itself.
- [543, Diameter of Binary Tree](../solutions/diameter-of-binary-tree-543.md) asks for the longest path between any two nodes, which is the sum of the two subtree depths at some node.

## How to work them

For 104, the recursion returns zero for an empty tree and one plus the larger subtree otherwise. The queue form counts the levels and gives the same number.

For 543, the same recursion returns a depth, but at every node it also records the sum of the two subtree depths, because a path through that node is as long as both sides added. The answer is the largest sum seen anywhere, not the one at the root, because the longest path need not pass through the root.

## Order

Do 104 first, because it is the row's technique in its shortest form. Then do 543, which keeps the depth walk and adds one number to carry.

## What to watch

- 104 counts nodes, so a single node is one and not zero.
- 543 counts edges, so a single node is zero and two nodes are one.
- 543 must keep the best path across the whole tree, not just at the root.

![Diagram: the two problems](../diagrams/md-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[104 asks how deep the tree is] --> B[543 asks for the longest path]
  B --> C[Both are answered by the same depth walk]
  C --> D[104 keeps the depth, 543 keeps the best path]
```

</details>
