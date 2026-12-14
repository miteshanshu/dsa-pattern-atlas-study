[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for carried states

## Two problems, two states

Both problems carry one state down a root-to-leaf walk and read it at a leaf, and they differ in what the state records.

- [1457, Pseudo-Palindromic Paths in a Binary Tree](../solutions/pseudo-palindromic-paths-in-a-binary-tree-1457.md) asks how many paths can be rearranged into a palindrome.
- [1026, Maximum Difference Between Node and Ancestor](../solutions/maximum-difference-between-node-and-ancestor-1026.md) asks for the largest gap between a value and one above it.

## How to work them

For 1457, the state is a mask of the digits seen an odd number of times. Visiting a node flips its digit's bit, and a leaf counts when at most one bit is set.

For 1026, the state is the smallest and largest value on the path so far. Each node takes the larger of the two gaps it can make with those bounds, then passes the widened bounds down.

## Order

Do 1457 first, because the state is one integer and the leaf test is a bit count. Then do 1026, where the state is a pair and the answer is a maximum kept during the descent.

## What to watch

- 1457 must flip a bit, not add a count.
- 1457 must count only at a leaf, never at an internal node.
- 1026 must compare with both bounds, not only the largest value above.
- 1026 must widen the bounds before descending, or a node compares with itself.

![Diagram: the two carried states](../diagrams/run-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[1457 counts palindromic paths] --> B[1026 takes the widest gap]
  B --> C[Both carry one state down]
  C --> D[Both read it at the leaves]
```

</details>
