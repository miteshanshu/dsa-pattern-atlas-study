# The ledger

The ledger records what the demo prints, case by case, so every number in the row traces to a run.

## The cases

| Intervals | Removals | Kept |
| --- | --- | --- |
| 1-2, 2-3, 3-4, 1-3 | 1 | 3 |
| 1-2 three times | 2 | - |
| 1-2, 2-3 | 0 | - |
| 1-10, 2-3, 4-5, 6-7 | 1 | - |
| 5-9 | 0 | 1 |
| a hundred intervals | 36 | - |

## What each case shows

The lesson is the smallest case with a real choice: the three short intervals stay and [1, 3] goes, which is one removal and three kept, and the search agrees.

The three copies show that identical intervals cannot both stay: one is kept and two are removed.

The touching pair is the boundary case: nothing is removed, because a start equal to the previous end is clear.

The nested case is the one the row is built around: the long interval goes and the three short ones stay, so the answer is one rather than three.

The single interval is the empty problem: nothing to remove, one kept.

The hundred-interval case is the largest the row prints, and the two readings both answer 36.

## The two readings on every case

Every case prints the start-side count beside the end-side count, and the hundred-interval case prints both, so the ledger is also the record that the two readings agree.

![Diagram: the ledger](../diagrams/nov-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo cases] --> B[Four intervals cost 1]
    B --> C[Touching costs nothing]
    C --> D[The long one goes]
    D --> E[A hundred cost 36]
```

</details>
