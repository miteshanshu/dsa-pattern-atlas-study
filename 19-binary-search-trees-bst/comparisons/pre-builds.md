[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Three builds of the same tree

## What each build is given

| Build | Given | What decides a subtree |
| --- | --- | --- |
| Upper bound | the preorder | one bound and a pointer |
| Range | the preorder | two bounds and a pointer |
| Insertion | the preorder | the path of each value |
| Two orders | the preorder and the inorder | a count from the second order |

All four build the same tree from the same lesson sequence, and only the last one needs a second order.

## What each one costs

The upper-bound reading and the range reading cost the same, because the lower end of the range is never consulted. Insertion costs a path per value, which is cheap on a balanced shape and quadratic on a chain. The two-order reading costs one map lookup per value once the positions are remembered.

## The two-order reading in detail

The search tree question can refuse a value with one number because the rule says which side it belongs to. Take the rule away and the two orders have to say it: the root's position in the inorder is the count of values in its left subtree, and that count cuts both orders at the same place.

| Question | One order | Two orders |
| --- | --- | --- |
| Where does the left subtree end | a bound on the value | a count from the inorder |
| What if the values repeat | the bound decides a side | the map needs unique values |

## Where each one is the wrong tool

- The insertion build is the wrong tool when the sequence may be sorted, which makes it quadratic.
- The bound reading is the wrong tool when the sequence is not a search tree's preorder, since it never refuses anything.
- The two-order reading is the wrong tool when the values repeat, because a map of positions then names only one of them.

![Diagram: the three builds](../diagrams/pre-builds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The preorder alone with one bound] --> B[The preorder alone with two bounds]
  B --> C[The preorder by insertion]
  C --> D[The preorder and inorder with a count]
  D --> E[Only the last one needs a second order]
```

</details>

## Where to read next

- [Why one bound is enough](../explanations/pre-bound.md)
- [The ledger of this row](../worked-examples/pre-ledger.md)
- [The row that teaches the pass](../notes/16-construct-bst-from-preorder.md)
