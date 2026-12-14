[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Rooms |
| --- | --- |
| three overlapping | 2 |
| two apart | 1 |
| all at once | 3 |
| touching ends | 1 |
| nested | 2 |
| a thousand meetings | 26 |

| Case | Pushes | Pops | Moves |
| --- | --- | --- | --- |
| three overlapping | 3 | 1 | 4 |
| two apart | 2 | 1 | 3 |
| all at once | 3 | 0 | 3 |
| touching ends | 2 | 1 | 3 |
| nested | 3 | 1 | 4 |
| a thousand meetings | 1000 | 993 | 1993 |

The two readings gave the same number of rooms on every case. A push is one meeting taking a room and a pop is one room being freed, so the pushes are every meeting and the pops are the meetings that had ended before the last one started. The moves are one per start and one per end the sweep passed.

## The thousand meeting run

A thousand meetings with starts from 0 to 999 and lengths from 1 to 20 needed 26 rooms. The heap pushed all 1000 meetings and freed 993 rooms, which leaves 7 rooms in use at the end, and the sweep looked at 1993 starts and ends. The largest count was the same in both readings, and it is the same as a count taken at every start.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 1851 | 3, 3, 1, 4 and 2, -1, 4, 6 |
| 1094 | false and true |

Both are checked against a reading of their own rules rather than against the method they are supposed to agree with: 1851 against a search over every interval for each query, and 1094 against a plain ride over the route.

![Diagram: the lesson cases and the counts behind them](../diagrams/room-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[Both readings give the same rooms]
  B[Both readings give the same rooms] --> C[Pushes are the meetings]
  C[Pushes are the meetings] --> D[Pops are the rooms freed]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/21-meeting-rooms-ii.md)
- [A heap of ends or a sweep](../comparisons/room-forms.md)
- [Practice route](../problem-sets/room-practice.md)
