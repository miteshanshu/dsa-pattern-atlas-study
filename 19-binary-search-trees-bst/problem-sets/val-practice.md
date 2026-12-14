[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the sum inside a range, and the two values that were exchanged

Both problems are free on the judge. The first uses the bounds as a decision about which side to read, and the second uses the walk in order to find what is out of place.

## 938. Range Sum of BST

Every value inside the closed range is added, and the bounds decide the side: a value below the range rules out its whole left subtree, and a value above it rules out its whole right subtree.

- Difficulty: Easy.
- What it teaches: the bounds of a range work like the interval of the row, except that a value outside the range answers a question instead of refusing a shape.
- What to watch: only a value inside the range needs both sides read, and the first official tree reads five of its six nodes.

## 99. Recover Binary Search Tree

Exactly two values were exchanged. The walk in order of a search tree increases, so the two exchanged values are the ones that break the increase, and the fix exchanges them back without moving any link.

- Difficulty: Medium.
- What it teaches: the ordered reading of the row is a way of finding what is wrong, not only a way of saying that something is.
- What to watch: two values that are far apart in the order break it twice, so the larger of the first break and the smaller of the last break are the pair to exchange.

## The order to try them

1. Read [the note](../notes/06-validate-bst.md) and write the interval of every node of the wrong shape from memory.
2. Do 938 first, because it uses the bounds on a question rather than on a check.
3. Do 99 second, because it needs the walk in order and the two breaks.
4. Compare both against the [ledger](../worked-examples/val-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/val-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A value below the range] --> B[Rules out its left subtree]
  B --> C[A value above it]
  C --> D[Rules out its right subtree]
  D --> E[The walk in order finds the two breaks]
  E --> F[Exchange the pair back]
```

</details>

## Where to read next

[938](../solutions/range-sum-of-bst-938.md) and [99](../solutions/recover-binary-search-tree-99.md) each have three hints before their solution.
