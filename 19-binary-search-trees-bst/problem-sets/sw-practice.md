[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the descent and the run

Both problems use the pass from this row with different bookkeeping. One asks whether the order ever stops increasing; the other counts how long each equal run lasts.

## 98. Validate Binary Search Tree

Medium. The order has to increase strictly, so one remembered value answers it.

- Try the tree 2 with children 1 and 3 first. Its order is 1, 2, 3, and it is a search tree.
- Then try the tree 5 with children 1 and 4, where 4 has children 3 and 6. Every parent and child pair looks right, and the tree is still not a search tree.
- Write the bounds reading afterwards and check that both readings agree. That comparison is the point of the problem.

## 501. Find Mode in Binary Search Tree

Easy. Equal values sit next to each other in the order, so the same pass counts runs.

- Start with the tree 1 with a right child 2 that has a left child 2, whose answer is the single value 2.
- Then build a tree with two values that tie for the best count, and check that both are reported.
- Close the last run after the walk. Nothing arrives to end it, and forgetting it loses the answer for a tree whose best value sits at the end.

## The order to try them

1. Read [the pass](../explanations/sw-pass.md) and write the validation reading without looking at the solution.
2. Solve 98, then compare the walk reading with the bounds reading.
3. Solve 501, then check that it reuses the same comparison with different bookkeeping.
4. Come back to [the repair question](../notes/15-recover-swapped-bst.md) and write the two-reference version from memory.

![Diagram: the practice route](../diagrams/sw-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One pass with a remembered value] --> B[98 asks whether a descent appears]
  A --> C[501 counts runs of equal values]
  B --> D[Bounds reading cross-checks it]
  C --> E[Close the last run after the walk]
```

</details>

## Where to read next

- [Validate Binary Search Tree](../solutions/validate-binary-search-tree-98.md)
- [Find Mode in Binary Search Tree](../solutions/find-mode-in-binary-search-tree-501.md)
- [The guide this row writes](../../patterns/inorder-inversion-detection.md)
