[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for a paired walk

## Two problems, one walk

Both problems step through two trees together, and they differ in how many times the walk is started.

- [100, Same Tree](https://leetcode.com/problems/same-tree/) starts the walk once, at the two roots, and answers with that one comparison.
- [572, Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) starts the same walk at every node of the large tree and answers true as soon as one start matches.

## How to work them

For 100, compare the two references, answer true when both are empty and false when only one is, compare the values, then compare the left pair and the right pair.

For 572, visit every node of the large tree and run the 100 check at each one, with the small tree as the other side. The whole large tree counts as a subtree of itself, so the first start can already succeed.

## Order

Do 100 first, because it is the walk on its own. Then do 572, which adds only the outer pass and reuses the walk unchanged.

## What to watch

- 100 must compare shapes as well as values, so a two on the left and a two on the right are not the same tree.
- 100 answers true for two empty trees.
- 572 must compare the whole small tree at each start, not just its root value.
- 572 must visit every node, including the leaves, because the small tree may be a single leaf.

![Diagram: two problems on one walk](../diagrams/sim-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[100 asks same shape] --> B[572 asks it everywhere]
  B --> C[Restart at each node]
  C --> D[One walk reused]
```

</details>
