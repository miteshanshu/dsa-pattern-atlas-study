[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the sixth row

Every number below is printed by the row's demo, which validates five shapes and runs both practice problems on their official examples.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Reading | Answer | Visits |
| --- | --- | --- |
| Bounded | valid | 7 |
| Ordered recursion | valid | 7 |
| Ordered loop | valid | 7 |

A valid shape is read whole by every reading, because nothing can stop it early.

## The wrong shape

Ten at the root, five on the left, fifteen on the right, six on the left of the fifteen, twenty on the right of the fifteen.

| Reading | Answer | Visits |
| --- | --- | --- |
| Children only | accepted | 7 |
| Bounded | refused | 4 |
| Ordered | refused | 3 |

| Question | Answer |
| --- | --- |
| Bounded message | value 6 outside (10, 15) |
| The walk in order | 5, 10, 6, 15, 20 |
| Ordered message | 6 after 10 |

## The small shapes

| Shape | Reading | Answer | Visits |
| --- | --- | --- | --- |
| 10, 10, 15 | Bounded | refused | 2 |
| 10, 10, 15 | Ordered | refused | 2 |
| One node, 42 | Bounded | valid | 1 |
| Empty | Bounded | valid | 0 |
| Empty | Ordered loop | valid | 0 |

The repeated shape is refused because the interval is open, and the message says so: `value 10 outside (none below, 10)`.

## The two problems

| Problem | Example | Answer | Nodes read |
| --- | --- | --- | --- |
| 938 | the range 7 to 15 | 32 | 5 |
| 938 | the range 6 to 10 | 23 | 6 |
| 938 | the first tree without the bounds | 32 | every node |

The first range is asked of the tree `[10, 5, 15, 3, 7, null, 18]`, which has six nodes, and the second of `[10, 5, 15, 3, 7, 13, 18, 1, null, 6]`, which has nine. The three is skipped by the first range, because the five is below it and its left subtree is smaller still.

The two exchanged values are put back on both official shapes: `[1, 3, null, null, 2]` comes back as `[3, 1, null, null, 2]`, and `[3, 1, 4, null, null, 2]` comes back as `[2, 1, 4, null, null, 3]`. Both walks read every node.

![Diagram: the ledger](../diagrams/val-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A valid shape costs one visit per node] --> B[A wrong shape stops early]
  B --> C[The bounded reading stops at the six]
  C --> D[The order stops one visit sooner]
  D --> E[The range sum reads only what it must]
```

</details>

## Where to read next

[The practice route](../problem-sets/val-practice.md) uses both readings on two real problems, and [the note](../notes/06-validate-bst.md) explains the rule behind the counts.
