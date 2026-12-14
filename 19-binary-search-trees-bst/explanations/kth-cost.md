[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# What the kth value costs

## Visits and pushes are different things

A visit is one value emitted by the walk, so the kth smallest value costs exactly k visits and no walk can do better, because the kth value is only known once k values have been seen.

A push is one node put on the stack on the way down a left edge. Pushes are what the walk remembers, and they are not counted against the answer: the first value of the lesson tree costs one visit and three pushes.

| k | Visits | Pushes |
| --- | --- | --- |
| 1 | 1 | 3 |
| 3 | 3 | 4 |
| 7 | 7 | 7 |

## Why the pushes are bounded

Every push belongs to a left edge that the walk enters, and an edge is at most as long as the height of the tree. So the kth value costs at most k visits and k plus the height pushes, and the stack holds at most the height.

That bound is what makes the walk affordable on a shape that may be a chain: the stack grows with the height, not with the size.

## Sorting the whole tree

Reading every value and sorting it answers the same question for the price of the whole tree. On the lesson tree the third value costs three visits by the walk and seven by the sort, and on a tree of ten thousand values the difference is between three and ten thousand.

The sort is not wrong, and it is worth writing once to see the difference. It is the version to avoid when the tree already promises the order.

## The two ends of the cost

- A small k is cheap on any shape, because the walk stops early.
- The largest k is the whole walk, because every value has to be emitted.
- A chain costs the most pushes, because its left edge is as long as the tree is tall.

![Diagram: visits and pushes](../diagrams/kth-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A visit is one value emitted] --> B[The kth value costs k visits]
  B --> C[A push is one node remembered]
  C --> D[The stack holds at most the height]
  D --> E[Sorting costs the whole tree]
```

</details>

## Where to read next

[What the stack holds](kth-stop.md) follows the loop step by step, and [the ledger](../worked-examples/kth-ledger.md) records every count this row prints.
