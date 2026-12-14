[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The report that goes up the tree

## What a parent needs to know

A node's decision needs three things from its children, and the answer to the question needs one more fact about each subtree.

| Fact | Comes from | Used by |
| --- | --- | --- |
| Is the subtree a search tree | both children and the node | the parent's own answer |
| The size of the subtree | both children plus one | the largest size so far |
| The smallest value | the left child's smallest, or the node | the parent's lower bound |
| The largest value | the right child's largest, or the node | the parent's upper bound |

## The lesson tree, from the leaves up

The tree reads 10 at the root, 5 and 15 below it, 1 and 8 under the 5, and 7 under the 15.

| Node | Its report |
| --- | --- |
| 1 | a search tree of one node, values 1 to 1 |
| 8 | a search tree of one node, values 8 to 8 |
| 5 | a search tree of three nodes, values 1 to 8 |
| 7 | a search tree of one node, values 7 to 7 |
| 15 | not a search tree, because its left subtree holds 7 and its right is empty |
| 10 | not a search tree, because its right subtree is not one |

The largest report that was a search tree is the one at 5: three nodes and a sum of 14.

## Why an empty child is a search tree

An empty subtree holds no value that could break the rule, so it reports itself as a search tree of size zero with the smallest value at the top of the range and the largest at the bottom. That choice is what makes a leaf a search tree: both of its children are empty, and its own value sits between the two empty ranges.

## The mistakes the invariant catches

- Reporting a size for a subtree that is not a search tree as if it counted, which lets a parent claim a larger answer than it has.
- Returning the node's own value as both the smallest and the largest, which loses the real range of a larger subtree.
- Deciding before asking the children, which is the top-down reading that has to test every subtree again.

![Diagram: what a parent needs to know](../diagrams/lb-report.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The left child reports] --> B[The right child reports]
  B --> C[The node compares three values]
  C --> D[It records the size and the sum]
  D --> E[It reports its own range upward]
```

</details>

## Where to read next

- [Why one pass is enough](lb-cost.md)
- [Postorder reports or testing every subtree](../comparisons/lb-forms.md)
- [The row that teaches the report](../notes/19-largest-bst-in-binary-tree.md)
