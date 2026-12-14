# The ledger

The ledger records what the demo prints, case by case, so every number in the row traces to a run.

## The cases

| Intervals | Merged | Pieces |
| --- | --- | --- |
| 1-3, 2-6, 8-10, 15-18 | 1-6, 8-10, 15-18 | 3 |
| 1-2, 2-3 | 1-3 | 1 |
| 1-4, 2-3 | 1-4 | 1 |
| 1-2, 5-6 | 1-2, 5-6 | 2 |
| 4-9 | 4-9 | 1 |
| a hundred intervals | - | 17 |

## What each case shows

The lesson is the case the row is built around: one join at the front, then two intervals that stand alone.

The touching pair is the boundary case: 2 is shared, so the union is one interval.

The nested case shows that an inner interval adds nothing: the outer end is already further right.

The pair with a gap shows the other side of the boundary: 2 and 5 are apart, so nothing joins.

The single interval is the empty problem: it is its own answer.

The hundred-interval case is the largest the row prints, and it merges to 17 pieces. The merged list is a dash because the demo prints only how many pieces come out.

## The insertions

Inserting 2-5 into 1-3 and 6-9 gives 1-5 and 6-9, and inserting 4-8 gives 1-3 and 4-9. Both are printed twice, once from the one-pass reading and once from the append-and-merge reading, so the ledger is also the record that the two agree.

![Diagram: the ledger](../diagrams/mrg-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo cases] --> B[The lesson leaves three]
    B --> C[Touching leaves one]
    C --> D[A gap keeps two]
    D --> E[A hundred leave seventeen]
```

</details>
