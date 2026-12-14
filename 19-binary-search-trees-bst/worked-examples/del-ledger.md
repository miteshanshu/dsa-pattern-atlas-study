[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the fourth row

Every number below is printed by the row's demo, which removes one value at a time from a fresh copy of the lesson tree.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Removal | Result | Size | Steps | Replacements |
| --- | --- | --- | --- | --- |
| 20, a leaf | 30, 40, 50, 60, 70, 80 | 6 | 3 | 0 |
| 30, two children | 20, 40, 50, 60, 70, 80 | 6 | 3 | 1 |
| 50, the root | 20, 30, 40, 60, 70, 80 | 6 | 4 | 1 |
| 45, not present | unchanged | 7 | 3 | 0 |

The root's removal reports a root of sixty, and the same removal by predecessor reports forty.

## The neighbours

| Query | Answer | Steps |
| --- | --- | --- |
| Successor of 50 | 60 | 3 |
| Predecessor of 50 | 40 | 3 |
| Successor of 40 | 50 | 3 |

## The edges

| Case | Result |
| --- | --- |
| Remove the only node | empty |
| Remove from an empty tree | empty |
| Remove the largest value | 20, 30, 40, 50, 60, 70 |

![Diagram: the ledger](../diagrams/del-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Remove a leaf in three steps] --> B[Remove a parent in three]
  B --> C[Remove the root in four]
  C --> D[The predecessor gives another tree]
  D --> E[A missing value changes nothing]
```

</details>

## Where to read next

[The practice route](../problem-sets/del-practice.md) uses the removal and the replacement on two real problems, and [the note](../notes/04-delete-in-bst.md) explains the rule behind the counts.
