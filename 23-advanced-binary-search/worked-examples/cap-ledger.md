# The ledger of cases

## The cases the demo prints

Every number below is printed by the row's demo, and a cell the demo does not print is a dash. The row's own weights are one to ten.

| Case | What it shows | Value |
|---|---|---|
| Days at a capacity of fifteen | The greedy fill | 5 |
| Capacity for five days | The smallest capacity that fits | 15 |
| Capacity for four days | A tighter budget | 17 |
| Loads at fifteen | Fifteen, thirteen, eight, nine, ten | 5 |

## The edges worth naming

A single package with one day answers that package's own weight, because the capacity has to carry it alone. More days than packages has no capacity at all, since every day must carry at least one package, and the row refuses that case before the search.

A capacity below the heaviest package is not a candidate, because a package cannot be split across two days. That is why the floor of the range is the heaviest package, and it is the difference from the rate row, where the floor was one.

## The practice cases

The first practice problem's official examples answer fifteen, six and three. The third is the case where every day carries a single package except the last, and the answer is the heaviest package. The second problem's official examples answer four and two, and both are cases where the batteries outnumber the machines.

| Case | What it shows | Value |
|---|---|---|
| Ship, first example | Ten packages, five days | 15 |
| Ship, second example | Six packages, three days | 6 |
| Ship, third example | Five packages, four days | 3 |
| Computers, first example | Three batteries, two machines | 4 |
| Computers, second example | Four batteries, two machines | 2 |

## Reading the ledger

The two tables together are the row's claim: the count is a fill in the given order, it is monotone in the capacity, and the first capacity that passes is the answer. A number that is not in these tables does not belong in the row's prose.

![Diagram: the ledger of cases](../diagrams/cap-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Cases] --> B[The demo weights]
    B --> C[One package, one day]
    C --> D[More days than packages]
    D --> E[The heaviest package as floor]
    E --> F[Every value printed by the demo]
```

</details>

## Where to read next

- [Capacity to ship packages](../notes/09-capacity-to-ship-packages.md)
- [The practice route](../problem-sets/cap-practice.md)
- [Chapter 23](../README.md)
