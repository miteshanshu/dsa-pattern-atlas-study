[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The count or the table

## Two readings of one order

| Reading | Keeps | Work |
| --- | --- | --- |
| a sort and one end time | the end of the last activity taken | activities times log of activities |
| a sort and a table of totals | the best total up to every end | activities times log of activities |

Both sort by the end, and both were checked against an exhaustive search over all subsets. What differs is the question they answer.

## When each one wins

The greedy count is the one to reach for when every activity counts the same and the answer is how many fit, because it is one pass and it needs only the last end. It is also the reading that generalises to the interval problems of this chapter, where the same exchange argument justifies the same sort.

The table is the one to reach for when activities carry weights, because then the earliest end is not always the best total. It costs a search per activity and a table of the activities, and it answers the total rather than the count.

## What they cost on the lesson runs

On every unweighted case the two readings gave the same answer, including the eleven lesson activities, which take four, and a thousand activities, which take 181. On the weighted lesson the greedy count took two activities worth 2 and the table took one worth 100, which is the case that separates them. On the thousand activities the table walked 10763 steps over the ends already seen.

![Diagram: the count and the table](../diagrams/asl-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The count keeps one end] --> B[The table keeps every total]
  B[The table keeps every total] --> C[Both sort by the end]
  C[Both sort by the end] --> D[A weight separates them]
```

</details>

## Where to read next

- [Why the earliest end is safe](../explanations/asl-end.md)
- [When a weight changes the reading](../explanations/asl-weights.md)
- [The row that teaches the reading](../notes/02-activity-selection.md)
