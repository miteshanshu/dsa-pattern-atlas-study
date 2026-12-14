[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Sort and heap or a scan

## Two readings of the same choice

| Reading | Keeps | Work |
| --- | --- | --- |
| a sort and a max heap | the profits of the affordable projects | projects times log of projects |
| a scan every round | a flag per project, looked at again | rounds times projects |

Both fund the largest affordable profit each round, and both stop when nothing is affordable, so both were checked against a search that tries every order of the projects on small inputs. What differs is what they remember and what they charge.

## When each one wins

The sort and heap is the one to reach for when the project list is long and the rounds are many, because every project is pushed once and every round costs one heap read. It is also the reading that works when the projects arrive in no order at all, since the sort puts them in the order the capital will reach them.

The scan is the one to reach for when the rounds are few, when the list is short enough that a walk is cheaper than a sort, or when the projects are already sorted and the point is to avoid the heap. It has the smaller constant and the larger cost, and on a thousand projects it looked at every project in every round.

## What they cost on the lesson runs

On the five small cases the two readings agreed on the capital every time, including the case where nothing was affordable, which both answered with the starting capital and no round at all. On a thousand projects with 200 rounds the sort and heap reading pushed 1000 projects and popped 200, where the scan reading looked at 200000 projects, and both ended at 8948.

![Diagram: two readings, one choice each round](../diagrams/ipo-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The sort keeps the open prefix] --> B[The scan re-reads every project]
  B[The scan re-reads every project] --> C[Both fund the largest profit]
  C[Both fund the largest profit] --> D[Both stop when nothing is open]
```

</details>

## Where to read next

- [Why the largest affordable profit is right](../explanations/ipo-frontier.md)
- [The reading without a heap](../explanations/ipo-scan.md)
- [The row that teaches the reading](../notes/20-ipo-project-selection.md)
