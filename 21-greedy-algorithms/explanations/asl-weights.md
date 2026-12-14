[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# When a weight changes the reading

## The count is not the total

The exchange argument says the earliest end is safe when every activity counts the same, because the only thing an activity gives the rest of the plan is the time it frees. Once activities carry different weights, that is no longer true: a short activity that ends early can be worth almost nothing, and a longer one that ends later can be worth everything.

So the order stays the same and the reading changes. Sorting by the end is still right, because the end is what decides which activities can follow which, but the choice is no longer one activity at a time: the table holds the best total up to every end, and the activity under consideration is either taken with the best total that finished by its start, or left out.

## What a step looks like

| Moment | What happens | Cost |
| --- | --- | --- |
| an activity is placed | the table up to its end | one write |
| the best before it | the last end at or before its start | one search |
| with it | its weight plus that total | one addition |
| without it | the total just before | one read |

## The lesson case

Three activities 1 to 3, 2 to 4 and 3 to 5 with weights 1, 100 and 1 are the whole lesson in one line. The greedy count takes 1 to 3 and then 3 to 5, which is two activities worth 2, and the table takes 2 to 4 alone, which is one activity worth 100. The count reading is not wrong about the count; it is answering a different question.

## When the table is worth it

The table costs a search per activity over the ends already seen, which a binary search makes the logarithm of the activities, and it needs the activities in hand. The greedy count is one pass after the sort and answers only the count. Choose the count for the count and the table for the total, and say which question the problem is asking before choosing.

![Diagram: the same order, a different reading](../diagrams/asl-weights.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort by the end as before] --> B[Keep the best total up to each end]
  B[Keep the best total up to each end] --> C[Take it or leave it]
  C[Take it or leave it] --> D[A weight can beat an early end]
```

</details>

## Where to read next

- [Why the earliest end is safe](asl-end.md)
- [The count or the table](../comparisons/asl-forms.md)
- [The row that teaches the reading](../notes/02-activity-selection.md)
