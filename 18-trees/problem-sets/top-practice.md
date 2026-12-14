[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for level walks

## Two problems, one level walk each

Both problems walk the tree level by level and keep one fact per level or per distance, and they differ in what the fact is.

- [863, All Nodes Distance K in Binary Tree](../solutions/all-nodes-distance-k-in-binary-tree-863.md) asks for every node exactly k steps from a target, in any direction.
- [1161, Maximum Level Sum of a Binary Tree](../solutions/maximum-level-sum-of-a-binary-tree-1161.md) asks for the smallest level with the largest sum.

## How to work them

For 863, record every node's parent, then walk out from the target: children and parent alike, one step at a time, stopping when the distance reaches k.

For 1161, sum one level at a time and keep the best sum with its level number, taking a new level only when its sum is strictly larger, so the smallest level wins a tie.

## Order

Do 1161 first, because the level loop is the plain form. Then do 863, where the walk has to go up as well as down.

## What to watch

- 863 must record parents before walking out, or it can only go down.
- 863 must stop expanding at distance k, not after it.
- 1161 must count levels from one, as the statement does.
- 1161 must keep the smaller level when two levels sum the same.

![Diagram: the two walks](../diagrams/top-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[863 walks out from a node] --> B[1161 sums each level]
  B --> C[Both walk level by level]
  C --> D[Both are checked against the array form]
```

</details>
