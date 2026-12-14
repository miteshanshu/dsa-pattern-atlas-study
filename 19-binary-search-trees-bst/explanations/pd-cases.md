[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The two cases of a predecessor

## Below the node

When a node has a left subtree, every value there is smaller than the node and larger than every ancestor the node lies right of. The previous value of the order is therefore the largest value of that subtree, which is its rightmost value.

On the lesson tree the predecessor of fifty is found by going left to the thirty and then right once to the forty, which costs two steps.

## Above the node

When a node has no left subtree, the previous value cannot be below it, so it is above. Every ancestor larger than the node is ruled out, and the answer is the last ancestor smaller than the node whose right side holds it.

| Value | Left subtree | Answer | Steps |
| --- | --- | --- | --- |
| 50 | 30 with a right child | 40 | 2 |
| 40 | none | 30 | 3 |
| 20 | none | none | 3 |
| 80 | none | 70 | 3 |

## The record

The record is the last node the descent went right from, because that is the smallest ancestor larger than the value's side, and it is overwritten only when the descent moves right. The trace of forty is fifty, then thirty, then forty, and the record is the thirty.

## The mirror of the successor

The successor row keeps the last node it went left from; this row keeps the last node it went right from. The two records are the two neighbours of a value, and a descent that keeps both answers both questions in one pass.

![Diagram: below or above](../diagrams/pd-cases.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The node has a left subtree] --> B[The rightmost value below is the predecessor]
  B --> C[The node has none]
  C --> D[The last ancestor it went right from]
  D --> E[The two records are the two neighbours]
```

</details>

## Where to read next

[The walk](pd-walk.md) reaches the same answer another way, and [the ledger](../worked-examples/pd-ledger.md) records every count this row prints.
