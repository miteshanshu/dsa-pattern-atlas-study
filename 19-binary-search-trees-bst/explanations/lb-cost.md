[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Why one pass is enough

## The two readings

The question can be answered by testing every subtree on its own, or by asking each node once what its children already know.

| Reading | Work per node | Total |
| --- | --- | --- |
| Postorder reports | four comparisons and one report | one visit per node |
| Testing every subtree | a walk of the subtree | a walk per node |

The second reading repeats the same work at every level, which is why its cost grows with the square of the count on a chain.

## The lesson tree, counted

| Reading | Visits |
| --- | --- |
| Postorder reports | 6, one per node |
| Testing every subtree | a walk for each of the 6 nodes |

On a chain of seven values the difference is starker: the reports make seven visits and the testing reading makes twenty eight.

## What the report costs

Each call makes one report object, so the space is the height of the recursion plus one report per call, which the recursion releases on the way back up.

## What the counts do not say

They do not say anything about the answer's size: the largest search subtree can be a single node, as it is when every value is negative, and the work is the same. The sum question changes the report, not the walk.

![Diagram: one pass against testing every subtree](../diagrams/lb-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One visit per node] --> B[Four comparisons at each node]
  B --> C[Six visits for the lesson tree]
  C --> D[Testing every subtree walks again at each node]
  D --> E[So that reading grows with the square of the count]
```

</details>

## Where to read next

- [The report that goes up the tree](lb-report.md)
- [The ledger of this row](../worked-examples/lb-ledger.md)
- [The row that teaches the report](../notes/19-largest-bst-in-binary-tree.md)
