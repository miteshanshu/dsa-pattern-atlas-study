[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for level walks

## Two problems, one walk each

Both problems walk the tree level by level and keep one fact per node or per level, and they differ in what the fact is.

- [993, Cousins in Binary Tree](https://leetcode.com/problems/cousins-in-binary-tree/) asks whether two nodes sit at the same depth under different parents, so the walk keeps a depth and a parent for each node.
- [1302, Deepest Leaves Sum](https://leetcode.com/problems/deepest-leaves-sum/) asks for the sum of the deepest level, so the walk keeps one sum and replaces it at every level.

## How to work them

For 993, carry the parent's value beside each node, stop the search as soon as both values have been seen, and answer true only when the two depths are equal and the parents differ.

For 1302, sum one level at a time and keep the last sum rather than the largest, because the deepest level is the last one the walk reaches.

## Order

Do 1302 first, because keeping the last level's sum is the plain form of the same idea. Then do 993, where the walk has to remember something about each node as well as the level it is on.

## What to watch

- 993 answers false for siblings, which share a parent at the same depth.
- 993 answers false when one node is deeper, however far apart the parents are.
- 1302 must keep the last sum, not the largest one.
- 1302 must handle a single node, where the root is also the deepest leaf.

![Diagram: two problems on one walk](../diagrams/btm-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[993 asks about two nodes] --> B[Record depth and parent]
  B --> C[1302 sums the deepest level]
  C --> D[Both walk level by level]
```

</details>
