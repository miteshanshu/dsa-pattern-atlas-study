[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for a mirror walk

## Two problems, one comparison each

Both problems compare positions rather than values in isolation, and they differ in how many pairings are allowed.

- [951, Flip Equivalent Binary Trees](https://leetcode.com/problems/flip-equivalent-binary-trees/) allows a swap at any node, so at each step both the aligned and the crossed pairing are tried, and either one may succeed.
- [1372, Longest ZigZag Path in a Binary Tree](https://leetcode.com/problems/longest-zigzag-path-in-a-binary-tree/) follows one path and must turn at every step, so the direction is carried down and flipped at each move.

## How to work them

For 951, compare the two values, then try the aligned pairing and the crossed pairing, and answer true if either one holds. The empty pair matches and a single empty side does not.

For 1372, carry which direction the next step must take, extend only in that direction, and keep the best length seen anywhere in the tree, because the best path may start at any node.

## Order

Do 951 first, because it is the mirror idea with a choice at every node. Then do 1372, where the mirror idea becomes a direction that has to alternate.

## What to watch

- 951 must try both pairings, not just the crossed one.
- 951 answers true for two empty trees and false when only one is empty.
- 1372 counts edges, not nodes, so a single node answers zero.
- 1372 must consider a path that starts below the root.

![Diagram: two problems on one idea](../diagrams/sym-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[951 compares two trees] --> B[Two pairings at each node]
  B --> C[1372 follows one path]
  C --> D[The direction turns every step]
```

</details>
