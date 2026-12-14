[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the count that picks a side, and the shapes a range allows

Both problems use the ordering rule to avoid work. The first counts a subtree to decide which side holds the answer, the second counts the shapes a range allows.

## 230. Kth Smallest Element in a BST

Medium. Count the values of the left subtree. If the count is k minus one the node is the answer, if the count is larger the answer is on the left with k unchanged, and if it is smaller the answer is on the right with k reduced by the count and the node.

- Ask for the third smallest of the lesson tree and check that the answer is 40.
- Then the first and the seventh, which are 20 and 80.
- Then a single node with k of one.

## 96. Unique Binary Search Trees

Medium. Every choice of root splits the values into a left range and a right range, and each range is a smaller search tree of the same kind, so the counts multiply and the answer is their sum over every root.

- Ask for one, three and five values and check 1, 5 and 42.
- Then the largest input the judge allows, nineteen, and check 1767263190.
- Then say why the answer for a range does not depend on which values are in it, only on how many.

## The order to try them

1. Read [the rule that rules a subtree out](../explanations/rs-report.md) and write the range walk without looking at the solution.
2. Solve 230, then say what the count replaces.
3. Solve 96, then say what the two counts are multiplied for.
4. Come back to [the row](../notes/20-range-sum-of-bst.md) and write the three cases of the walk from memory.

![Diagram: the practice route](../diagrams/rs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[230 counts the left subtree] --> B[The count picks the side]
  B --> C[96 counts the shapes a range allows]
  C --> D[Both skip the side the rule rules out]
```

</details>

## Where to read next

- [Kth Smallest Element in a BST](../solutions/kth-smallest-element-in-a-bst-230.md)
- [Unique Binary Search Trees](../solutions/unique-binary-search-trees-96.md)
- [The guide this row writes](../../patterns/dfs-bst-pruning.md)
