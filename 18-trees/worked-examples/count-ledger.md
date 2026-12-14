[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one count

## The tree

The six-node tree holds one at the root, two and three below it, and four, five and six under the two. Its heights are three on the left of the root and two on the right.

## The visits

| Visit | Node | Left height | Right height |
| --- | --- | --- | --- |
| 1 | one | two | one |
| 2 | two | one | one |
| 3 | three | zero | zero |

At the first visit the left height is larger, so the right subtree is perfect with three nodes and the walk descends into the left. At the second the two heights are equal, so the left subtree is perfect with one node and the walk descends into the right. At the third both heights are zero, so both sides are empty and the count of this piece is one.

## The arithmetic

The first visit adds three and the second adds one, and the third returns one. Read from the bottom up, the count is one at the third visit, one plus one at the second, and three plus two at the first: six nodes.

## The plain walk

The same tree counted by visiting every node takes six steps rather than three, and it reads nothing but the two references of each node.

## What the ledger shows

Each visit answers one perfect subtree and descends one level, so the number of visits is the height and the number of perfect subtrees equals it. A perfect tree of seven nodes visits three times too, because its rightmost path is the only one walked.

![Diagram: the visits in order](../diagrams/count-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Left two, right one] --> B[The right is perfect]
  B --> C[Descend left]
  C --> D[Equal heights again]
  D --> E[Three visits for six nodes]
```

</details>
