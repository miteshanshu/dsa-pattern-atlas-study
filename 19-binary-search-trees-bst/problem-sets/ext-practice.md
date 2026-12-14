[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the smallest above the root, and the largest of a range

Both problems are free on the judge. The first reads one end of a special tree, and the second builds a tree by taking the largest value of a range.

## 671. Second Minimum Node In a Binary Tree

The tree is special: every node's children are at least as large as the node, so the root holds the smallest value. The second smallest is the smallest value larger than the root, found by walking from the root and stopping at the first larger value on each side.

- Difficulty: Easy.
- What it teaches: the smallest value is known before the walk starts, so the question becomes the smallest value above a floor.
- What to watch: if no value is larger than the root, the answer is minus one.

## 654. Maximum Binary Tree

The largest value of the range becomes the root, the part to its left becomes its left subtree and the part to its right becomes its right subtree, and the same rule is applied again to each part.

- Difficulty: Medium.
- What it teaches: taking the extreme of a range splits the range, which is the same idea as the leftmost and rightmost edges applied to an array.
- What to watch: the tree is not a search tree, so its walk in order returns the original array order rather than a sorted one.

## The order to try them

1. Read [the note](../notes/05-find-minimum-and-maximum.md) and write both ends of the lesson tree from memory.
2. Do 671 first, because it reads one end and then looks just above it.
3. Do 654 second, because it takes an extreme of every range it meets.
4. Compare both against the [ledger](../worked-examples/ext-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/ext-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The smallest value above the root] --> B[Walk both children]
  B --> C[The maximum of a range]
  C --> D[Becomes the root of that range]
  D --> E[Split and repeat]
```

</details>

## Where to read next

[671](../solutions/second-minimum-node-in-a-binary-tree-671.md) and [654](../solutions/maximum-binary-tree-654.md) each have three hints before their solution.
