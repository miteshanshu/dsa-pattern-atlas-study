[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The reading without a heap

## Scan every project, every round

A round needs one thing: the largest profit among the projects that are affordable and not yet funded. That can be answered by looking at every project, which needs no sort and no heap, only a mark on the projects already funded.

The scan reading keeps a flag per project instead of a heap, and each round walks all of them, skipping the funded ones and the ones that need more capital than there is, and keeping the best profit seen. When a round finds nothing affordable it stops, because the capital cannot grow any more.

## What happens in a round

| Moment | What happens | Cost |
| --- | --- | --- |
| a project is visited | it is skipped if funded or too expensive | one comparison |
| a project is affordable | its profit is compared with the best so far | one comparison |
| the round ends | the best is funded and its profit added | one addition |

The reading is correct for the same reason the heap reading is: it takes the largest affordable profit, and it stops exactly when no project is affordable. What it does not do is remember anything between rounds, so every round pays for the whole list again.

## When it is worth it

The scan reading is the one to reach for when there are only a few rounds, when the projects are already in memory and the list is short, or when the point is to show that the heap is not what makes the answer right. Its cost is rounds times projects, which on a thousand projects and 200 rounds was 200000 looks against 1000 pushes and 200 pops.

It is also the reading that shows why the sort earns its place: without the sort the affordable projects are scattered through the list, and the only way to find the best of them is to look at all of them.

![Diagram: one scan per round, one mark per project](../diagrams/ipo-scan.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A flag marks the funded ones] --> B[Walk every project each round]
  B[Walk every project each round] --> C[Keep the best affordable profit]
  C[Keep the best affordable profit] --> D[Fund it and add the profit]
  D[Fund it and add the profit] --> E[Stop when nothing is affordable]
```

</details>

## Where to read next

- [Why the largest affordable profit is right](ipo-frontier.md)
- [Sort and heap or a scan](../comparisons/ipo-forms.md)
- [The row that teaches the reading](../notes/20-ipo-project-selection.md)
