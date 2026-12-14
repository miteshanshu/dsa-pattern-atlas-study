[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Greedy | Table |
| --- | --- | --- |
| the lesson activities | 4 | 4 |
| one activity | 1 | 1 |
| two overlapping | 1 | 1 |
| two in a row | 2 | 2 |
| a thousand activities | 181 | 181 |

| Case | Steps |
| --- | --- |
| the lesson activities | 11 |
| one activity | 1 |
| two overlapping | 2 |
| two in a row | 2 |
| a thousand activities | 1000 |

The steps are the activities the greedy reading looked at, so they are the activities in the list. The table and the count agree on every unweighted case, which is what the exchange argument promises.

## The weighted case and the thousand run

Three activities 1 to 3, 2 to 4 and 3 to 5 with weights 1, 100 and 1 take two by the count, worth 2, and one by the table, worth 100, in three steps. A thousand activities with random weights give 181 by the count and 1228 by the table, and the table walked 10763 steps over the ends already seen, which is the price of asking the weighted question.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 646 | 2 and 3 |
| 1235 | 120, 150 and 6 |

Both are checked against an exhaustive search over every subset rather than against the reading they are supposed to agree with. The pair 1 to 2 and 2 to 3 shows why the two problems need separate checks: it counts as two activities here, because an activity may start when another ends, and as one chain in 646, because a pair needs a strictly larger left end.

![Diagram: the lesson cases and the counts behind them](../diagrams/asl-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[The count and the table agree]
  B[The count and the table agree] --> C[Except when weights differ]
  C[Except when weights differ] --> D[Steps are the activities read]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/02-activity-selection.md)
- [The count or the table](../comparisons/asl-forms.md)
- [Practice route](../problem-sets/asl-practice.md)
