[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The mirror walk

## One walk, two directions

The walk in order visits left, node, right. Exchanging the two sides gives right, node, left, and the two walks read the same tree in opposite orders: the first increasing, the second decreasing.

Neither walk is a different algorithm. The stack holds the pending sides, the visit emits one value, and the other child is entered next. The only change is which child is followed, which is why the seventh row's code and this row's code differ in two lines.

## The lesson tree read from the top

| Step | Stack | Emitted |
| --- | --- | --- |
| Push 50, 70, 80 | 50, 70, 80 | nothing |
| Pop 80 | 50, 70 | 80 |
| Pop 70 | 50 | 80, 70 |
| Push 60, pop 60 | 50 | 80, 70, 60 |

The third value is the sixty, and it needed one more push, exactly as the forty did on the other walk.

## What the shape does

On a chain built from one to seven the tree is a right chain, so the mirror walk pushes all seven nodes before it emits the first value, and the smallest value of the same chain is the root, which the other walk finds at once.

- A shape that leans right is cheap for the smallest value and expensive for the largest.
- A shape that leans left is the other way round.
- A balanced shape costs about the height for either.

## The same walk as a question

The decreasing order is also the order in which the sums of larger values are built: reading from the largest down and keeping a running total gives every value the total of everything above it, which is what the practice problem of this row asks for. The walk that answers a position answers that question too, once the running total is written back.

![Diagram: the same walk, opposite order](../diagrams/lg-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Left, node, right reads increasing] --> B[Right, node, left reads decreasing]
  B --> C[The stack holds the pending sides]
  C --> D[A right chain is dear for the largest value]
  D --> E[A left chain is dear for the smallest]
```

</details>

## Where to read next

[What the kth largest costs](lg-cost.md) counts the visits and the pushes, and [the forms](../comparisons/lg-forms.md) compares the walk with a heap.
