[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the eleventh row

Every number below is printed by the row's demo, which asks one tree for the predecessor of five values by two routes and runs both practice problems on their official examples.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Value | Predecessor | Steps | Path | The walk's visits |
| --- | --- | --- | --- | --- |
| 50 | 40 | 2 | 50, 40 | 5 |
| 40 | 30 | 3 | 50, 30, 40 | 6 |
| 20 | none | 3 | 50, 30, 20 | 7 |
| 80 | 70 | 3 | 50, 70, 80 | 2 |
| 45 | none | 3 | 50, 30, 40 | 5 |

The walk finds forty for the value forty-five, because the walk answers the nearest value below the target, and the descent finds nothing because forty-five has no predecessor.

## The two routes side by side

| Question | Answer |
| --- | --- |
| The routes of 50 | descent 40 in 2 steps, walk 40 in 5 visits |
| The routes of 40 | descent 30 in 3 steps, walk 30 in 6 visits |
| The recursion for 40 | 30 in 3 steps |
| The routes of an empty tree | descent none in 0 steps, walk none in 0 visits |

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 414 | the values three, two, one | 1 |
| 414 | the values one, two | 2 |
| 414 | the values two, two, three, one | 1 |
| 1475 | the prices eight, four, six, two, three | 4, 2, 4, 2, 3 |
| 1475 | the prices one, two, three, four, five | 1, 2, 3, 4, 5 |
| 1475 | the prices ten, one, one, six | 9, 0, 1, 6 |

The third maximum is the predecessor taken twice from the largest value, and the discount of a price is the first later price not above it, which is the same relation along a sequence.

![Diagram: the ledger](../diagrams/pd-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The predecessor is the previous value of the order] --> B[Below the node or above it]
  B --> C[The walk answers for an absent value]
  C --> D[The descent answers nothing for it]
  D --> E[A predecessor taken twice is the third maximum]
```

</details>

## Where to read next

[The practice route](../problem-sets/pd-practice.md) uses the predecessor twice on two real problems, and [the note](../notes/11-inorder-predecessor.md) explains the rule behind the counts.
