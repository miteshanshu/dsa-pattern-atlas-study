[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the third row

Every number below is printed by the row's demo, which builds the lesson tree, inserts two more values and builds the same seven values from two different orders.

## The lesson tree

Seven values are inserted in the order fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Question | Answer |
| --- | --- |
| Order | 20, 30, 40, 50, 60, 70, 80 |
| Nodes and height | 7 and 2 |
| Comparisons to build | 10 |
| Path for 90 | 50, 70, 80 |
| Height after 90 | 3 |
| Path for 10 | 50, 30, 20 |
| Height after 10 | 3 |

## Two orders, one set of values

| Stream | Height | Comparisons |
| --- | --- | --- |
| 1 to 7 in order | 6 | 21 |
| 4, 2, 6, 1, 3, 5, 7 | 2 | 10 |

The two trees hold the same seven values and read them back in the same order, and only the shape differs.

## The recursion and the duplicate

| Question | Answer |
| --- | --- |
| Recursive build order | 20, 30, 40, 50, 60, 70, 80 |
| Recursive height and comparisons | 2 and 10 |
| Duplicate stream 50, 50, 30 | 30, 50 |
| Size after the duplicate | 2 |
| Comparisons for a repeated 50 | 1 |
| Insert into an empty tree | one node, 7 |

![Diagram: the ledger](../diagrams/ins-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven values, ten comparisons] --> B[Ninety in three steps]
  B --> C[Ten in three steps]
  C --> D[A sorted stream costs twenty-one]
  D --> E[A mixed stream costs ten]
  E --> F[A duplicate changes nothing]
```

</details>

## Where to read next

[The practice route](../problem-sets/ins-practice.md) uses the insert and the arrival order on two real problems, and [the note](../notes/03-insert-in-bst.md) explains the rule behind the counts.
