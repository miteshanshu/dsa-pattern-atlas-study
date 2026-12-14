[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for a tree DP

## Two problems, two shapes

Both return an answer from every subtree, and they differ in what has to travel up.

- [968, Binary Tree Cameras](https://leetcode.com/problems/binary-tree-cameras/) needs states, because a node's choice depends on whether its children are watched.
- [1339, Maximum Product of Splitted Binary Tree](https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/) needs one number per subtree, because a split's product depends only on the two sums.

## How to work them

For 968, read both children first and return one of three states: a camera here, covered by a child, or still needing one. A child that needs one forces a camera at the parent. At the end, a root that still needs one gets it.

For 1339, read the total first, then gather every subtree's sum and take the best product of a sum and the rest. Reduce only the final answer.

## Order

Do 968 first, because the three states are the harder idea and the tree is small. Then do 1339, where one number per subtree is enough.

## What to watch

- 968 must decide after both children, not before.
- 968 must add a camera at the root if the root still needs one.
- 1339 must choose the best product before taking the modulo.
- 1339 must consider every edge, including the one below the root.

![Diagram: two problems on one idea](../diagrams/dp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[968 sends three states] --> B[The parent decides]
  B --> C[1339 sends one sum]
  C --> D[The best split wins]
```

</details>
