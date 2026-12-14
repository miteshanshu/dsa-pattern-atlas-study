# The ledger of cases

![Diagram: the cases the demo prints](../diagrams/bsa-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The lesson predicate] --> B[First passing candidate five]
    B[First passing candidate five] --> C[Last passing candidate four]
    C[Last passing candidate four] --> D[Four probes over eleven candidates]
    D[Four probes over eleven candidates] --> E[Thirty probes over a billion]
```

</details>

## The two directions on the lesson

| Question | Candidate |
| --- | --- |
| Smallest with a square of at least 20 | 5 |
| Largest with a square of at most 20 | 4 |

## The probes the walk needs

| Range | Probes |
| --- | --- |
| 0 to 10 | 4 |
| 1 to 1000000000 | 30 |
| 1 to 1 | 1 |

## The two practices

| Case | Answer |
| --- | --- |
| Candies 5, 8, 6 with 3 children | 5 |
| Candies 2, 5 with 11 children | 0 |
| 6 stores with types 11, 6 | 3 |
| 7 stores with types 15, 10, 10 | 5 |
| 1 store with type 100000 | 100000 |

Every number in these tables is printed by the row's demo, and the demo is checked against the saved run before the pages are written.

## Where to read next

- [The predicate is the answer](../explanations/bsa-predicate.md)
- [The two directions and their sentinels](../explanations/bsa-directions.md)
- [The practice route](../problem-sets/bsa-practice.md)
