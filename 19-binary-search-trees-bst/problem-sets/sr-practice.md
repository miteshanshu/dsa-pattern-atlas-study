[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: one descent, two orders

Both problems are free on the judge. The first uses a single descent, and the second uses the order of two trees at once.

## 700. Search in a Binary Search Tree

Find the node whose value matches, and return that node with everything below it. The answer is the subtree, not just the value, so the descent has to return the node it stopped on.

- Difficulty: Easy.
- What it teaches: a search is one path, and the node it stops on already carries its own subtree.
- What to watch: a missing value returns nothing rather than the last node visited.

## 1305. All Elements in Two Binary Search Trees

Read both trees in order and merge the two sorted lists. Every duplicate is kept, because the answer is every value of both trees.

- Difficulty: Medium.
- What it teaches: the order a search tree guarantees is the whole answer when the question is a sorted union.
- What to watch: the two trees can be empty, and one can be empty while the other is not.

## The order to try them

1. Read [the note](../notes/02-search-in-bst.md) and write the descent from memory, with the path written down.
2. Do 700 first, because it is the descent alone.
3. Do 1305 second, because it needs two walks and a merge.
4. Compare both against the [ledger](../worked-examples/sr-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/sr-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Return the subtree found] --> B[One descent per value]
  B --> C[Read both trees in order]
  C --> D[Merge the two orders]
  D --> E[Duplicates stay]
  E --> F[Both problems are free]
```

</details>

## Where to read next

[700](../solutions/search-in-a-binary-search-tree-700.md) and [1305](../solutions/all-elements-in-two-binary-search-trees-1305.md) each have three hints before their solution.
