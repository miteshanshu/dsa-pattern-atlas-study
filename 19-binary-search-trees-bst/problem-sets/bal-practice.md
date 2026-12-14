[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: an array that can be indexed, a list that cannot

Both problems build a balanced tree from values in order. The first can reach the middle by index; the second has to build the shape and fill it in afterwards.

## 108. Convert Sorted Array to Binary Search Tree

Easy. The middle of each range becomes the node, so the balance comes free.

- Build from -10, -3, 0, 5 and 9 and check that the order in order is the array.
- Then build from 1 and 3, where either value may be the root, and say why both answers are accepted.
- Try the upper middle afterwards and compare the two shapes. The judge accepts both.

## 109. Convert Sorted List to Binary Search Tree

Medium. A list has no indexes, so the count gives the shape and a cursor fills the values.

- Build from the list -10, -3, 0, 5 and 9 and check the order before.
- Then build from an empty list and from one value.
- Compare it with the array build: the same tree, one cursor instead of two indexes.

## The order to try them

1. Read [why the middle balances the tree](../explanations/bal-middle.md) and write 108 without looking at the solution.
2. Solve 109, then say what replaced the index.
3. Compare the two builds on a list of ten thousand values: both are one step per value.
4. Come back to [the row](../notes/17-sorted-array-to-bst.md) and write the split rule from memory.

![Diagram: the practice route](../diagrams/bal-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values already in order] --> B[108 indexes the middle]
  A --> C[109 builds the shape from the count]
  B --> D[Both give a balanced tree]
  C --> D
```

</details>

## Where to read next

- [Convert Sorted Array to Binary Search Tree](../solutions/convert-sorted-array-to-binary-search-tree-108.md)
- [Convert Sorted List to Binary Search Tree](../solutions/convert-sorted-list-to-binary-search-tree-109.md)
- [The guide this row reuses](../../patterns/divide-and-conquer-analysis.md)
