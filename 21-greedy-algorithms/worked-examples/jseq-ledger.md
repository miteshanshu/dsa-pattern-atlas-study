[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Profit | Taken |
| --- | --- | --- |
| the lesson jobs | 142 | 3 |
| one job | 40 | 1 |
| three jobs on one slot | 30 | 1 |
| a deadline past the slots | 110 | 2 |
| no jobs | 0 | 0 |

| Case | Slot steps | Parent steps |
| --- | --- | --- |
| the lesson jobs | 8 | 5 |
| a thousand jobs | 119339 | 1000 |

A step is one slot the reading looked at. The lesson jobs take 8 because two of them are dropped after walking back through taken slots, while the parent array answers each job in one step. The thousand-job run is the same contrast at scale: 119339 slot steps against 1000 parent steps, for the same profit of 320946 from 399 jobs.

## The thousand jobs

| Reading | Profit | Taken |
| --- | --- | --- |
| a slots array | 320946 | 399 |
| a parent array | 320946 | 399 |

The two readings are compared on the same thousand jobs and agree on both numbers, which is the check that the parent array answers the same question rather than a similar one.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 2037 | 4, 7, 4 |
| 1665 | 8, 32, 27 |

Both are checked against searches rather than against the reading they are supposed to agree with: 2037 against every way of pairing students with seats, and 1665 against every order of the tasks. The sequencing reading itself is checked against every subset of jobs, with each deadline capped at the number of slots.

## What the ledger is for

Every number here is a print from the compiled code. The two that matter most are the pair of step counts on the same thousand jobs, because they are the row's whole argument about the parent array in one line, and the profit of 142 on the lesson jobs, because it is small enough to check by hand against the five deadlines.

![Diagram: The demo cases and the two step counts](../diagrams/jseq-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[Both readings take the same jobs]
  B[Both readings take the same jobs] --> C[The parent array takes far fewer steps]
  C[The parent array takes far fewer steps] --> D[And the profit is the same]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/05-job-sequencing-with-deadlines.md)
- [The two readings and the sort that feeds them](../comparisons/jseq-forms.md)
- [Practice route: seats and energy](../problem-sets/jseq-practice.md)
- [Why the latest free slot is safe](../explanations/jseq-slots.md)
