# The ledger

## What the demo prints

| Case | Merged | Gaps |
| --- | --- | --- |
| lesson | 3 | 4-6 |
| three | 4 | 3-4 |
| touching | 2 | none |
| apart | 2 | 2-4 |
| copies | 3 | none |
| nested | 3 | none |
| empty | 0 | none |

| Case | Length | Moment and busy |
| --- | --- | --- |
| lesson | 2 | 2, then 2 |
| three | 1 | 5, then 2 |
| touching | 0 | 3, then 1 |
| apart | 2 | 4, then 1 |
| copies | 0 | 3, then 3 |
| nested | 0 | 4, then 2 |
| empty | 0 | 0, then 0 |

The merged column is how many intervals the k-way merge produced, the gaps column is what every schedule is free over, and the length is their total. The last column names the moment the run asks about and then how many schedules are busy there: moment 2 with 2 busy for the lesson, moment 5 with 2 for three schedules, moment 3 with 1 for touching, moment 4 with 1 for apart, moment 3 with 3 for copies, moment 4 with 2 for nested, and moment 0 with none for the empty list.

## The single schedule

Merging 1 to 3, 3 to 5 and 7 to 9 against itself prints 1-5 and 7-9, which is the absorb rule with the touching pair joined and the gap kept.

## What the practice prints

23 prints 1, 1, 2, 3, 4, 4, 5 and 6 for the three lists 1 4 5, 1 3 4 and 2 6. 352 prints 1-3 and 6-7 after the numbers 1, 3, 7, 2 and 6 arrive in that order.

## What is checked rather than printed

Two hundred random schedules are checked against marking every instant as busy, so the gaps and their total are compared with a reading that shares no code with the merge, and the busy count is checked at named moments. Nothing in this ledger is worked out by hand: every number above is what the run printed.

![Diagram: the ledger](../diagrams/eft-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Lesson merged 3] --> B[Gaps 4-6]
    B[Gaps 4-6] --> C[Touching pair has no gap]
    C[Touching pair has no gap] --> D[Three copies busy at 3]
    D[Three copies busy at 3] --> E[Empty has nothing]
```

</details>
