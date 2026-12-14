# Three ways to apply the updates

## What each one keeps

| Reading | What it keeps | The cost |
| --- | --- | --- |
| Write every cell | The values themselves | The range lengths |
| Two marks | One cell per mark | Updates plus length |
| Event sweep | A running count | The sort of the events |

## Where they agree

All three end with the same values when the updates are additive and every read comes after the batch. The two marks and the sweep both avoid touching every cell of a range, and the cell-by-cell write is the reading the other two are measured against.

## Where they differ

Writing every cell is the simplest and the slowest when ranges are long. The two marks cost one step per update and one per position, so they are linear in the number of updates plus the array. The event sweep answers questions about the count at a moment rather than the value at a position, and it needs the events sorted.

## Which one to reach for

When the ranges are long and the reads come after the batch, the two marks win. When the ranges are short or the array is tiny, writing the cells is clearer and no slower in practice. When the question is about moments rather than positions, the sweep is the reading.

## Where to read next

- [Two marks and a running total](../explanations/rng-marks.md)
- [The readings the marks give](../explanations/rng-readings.md)
- [Range update with a final prefix](../../patterns/range-update-final-prefix.md)

![Diagram: three ways to apply the updates](../diagrams/rng-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Write every cell of the range] --> B[Two marks and a prefix walk]
    B[Two marks and a prefix walk] --> C[Events swept with a count]
    C[Events swept with a count] --> D[Same answer, different work]
```

</details>
