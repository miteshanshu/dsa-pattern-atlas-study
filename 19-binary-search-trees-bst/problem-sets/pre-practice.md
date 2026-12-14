[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: one order with a bound, two orders with a count

Both problems build a tree from orders. One has the search tree's rule and needs a bound; the other has a second order and needs a count.

## 1008. Construct Binary Search Tree from Preorder Traversal

Medium. The sequence comes from a search tree, so one upper bound decides every subtree.

- Build the tree from 8, 5, 1, 7, 10 and 12, then check that its order in order is 1, 5, 7, 8, 10 and 12.
- Then build from 1 and 3 and check that the second value is a right child.
- Write the insertion build afterwards and compare the comparisons on a sorted sequence. That comparison is the point of the problem.

## 105. Construct Binary Tree from Preorder and Inorder Traversal

Medium. The rule is gone, so the inorder supplies the cut instead.

- Build from the preorder 3, 9, 20, 15, 7 and the inorder 9, 3, 15, 20, 7, and check the shape the statement prints.
- Then build from a single value in both orders.
- Remember the positions once, so the cut costs nothing per call.

## The order to try them

1. Read [why one bound is enough](../explanations/pre-bound.md) and write 1008 without looking at the solution.
2. Solve 105, then say what replaced the bound.
3. Compare the two builds on a chain of seven values and on a balanced tree of seven values.
4. Come back to [the row](../notes/16-construct-bst-from-preorder.md) and write the bound rule from memory.

![Diagram: the practice route](../diagrams/pre-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A preorder with the search tree rule] --> B[1008 builds it with one bound]
  A --> C[105 has no rule and needs a count]
  B --> D[The insertion build compares paths]
  C --> E[The inorder supplies the cut]
```

</details>

## Where to read next

- [Construct Binary Search Tree from Preorder Traversal](../solutions/construct-binary-search-tree-from-preorder-traversal-1008.md)
- [Construct Binary Tree from Preorder and Inorder Traversal](../solutions/construct-binary-tree-from-preorder-and-inorder-traversal-105.md)
- [The guide this row writes](../../patterns/upper-bound-recursion.md)
