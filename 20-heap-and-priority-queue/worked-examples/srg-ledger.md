[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Lists | Range |
| --- | --- |
| the three lesson lists | 20 to 24 |
| 1, 2, 3 three times | 1 to 1 |
| 10 and 11 | 10 to 11 |
| 5, 7, 9 | 5 to 5 |
| the overlapping lists | 1 to 3 |

| Lists | Pops | Pushes | Ranges |
| --- | --- | --- | --- |
| three lists | 9 | 11 | 9 |
| equal lists | 7 | 9 | 7 |
| 10 and 11 | 1 | 2 | 1 |
| 5, 7, 9 | 3 | 3 | 3 |

The two readings gave the same width on every row of the table. The push count is the pops minus one plus the number of lists, because every head that comes off is replaced unless its list is finished, and every list starts with one push.

## The five hundred value run

Five lists of two hundred values, each list increasing and starting at a different place, gave a width of 2 under both readings. The heap made 931 pops and 935 pushes, and the merge reading measured 200 windows, because a covering window exists for almost every right end once the values are interleaved.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 2462 | 11 and 4 |
| 1942 | 1 and 2 |

Both are checked against a plain simulation of the rules, not against the reading they are supposed to agree with.

![Diagram: the lesson cases and the counts behind them](../diagrams/srg-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Lesson cases from the demo] --> B[The range is front to maximum]
  B[The range is front to maximum] --> C[Both readings give the same width]
  C[Both readings give the same width] --> D[The counts describe the heads moved]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/19-smallest-range-covering-k-lists.md)
- [Heap and window or a merge](../comparisons/srg-forms.md)
- [Practice route](../problem-sets/srg-practice.md)
