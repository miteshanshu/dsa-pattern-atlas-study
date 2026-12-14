[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the first row

Every number below is printed by the row's demo, which builds the trees, runs the readings and prints what they counted.

## The lesson tree

Seven values are inserted in the order fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Question | Answer |
| --- | --- |
| Walk in order | 20, 30, 40, 50, 60, 70, 80 |
| Nodes and height | 7 and 2 |
| Smallest and largest | 20 and 80 |
| Steps to both extremes | 4 |
| Steps to find 40 | 3 |
| Steps to miss 45 | 3 |
| Visits to walk | 7 |
| Visits to check | 7 |

The walk and the check cost the same because both read every node once. The search is cheaper because it follows one side at a time, and a miss costs the same as a hit at the same depth.

## The wrong shape

The shape is built from the level-order array `[10, 5, 15, null, null, 6, 20]`, which puts the six under the fifteen as its left child.

| Question | Answer |
| --- | --- |
| Walk in order | 5, 10, 6, 15, 20 |
| Visits to walk | 5 |
| Cheap reading | accepts |
| Bounded reading | refuses |
| First violation | value 6 outside (10, 15) |
| Inversions in the order | 10 and 6 |

The cheap reading accepts the shape after five visits, one per node, and the bounded reading refuses it at the six. The inversion is the same fact read from the order instead of from the bounds.

## The repeated value

A second shape repeats the root's value on its left: `[10, 5, 15, 10, null, null, 20]`.

| Question | Answer |
| --- | --- |
| Cheap reading | refuses |
| Bounded reading | refuses |
| First violation | value 10 outside (none below, 5) |

Both readings refuse this one, and they refuse it at the same node. The message writes the lower end as none below, because the node sits on the path where nothing smaller has been seen.

![Diagram: the ledger](../diagrams/bp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven values inserted] --> B[Inorder reads them sorted]
  B --> C[Two levels of height]
  C --> D[Four steps to the two extremes]
  D --> E[Three steps to find a value]
  E --> F[One visit per node to check]
```

</details>

## Where to read next

[The practice route](../problem-sets/bp-practice.md) uses the two readings on real problems, and [the note](../notes/01-bst-properties.md) explains the rule behind the numbers.
