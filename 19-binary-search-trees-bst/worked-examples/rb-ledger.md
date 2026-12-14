[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the eighteenth row

## What this page records

Every reading here comes from running the row's code. The chain is the worst shape a search tree of seven values can take, and the lesson tree of the chapter is the shape that is already balanced.

## The chain, before and after

| Reading | Value |
| --- | --- |
| Height before | 7 |
| Height after | 3 |
| Balanced after | yes |
| The order read | 1, 2, 3, 4, 5, 6, 7 |
| Nodes made | 7 |
| Recursive calls | 15 |
| The order before, rebuilt | 4, 2, 1, 3, 6, 5, 7 |

## The lesson tree

| Reading | Value |
| --- | --- |
| Height before | 3 |
| Height after | 3 |
| The order kept | the same seven values in the same order |
| The order before, rebuilt | 50, 30, 20, 40, 70, 60, 80 |

The rebuild leaves a tree that was already as short as its count allows exactly as it was.

## The other shapes

| Question | Answer |
| --- | --- |
| An empty tree | no root, no nodes, one call |
| One value | one node, height one |
| A repeated value | both nodes kept, in order |

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 1382 | the chain 1, 2, 3, 4 | the order before 2, 1, 3, 4 at height 3 |
| 889 | the orders 1, 2, 4, 5, 3, 6, 7 and 4, 5, 2, 6, 7, 3, 1 | a tree whose two orders are the ones given, at height 3 |

The judge accepts any balanced answer to 1382 and any tree whose orders match for 889, which is why the row checks the orders rather than the shape.

![Diagram: the ledger of the chain](../diagrams/rb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The chain of seven] --> B[Height seven before]
  B --> C[The order 1 to 7]
  C --> D[Height three after]
  D --> E[The order before 4 2 1 3 6 5 7]
```

</details>

## Where to read next

- [Why the order is the part worth keeping](../explanations/rb-order.md)
- [The cost of the rebuild](../explanations/rb-cost.md)
- [Practice route](../problem-sets/rb-practice.md)
