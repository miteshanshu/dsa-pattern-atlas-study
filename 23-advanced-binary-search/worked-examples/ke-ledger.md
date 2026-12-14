# The ledger of cases

## The cases the demo prints

Every number below is printed by the row's demo, and a cell the demo does not print is a dash. The row's own piles are four, nine, five and twelve.

| Case | What it shows | Value |
|---|---|---|
| Hours at a rate of six | The sum of ceilings | 6 |
| Rate for six hours | The smallest rate that fits | 6 |
| Rate for five hours | A tighter budget | 9 |
| Each pile at six | One, two, one, two | 4 |

## The edges worth naming

A single pile with one hour answers that pile's own size, because the rate has to clear it in one hour. Fewer hours than piles has no rate at all, since every pile costs at least one hour, and the row refuses that case before the search.

A rate below the largest pile is a real candidate, which is why the floor of the range is one. That is the difference from the packing rows: nothing here is split, so a small rate is only slow, not impossible.

## The practice cases

The first practice problem's official examples answer four and thirty. The second one is the case where the hours equal the number of piles, so the answer is the largest pile. The second problem's official examples both answer sixteen, which is the case where two different mechanics share the work.

| Case | What it shows | Value |
|---|---|---|
| Koko, first example | Eight hours, four piles | 4 |
| Koko, second example | Five hours, five piles | 30 |
| Repair, first example | Four ranks, ten cars | 16 |
| Repair, second example | Three ranks, six cars | 16 |

## Reading the ledger

The two tables together are the row's claim: the count is a sum of ceilings, it is monotone in the rate, and the first rate that passes is the answer. A number that is not in these tables does not belong in the row's prose.

![Diagram: the ledger of cases](../diagrams/ke-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Cases] --> B[The demo piles]
    B --> C[One pile, one hour]
    C --> D[Fewer hours than piles]
    D --> E[The largest pile as ceiling]
    E --> F[Every value printed by the demo]
```

</details>

## Where to read next

- [Koko eating bananas](../notes/08-koko-eating-bananas.md)
- [The practice route](../problem-sets/ke-practice.md)
- [Chapter 23](../README.md)
