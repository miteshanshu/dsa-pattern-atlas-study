[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the largest sum, and the fewest cameras

Both problems are answered from the leaves up. The first keeps a sum in the report, the second keeps a state.

## 1373. Maximum Sum BST in Binary Tree

Hard. Each node reports whether its subtree is a search tree, its size, its smallest and largest values and its sum, and the largest sum that is a search tree is the answer.

- Answer the tree 1, 4, 3, 2, 4, 2, 5, 4, 6 and check that the answer is 20.
- Then the tree 4, 3, 1, 2, where the answer is a single node.
- Then three negative values, where the answer is 0 because an empty tree is a search tree and sums to nothing.

## 968. Binary Tree Cameras

Hard. Each node reports one of three states: it has a camera, it is covered without one, or it still needs its parent to place one.

- Answer the tree 0, 0, 0, 0, 0 and check that one camera is enough.
- Then the deeper tree of six nodes, where two are needed.
- Then a chain, where the answer is one camera for every three nodes.

## The order to try them

1. Read [the report that goes up the tree](../explanations/lb-report.md) and write 1373 without looking at the solution.
2. Solve 968, then say what its report carries instead of a range.
3. Compare the two reports: one carries facts about values, the other carries a state about coverage.
4. Come back to [the row](../notes/19-largest-bst-in-binary-tree.md) and write the report rule from memory.

![Diagram: the practice route](../diagrams/lb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A tree that is not a search tree] --> B[1373 keeps the largest sum in the report]
  A --> C[968 keeps a coverage state in the report]
  B --> D[Both walks go from the leaves up]
  C --> D
```

</details>

## Where to read next

- [Maximum Sum BST in Binary Tree](../solutions/maximum-sum-bst-in-binary-tree-1373.md)
- [Binary Tree Cameras](../solutions/binary-tree-cameras-968.md)
- [The guide this row writes](../../patterns/postorder-tree-dp.md)
