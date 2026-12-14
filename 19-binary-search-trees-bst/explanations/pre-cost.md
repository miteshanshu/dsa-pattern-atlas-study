[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The cost on two shapes

## What the counts mean

The recursion makes one call per slot of the shape, including the empty ones, and compares each value against the bound in force.

| Count | Lesson tree | What it counts |
| --- | --- | --- |
| Values read | 7 | the length of the sequence |
| Recursive calls | 15 | twice the values plus one |
| Comparisons against a bound | 13 | one per value plus one per empty slot inside a bound |

The insertion build answers the same question with a different cost: it compares along a path for each value.

| Build | Lesson tree | Chain of seven |
| --- | --- | --- |
| Upper bound | 13 comparisons | 13 comparisons |
| Insertion | 10 comparisons | 21 comparisons |

## Why the balanced tree favours insertion

On the lesson tree the insertion build is cheaper, and that is worth saying plainly: a balanced tree of seven values has paths of length at most two, so ten comparisons are enough to place every value. The recursion pays for its certainty with two comparisons it does not need.

## Why the chain settles it

A chain of seven values is the shape where the difference shows. Insertion walks the whole path for every value, so it makes 21 comparisons and the work grows with the square of the count. The recursion still makes 13, because it reads each value once and never walks a path.

That is the whole argument for the bound reading: the worst shape costs the same as the best one.

## What the counts do not say

Neither count says anything about the memory beyond the recursion's depth, and neither says anything about the shape: the bound reading cannot build a tree the sequence does not describe, so a sequence that is not a search tree's preorder comes back as a chain rather than as an error.

![Diagram: the cost on two shapes](../diagrams/pre-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One call per slot of the shape] --> B[One comparison per value]
  B --> C[Seven values make fifteen calls]
  C --> D[Insertion compares along a path]
  D --> E[A chain makes insertion quadratic]
```

</details>

## Where to read next

- [Why one bound is enough](pre-bound.md)
- [The ledger of this row](../worked-examples/pre-ledger.md)
- [The row that teaches the pass](../notes/16-construct-bst-from-preorder.md)
