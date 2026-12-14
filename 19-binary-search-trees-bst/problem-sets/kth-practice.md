[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: a pair that adds up, and a chain in order

Both problems are free on the judge. The first reads the order once and then answers with two pointers, and the second rewrites the shape so that the order runs down one chain.

## 653. Two Sum IV - Input is a BST

The walk in order gives the values sorted, and a sorted list answers the pair question with two pointers: add the smallest and the largest, then move the low pointer up when the sum is too small and the high pointer down when it is too large.

- Difficulty: Easy.
- What it teaches: the order the tree promises is the order a two-pointer answer needs, so one walk is enough.
- What to watch: a pair needs two different values, so the two pointers must never meet on the same node.

## 897. Increasing Order Search Tree

The tree is rearranged so that the leftmost value is the root and every node has no left child and one right child, which is the order of the tree written as a chain.

- Difficulty: Easy.
- What it teaches: the walk in order is not only a way to read the order, it is the order in which the new links have to be made.
- What to watch: the rewrite moves links while the walk is still using them, so the right child has to be remembered before the link is replaced.

## The order to try them

1. Read [the note](../notes/07-kth-smallest-element.md) and write the order of the lesson tree from memory.
2. Do 653 first, because it only reads the order.
3. Do 897 second, because it writes the order back as links.
4. Compare both against the [ledger](../worked-examples/kth-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/kth-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the tree once in order] --> B[Two pointers on the sorted values]
  B --> C[A pair that adds to the target]
  C --> D[Hang each value on the tail]
  D --> E[A chain that keeps the order]
```

</details>

## Where to read next

[653](../solutions/two-sum-iv-input-is-a-bst-653.md) and [897](../solutions/increasing-order-search-tree-897.md) each have three hints before their solution.
