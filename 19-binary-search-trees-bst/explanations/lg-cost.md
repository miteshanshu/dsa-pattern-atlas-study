[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# What the kth largest costs

## Visits and pushes again

A visit is one value emitted by the mirror walk, so the kth largest value costs exactly k visits. A push is one node remembered on the way down a right edge, so the cost in pushes is the length of the paths the walk enters.

| k | Visits | Pushes |
| --- | --- | --- |
| 1 | 1 | 3 |
| 3 | 3 | 4 |
| 7 | 7 | 7 |

The pushes are bounded by k plus the height of the tree, and the stack holds at most the height, which is the same bound the seventh row proved for the other walk.

## The chain is the interesting shape

On a chain of one to seven the largest value is the last node, so the mirror walk pushes all seven before it emits anything and the first value costs seven pushes. The smallest value of the same chain is the root and costs none.

| Shape | Question | Visits | Pushes |
| --- | --- | --- | --- |
| The lesson tree | k = 1 | 1 | 3 |
| One to seven in order | k = 1 | 1 | 7 |
| One to seven in order | k = 7 | 7 | 7 |

A sorted insertion order is therefore the worst case for this walk and the best case for the other one, which is a reminder that the shape decides the cost of a question, not the question alone.

## Sorting, and keeping a heap

Two other ways answer the same question. Reading the whole tree and sorting costs one visit per node, seven on the lesson tree. Keeping a heap of the k largest values costs a logarithm per value on every insert, which pays off only when the values arrive over time rather than sitting in a tree.

- The walk is the right tool when the tree already exists and one position is wanted.
- The sort is the right tool when the shape cannot be trusted.
- The heap is the right tool when there is no tree and the values keep arriving.

![Diagram: visits, pushes and the chain](../diagrams/lg-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The kth largest costs k visits] --> B[The pushes are the right edge]
  B --> C[A right chain is the worst shape]
  C --> D[Sorting costs the whole tree]
  D --> E[A heap pays per arriving value]
```

</details>

## Where to read next

[The mirror](lg-order.md) shows the walk at work, and [the ledger](../worked-examples/lg-ledger.md) records every count this row prints.
