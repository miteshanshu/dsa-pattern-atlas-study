[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Plan | Intervals |
| --- | --- | --- |
| AAABBB n2 | AB-AB-AB | 8 |
| AAABBB n3 | AB--AB--AB | 10 |
| ACABDB n1 | ABABCD | 6 |
| A n2 | A | 1 |
| ABCDE n100 | ABCDE | 5 |
| AAAAA n2 | A--A--A--A--A | 13 |

| Case | Idles | Pops |
| --- | --- | --- |
| AAABBB n2 | 2 | 6 |
| AAABBB n3 | 4 | 6 |
| ACABDB n1 | 0 | 6 |
| A n2 | 0 | 1 |
| ABCDE n100 | 0 | 5 |
| AAAAA n2 | 8 | 5 |

| Case | Waits | Releases |
| --- | --- | --- |
| AAABBB n2 | 4 | 4 |
| AAABBB n3 | 4 | 4 |
| ACABDB n1 | 2 | 2 |
| A n2 | 0 | 0 |
| ABCDE n100 | 0 | 0 |
| AAAAA n2 | 4 | 4 |

Every plan in the table runs each task exactly as many times as the input holds it, and no task appears twice within its cooldown. A dash is an interval that idles.

## The formula beside every plan

| Case | Plan | Formula |
| --- | --- | --- |
| AAABBB n2 | 8 intervals | 8 |
| AAABBB n3 | 10 intervals | 10 |
| ACABDB n1 | 6 intervals | 6 |
| A n2 | 1 interval | 1 |
| ABCDE n100 | 5 intervals | 5 |
| AAAAA n2 | 13 intervals | 13 |

The formula and the schedule agree on every lesson case, which is the point of keeping both in the row: the schedule shows what happens, the formula shows why the length is what it is.

## The thousand task run

A thousand tasks over twenty-six labels with a cooldown of seven took 1000 intervals with no idle, 1000 pops, 974 waits and 974 releases. Twenty-six labels are more than seven, so there is always an allowed task and the schedule never idles; the 974 waits are the copies that had a copy left after them.

![Diagram: the lesson cases and the counts behind them](../diagrams/ts-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Lesson cases from the demo] --> B[The plan shows the order]
  B[The plan shows the order] --> C[The formula gives the length]
  C[The formula gives the length] --> D[Both agree on every case]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/16-task-scheduler.md)
- [Heap and queue, formula or a scan](../comparisons/ts-forms.md)
- [Practice route](../problem-sets/ts-practice.md)
