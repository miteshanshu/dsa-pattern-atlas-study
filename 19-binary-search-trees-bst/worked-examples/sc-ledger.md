[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the tenth row

Every number below is printed by the row's demo, which asks one tree for the neighbours of five values and runs both practice problems on their official examples.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Value | Successor | Steps | Predecessor | Steps |
| --- | --- | --- | --- | --- |
| 50 | 60 | 2 | 40 | 2 |
| 40 | 50 | 3 | 30 | 3 |
| 20 | 30 | 3 | none | 3 |
| 80 | none | 3 | 70 | 3 |
| 45 | none | 3 | none | 3 |

## The paths and the pairs

| Question | Answer |
| --- | --- |
| The path of the successor of 50 | 50, 60 |
| The path of the successor of 40 | 50, 30, 40 |
| The path of the successor of 20 | 50, 30, 20 |
| The path of the successor of 80 | 50, 70, 80 |
| Both neighbours of 40 | predecessor 30 in 3 steps, successor 50 in 3 steps |
| Both neighbours of 50 | predecessor 40 in 2 steps, successor 60 in 2 steps |
| Both neighbours of an empty tree | predecessor none in 0 steps, successor none in 0 steps |

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 744 | the letters c, f, j with the target a | c |
| 744 | the same letters with the target c | f |
| 744 | the letters x, x, y, y with the target z | x |
| 1315 | the fifteen-node tree | 18 |

The letters of the first problem are sorted, so the smallest letter greater than a target is its successor, and the wrap is the case a tree does not have: the successor of the largest value is the smallest.

![Diagram: the ledger](../diagrams/sc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The successor is the next value of the order] --> B[Below the node or above it]
  B --> C[The ancestor is recorded on the way down]
  C --> D[The predecessor is the mirror]
  D --> E[An absent value has no neighbour]
```

</details>

## Where to read next

[The practice route](../problem-sets/sc-practice.md) uses the successor and the ancestors on two real problems, and [the note](../notes/10-inorder-successor.md) explains the rule behind the counts.
