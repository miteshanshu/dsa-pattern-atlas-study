[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for height tracking

## Two problems, one walk

Both problems are one postorder pass that returns a number upward and keeps a best.

- [124, Binary Tree Maximum Path Sum](../solutions/binary-tree-maximum-path-sum-124.md) asks for the largest sum of values on any path.
- [687, Longest Univalue Path](../solutions/longest-univalue-path-687.md) asks for the longest run of equal values, counted in edges.

## How to work them

For 124, each subtree returns the best gain it can offer a path through its parent, and a negative gain is clamped to zero so it is never taken. The candidate at a node is its value plus both gains, and the value returned is its value plus the larger gain. The best starts below any possible answer, because a single negative node is a valid answer.

For 687, each subtree returns the longest run that can continue upward, and a side counts only when the child has the same value as the node. The candidate at a node is both matching sides added, and the value returned is the longer matching side.

## Order

Do 124 first, because it is the sum form and the clamp is the only new idea. Then do 687, which changes the condition from a value to an equality.

## What to watch

- 124 must clamp negatives and must not start its best at zero.
- 687 must count edges, so a single node answers zero.
- 687 must not add a side whose child has a different value.

![Diagram: the two problems](../diagrams/diam-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[124 asks for the largest sum on any path] --> B[687 asks for the longest run of equal values]
  B --> C[Both are height tracking with a best kept]
  C --> D[124 adds values, 687 counts edges]
```

</details>
