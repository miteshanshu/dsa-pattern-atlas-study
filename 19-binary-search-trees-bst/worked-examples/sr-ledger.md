[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the second row

Every number below is printed by the row's demo, which searches the lesson tree, reads its ranges and merges two of its halves.

## The lesson tree

Seven values are inserted in the order fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Question | Answer |
| --- | --- |
| Ask for 40 | found, 3 steps |
| Ask for 45 | missing, 3 steps |
| Ask for 50 | found, 1 step |
| Ask for 20 | found, 3 steps |
| Recursion for 60 | found, 3 steps |
| Values below 50 | 3 |
| Window 35 to 65 | 40, 50, 60 |
| Visits for that window | 5 |
| Visits for the whole tree | 7 |
| Window on 45 alone | nothing, 3 visits |

The hit and the miss cost the same because both end after the last comparison. The window visits five nodes and answers three values, because the subtrees of twenty and eighty are skipped whole.

## Two halves merged

The tree split into fifty with thirty and seventy, and forty with sixty and eighty, gives two orders of three values each.

| Question | Answer |
| --- | --- |
| First order | 30, 50, 70 |
| Second order | 40, 60, 80 |
| Merged | 30, 40, 50, 60, 70, 80 |
| Two empty trees | nothing |

## The paths

| Ask | Path | Steps |
| --- | --- | --- |
| 40 | 50, 30, 40 | 3 |
| 45 | 50, 30, 40 | 3 |
| 20 | 50, 30, 20 | 3 |

The path to a missing value ends at the node where the value would have gone, which is why the miss for forty-five and the hit for forty share a path.

![Diagram: the ledger](../diagrams/sr-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven values in order] --> B[Three steps to find or miss]
  B --> C[One step at the root]
  C --> D[Three values below fifty]
  D --> E[Five visits for a window]
  E --> F[Six values merged from two trees]
```

</details>

## Where to read next

[The practice route](../problem-sets/sr-practice.md) uses the descent and the order on two real problems, and [the note](../notes/02-search-in-bst.md) explains the rule behind the counts.
