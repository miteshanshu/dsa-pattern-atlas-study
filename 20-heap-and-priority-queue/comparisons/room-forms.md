[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# A heap of ends or a sweep

## Two readings of the same count

| Reading | Keeps | Work |
| --- | --- | --- |
| a sort and a min heap | one end time per room in use | meetings times log of meetings |
| a sweep of starts and ends | one count, and both sorted lists | meetings times log of meetings |

Both find the largest number of meetings in progress, and both were checked against a count taken at every start. What differs is what they need and what they charge.

## When each one wins

The heap is the one to reach for when the meetings arrive as a stream, because it only ever needs the end times of the meetings that are already running, and a room can be freed the moment its meeting ends. It is also the reading that generalises to the variants where a room is chosen by number or a meeting has to wait, which is what the practice of the row before this one did.

The sweep is the one to reach for when every meeting is in hand, when nothing has to be assigned to a particular room, and when the question is only how many rooms are needed. It pays two sorts instead of one and then needs no heap at all, and it is the easier reading to convince someone of, because the count rises at a start and falls at an end and nothing else can happen.

## What they cost on the lesson runs

On the five small cases the two readings agreed on every answer, including the touching pair, which both answered with one room. On a thousand meetings the heap pushed 1000 and freed 993, and the sweep looked at 1993 starts and ends; both answered 26.

![Diagram: two readings, one count](../diagrams/room-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The heap keeps the ends in use] --> B[The sweep keeps a count]
  B[The sweep keeps a count] --> C[Both find the largest count]
  C[Both find the largest count] --> D[Both free a room at its end]
```

</details>

## Where to read next

- [Why the peak is the answer](../explanations/room-peak.md)
- [The reading without a heap](../explanations/room-sweep.md)
- [The row that teaches the reading](../notes/21-meeting-rooms-ii.md)
