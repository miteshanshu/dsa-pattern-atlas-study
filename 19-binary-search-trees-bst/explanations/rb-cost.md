[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The cost of the rebuild

## What the two passes cost

The rebalance is two passes: one walk that collects the order, and one build that makes the new shape.

| Pass | Lesson chain | What it counts |
| --- | --- | --- |
| The walk | 7 visits | one per node |
| The rebuild | 7 nodes, 15 calls | one node per value, one call per slot |
| Height after | 3 | the smallest the count allows |

## Where the space goes

The collected order holds every value, so the rebuild costs the whole tree in space on top of the tree it returns. That is the price of throwing the old shape away, and it is the reason the reading is not the one to use on a tree that is too large to copy.

| Reading | Extra space | What it pays instead |
| --- | --- | --- |
| Rebuild | the whole order | one pass |
| Rotations | none | the rotations on the path |

## What the cost does not say

It says nothing about how many rotations the other reading would need, because a rotation count depends on the shape and on the order the rotations are applied in. What it does say is that the rebuild is one pass, and that the height it produces is the smallest the count allows, which the rotation reading can only match by doing enough work to reach the same shape.

![Diagram: the cost of the rebuild](../diagrams/rb-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One walk collects the order] --> B[One node per value rebuilds it]
  B --> C[The space is the whole order]
  C --> D[The time is one pass]
  D --> E[The height is the smallest the count allows]
```

</details>

## Where to read next

- [Why the order is the part worth keeping](rb-order.md)
- [The ledger of this row](../worked-examples/rb-ledger.md)
- [The row that teaches the rebuild](../notes/18-balance-bst.md)
