[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The two readings and the sort that feeds them

## Three orders, one question

| Order | What it decides |
| --- | --- |
| by profit | which jobs are worth taking |
| by deadline | where a job may go |
| by the gap a task leaves | what has to be true before it starts |

The row's rule sorts by profit and lets the deadline decide placement. Sorting by deadline answers a different question and gives a feasible but poor schedule. The practice's energy problem sorts by a computed gap, which is the same shape of idea applied to a different constraint: the order comes from what each job demands of the thing that is running out.

## The two ways to find a slot

| Reading | Steps on the lesson | Steps on a thousand |
| --- | --- | --- |
| a slots array | 8 | 119339 |
| a parent array | 5 | 1000 |

Both give the same profit and take the same jobs. The difference is the walking: the slots array steps back over taken slots one at a time, and the parent array jumps over them. On small deadlines the walk is nothing; on a thousand jobs with four hundred slots it is two orders of magnitude of work that buys no answer.

## Where the cap matters

A deadline past the last slot has to be read as the last slot. Without the cap the reading walks off the end of the array, and a check that forgets the cap counts a set of jobs as schedulable in more slots than exist. That is the mistake the search oracle made first: five jobs with generous deadlines looked feasible in four slots, and the disagreement with the reading was the oracle's fault rather than the reading's.

## What the two practice readings share

2037 seats students in seats: both lists are sorted and paired in order, which is the smallest possible slot allocation, and the exchange argument is the same one. 1665 orders tasks by the gap between what each spends and what it needs, which is the row's idea that the order comes from a number computed per job.

Neither problem has a deadline, and that is worth saying: the row's rule is about a resource that is consumed in a fixed order, and the practice shows the same reasoning where the resource is distance or energy instead of slots.

![Diagram: Three orders and two ways to find a slot](../diagrams/jseq-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort by profit] --> B[The deadline decides where a job goes]
  B[The deadline decides where a job goes] --> C[The slots array walks back]
  C[The slots array walks back] --> D[The parent array jumps]
  D[The parent array jumps] --> E[The same jobs, far fewer steps]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/05-job-sequencing-with-deadlines.md)
- [Why the latest free slot is safe](../explanations/jseq-slots.md)
- [The parent array that jumps to a free slot](../explanations/jseq-union.md)
- [The ledger of this row](../worked-examples/jseq-ledger.md)
- [Sorting + Slot Allocation](../../patterns/sorting-slot-allocation.md)
