[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The rule that rules a subtree out

## One comparison per side

The walk makes two comparisons at a node and each one can end the node's work early. The comparison with the low end asks whether the node and everything to its left is too small; the comparison with the high end asks whether the node and everything to its right is too large.

| Comparison | True means | The walk does |
| --- | --- | --- |
| The value is below the low end | the left subtree is below the low end too | one call, to the right |
| The value is above the high end | the right subtree is above the high end too | one call, to the left |
| Neither | the value is inside the range | add it, then two calls |

## Why the skipped side is safe to skip

A search tree puts every value of a node's left subtree below the node and every value of its right subtree above it. If the node itself is below the low end, then every value of the left subtree is below the node and so below the low end, which means the range cannot touch it. The same argument runs the other way for the high end.

That is the whole justification, and it is the same argument the validation row used in the other direction: there the rule judged a subtree, and here it dismisses one.

## The walk on the lesson tree

The range 30 to 60 on the tree 50, 30, 70, 20, 40, 60, 80.

| Node | Comparison | Result |
| --- | --- | --- |
| 50 | inside | added, both sides entered |
| 30 | inside | added, both sides entered |
| 20 | below the low end | pruned, the walk goes right and finds nothing |
| 40 | inside | added |
| 70 | above the high end | pruned, the walk goes left |
| 60 | inside | added |

Six visits add up to 180, and the two subtrees that were ruled out are counted as prunes.

## Where the rule stops helping

Inside the range both sides are entered, because both can still hold values: the 40 and the 60 are on opposite sides of the root and both count. So the saving is at the edges of the range and never inside it, which is why a range that covers the whole tree costs the whole tree.

![Diagram: the decisions at a node](../diagrams/rs-report.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Enter a node] --> B[Below the low end skips the left subtree]
  B --> C[Above the high end skips the right one]
  C --> D[Inside the range both sides are entered]
  D --> E[The value is added only inside]
```

</details>

## Where to read next

- [What pruning saves](rs-cost.md)
- [The pruned walk or a full traversal](../comparisons/rs-forms.md)
- [The row that teaches the rule](../notes/20-range-sum-of-bst.md)
