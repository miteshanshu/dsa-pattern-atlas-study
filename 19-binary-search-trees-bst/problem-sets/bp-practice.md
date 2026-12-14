[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the rule, used twice

Both problems are free on the judge and both need the ordering rule rather than a general tree walk.

## 530. Minimum Absolute Difference in BST

The smallest gap between any two values of a search tree is the smallest gap between two neighbours in sorted order, and the sorted order is the walk in order. One pass keeps the previous value and compares it with the current one.

- Difficulty: Easy.
- What it teaches: the order the rule promises is enough to answer a question about all pairs.
- What to watch: the first value has no predecessor, so the comparison starts at the second one.

## 669. Trim a Binary Search Tree

A value below the window cannot have anything useful in its left subtree, because everything there is smaller still, so the answer comes from its right subtree. A value above the window is the mirror case. A value inside keeps both sides, trimmed.

- Difficulty: Medium.
- What it teaches: the rule turns a search into a decision at each node instead of a scan of the whole tree.
- What to watch: the root can change, and the relative order of what remains must not change.

## The order to try them

1. Read [the note](../notes/01-bst-properties.md) and write the two readings of the rule from memory.
2. Do 530 first, because it uses the walk this row already counts.
3. Do 669 second, because it uses the bounds this row already checks.
4. Compare both against the [ledger](../worked-examples/bp-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/bp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two neighbours in the order] --> B[The closest pair is found once]
  B --> C[A window keeps the values inside]
  C --> D[A value below goes right]
  D --> E[A value above goes left]
  E --> F[The order of the rest is kept]
```

</details>

## Where to read next

[530](../solutions/minimum-absolute-difference-in-bst-530.md) and [669](../solutions/trim-a-binary-search-tree-669.md) each have three hints before their solution.
