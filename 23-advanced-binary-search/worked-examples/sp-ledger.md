# The ledger of cases

## The cases the demo prints

Every number below is printed by the row's demo, and a cell the demo does not print is a dash. The row's own array is seven, two, five, ten and eight.

| Case | What it shows | Value |
|---|---|---|
| Pieces at a limit of eighteen | The greedy count | 2 |
| Largest sum for two pieces | The smallest limit that fits | 18 |
| Largest sum for three pieces | A tighter budget | 14 |
| Loads at eighteen | Fourteen and eighteen | 2 |

## The edges worth naming

A single element with one piece answers that element itself, because the limit has to hold it alone. More pieces than elements has no cut at all, since every piece must hold at least one element, and the row refuses that case before the search.

A limit below the largest element is not a candidate, because an element cannot be split between two pieces. That is why the floor of the range is the largest element.

## The practice cases

The first practice problem's official examples answer eighteen and nine. The second is the case where the array one to five splits into a run of three and a run of two, and the answer is the larger of the two sums. The second problem's official examples answer two and three, and both are cases where the bounded array has to fall away from the middle on both sides.

| Case | What it shows | Value |
|---|---|---|
| Split, first example | Five elements, two pieces | 18 |
| Split, second example | Five elements, two pieces | 9 |
| Bounded array, first example | Four cells, middle index | 2 |
| Bounded array, second example | Six cells, second index | 3 |

## Reading the ledger

The two tables together are the row's claim: the count is a fill in the given order, it is monotone in the limit, and the first limit that passes is the answer. A number that is not in these tables does not belong in the row's prose.

![Diagram: the ledger of cases](../diagrams/sp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Cases] --> B[The demo array]
    B --> C[One element, one piece]
    C --> D[More pieces than elements]
    D --> E[The largest element as floor]
    E --> F[Every value printed by the demo]
```

</details>

## Where to read next

- [Split array largest sum](../notes/10-split-array-largest-sum.md)
- [The practice route](../problem-sets/sp-practice.md)
- [Chapter 23](../README.md)
