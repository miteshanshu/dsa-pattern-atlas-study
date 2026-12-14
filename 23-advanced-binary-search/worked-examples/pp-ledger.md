# The ledger of cases

## The cases the demo prints

Every number below is printed by the row's demo, and a cell the demo does not print is a dash. The row's own boards are five, ten, fifteen and twenty.

| Case | What it shows | Value |
|---|---|---|
| Painters at a limit of twenty | The scan counts runs | 3 |
| Two painters | The smallest finishing time | 30 |
| Three painters | A shorter time, same row | 20 |
| Runs at a limit of thirty | The split behind the answer | 30, 20 |

## The edges worth naming

A row of one board with one painter answers that board's own length, and there is nothing to search: the floor and the ceiling are the same number. More painters than boards has no split at all, because no painter may be skipped, and the row answers that case before the search rather than during it.

A limit below the longest board is refused by the scan, not counted, because a board cannot be split between two painters. That refusal is what keeps the count honest at small candidates.

## The practice cases

The first practice problem's official examples answer three and two, the second one being the case where a single bus needs its full trip time before the first trip counts. The second problem's official examples answer one, three and minus one; the last one is the case where the trains cannot leave early enough however fast they travel.

| Case | What it shows | Value |
|---|---|---|
| Trips, first example | A mixed set of buses | 3 |
| Trips, second example | One bus, one trip | 2 |
| Speed, first example | Room to spare | 1 |
| Speed, second example | A fractional hour | 3 |
| Speed, third example | No speed is enough | -1 |

## Reading the ledger

The two tables together are the row's claim: the search returns a time that a rebuilt split can reach, and the tests around it are monotone, so the first candidate that passes is the answer. A number that is not in these tables does not belong in the row's prose.

![Diagram: the ledger of cases](../diagrams/pp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Cases] --> B[The demo boards]
    B --> C[One board, one painter]
    C --> D[More painters than boards]
    D --> E[One bus, one trip]
    E --> F[No speed is enough]
    F --> G[Every value printed by the demo]
```

</details>

## Where to read next

- [Painter's partition](../notes/07-painter-s-partition.md)
- [The practice route](../problem-sets/pp-practice.md)
- [Chapter 23](../README.md)
