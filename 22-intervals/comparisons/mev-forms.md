# The ways to count the events

## What each one keeps

| Reading | What it keeps | The cost |
| --- | --- | --- |
| Day by day | One heap of ends | Events times log events |
| Sort and heap | The same, one pass | The sort plus the heap |
| Sorted ends | Two sorted lists | The sort, then one walk |

## Where they agree

All three answer the same count when only one event a day can be attended. The day-by-day reading and the single-pass heap are the same algorithm written two ways, and the sorted-ends walk is the count of overlaps read from the other side.

## Where they differ

The day-by-day reading can report which days were attended and can take a capacity per day, which the other two cannot without extra work. The sorted-ends walk is the cheapest when only the count is wanted and the events are already in hand. The heap is the one that answers both the count and the days.

## Which one to reach for

When the days matter, keep the heap. When only the number matters and the events are few, the sorted ends are enough. When events arrive as a stream, the heap is the only one of the three that can be fed as they come.

## Where to read next

- [The heap of end days](../explanations/mev-heap.md)
- [Why the earliest end is safe](../explanations/mev-greedy.md)
- [The ledger](../worked-examples/mev-ledger.md)

![Diagram: the ways to count](../diagrams/mev-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Day by day greedy] --> B[Sort and heap]
    B[Sort and heap] --> C[Sorted ends with a pointer]
    C[Sorted ends with a pointer] --> D[Same count, different work]
```

</details>
