[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the fourteenth row

## What this page records

Every number below is printed by the row's demo, which builds one lesson tree, reads it to the end with the iterator and prints the counts after every value, reads the eager form once, tries an empty tree and a chain, and runs both practice problems on their official examples.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty, eighty.

| Call | Value | Pushes | Pops | Pending |
| --- | --- | --- | --- | --- |
| construction | none | 3 | 0 | 3 |
| first | 20 | 3 | 1 | 2 |
| second | 30 | 4 | 2 | 2 |
| third | 40 | 4 | 3 | 1 |
| fourth | 50 | 6 | 4 | 2 |
| fifth | 60 | 6 | 5 | 1 |
| sixth | 70 | 7 | 6 | 1 |
| seventh | 80 | 7 | 7 | 0 |

Seven pushes and seven pops for seven values, and the pending count never passes three, which is the height of the tree.

## The other shapes

| Question | Answer |
| --- | --- |
| The eager form's reads before the first value | 7, and its first value is 20 |
| An empty tree | no value, 0 pushes |
| A chain of one to seven | 1 pending before the first value, and 1 after it |

The chain keeps one value pending at every step, because a chain has one left edge at a time.

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 173 | the judge's tree of seven values | 20, then 30, with more to come |
| 284 | the values 1, 2 and 3 | peek 1, next 1, peek 2, next 2, hasNext true, next 3, hasNext false |

The second problem's answers show the whole shape of a peek: the value seen twice, then consumed once.

![Diagram: the ledger](../diagrams/it-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three pushes before the first value] --> B[One push per node over the walk]
  B --> C[The pending count is the height]
  C --> D[The eager form reads seven first]
```

</details>

## Where to read next

[The practice route](../problem-sets/it-practice.md) uses the two problems on this page, and [the note](../notes/14-bst-iterator.md) explains the stack behind the counts.
