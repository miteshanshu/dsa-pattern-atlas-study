# The ways to merge the schedules

## What each one keeps

| Reading | What it keeps | The cost |
| --- | --- | --- |
| Heap merge | One front per schedule | Intervals times log k |
| Collect and sort | Every interval at once | The sort of all of them |
| Pairwise rounds | Two schedules at a time | Rounds over the intervals |

## Where they agree

All three produce the same merged list, so the gaps are identical. The heap and the sort both read every interval once before the scan, and the pairwise rounds read an interval once per round it survives.

## Where they differ

The heap keeps only k fronts in memory and needs the schedules to be sorted. Collecting and sorting ignores the order the schedules arrived in but keeps every interval at once. The pairwise rounds are the simplest to write and the slowest when one interval survives many rounds.

## Which one to reach for

When the schedules are already sorted and there are many of them, the heap is the reading. When the schedules are few or their intervals are already in one array, the sort is simpler and no slower in practice. The pairwise rounds are for two inputs, where they are the whole answer.

## Where to read next

- [The k-way merge](../explanations/eft-kway.md)
- [Reading the gaps](../explanations/eft-gaps.md)
- [The ledger](../worked-examples/eft-ledger.md)

![Diagram: the ways to merge](../diagrams/eft-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Heap merge then one scan] --> B[Collect all and sort]
    B[Collect all and sort] --> C[Merge in pairwise rounds]
    C[Merge in pairwise rounds] --> D[Same gaps, different cost]
```

</details>
