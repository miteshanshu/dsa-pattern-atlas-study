[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for bottom-up checks

## Two problems, one shape

Both problems are answered from the leaves up, and both stop as soon as a failure is known.

- [236, Lowest Common Ancestor of a Binary Tree](../solutions/lowest-common-ancestor-of-a-binary-tree-236.md) asks for the deepest node that has both targets below it.
- [98, Validate Binary Search Tree](../solutions/validate-binary-search-tree-98.md) asks whether every left value sits below its node and every right value above it.

## How to work them

For 236, a node returns itself when it is one of the targets, and otherwise returns whichever side found something. If both sides find something, this node is the answer, and that answer travels up unchanged.

For 98, each subtree returns the range of values it covers, and a node fails as soon as its left range reaches its value or its right range does not clear it. Comparing a node only with its children is the mistake to avoid.

## Order

Do 236 first, because its return value is a node and the shape is easy to see. Then do 98, where the return value is a pair of numbers and the failure has to travel.

## What to watch

- 236 must return a node, not a value, and must handle one target being the other's ancestor.
- 98 must reject equal values and must not rely on a local comparison.
- Both must finish in one pass; asking again below makes them quadratic.

![Diagram: the two problems](../diagrams/bal-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[236 asks for the lowest shared ancestor] --> B[98 asks whether the values are in order]
  B --> C[Both are answered from the leaves up]
  C --> D[236 returns a node, 98 returns a verdict]
```

</details>
