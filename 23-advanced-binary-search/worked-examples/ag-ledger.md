# The walk ledger

## The row's lesson, three tasks

Workers 3, 5 and 9; tasks 4, 6 and 8; one booster worth 2. The walk tries three first, with the pool holding the three strongest workers.

| Task | Strongest free | Booster | Pool after |
| --- | --- | --- | --- |
| 8 | 9 | not spent | 3, 5 |
| 6 | 5 | spent, 5 becomes 7 | 3 |
| 4 | 3 | none left | fails |

Three fails. At two tasks the chosen pair is 4 and 6 and the pool is 5 and 9.

| Task | Strongest free | Booster | Pool after |
| --- | --- | --- | --- |
| 6 | 9 | not spent | 5 |
| 4 | 5 | not spent | empty |

Two passes, one fails, so the answer is two. The demo prints this as `covered with one booster: 2`.

## 2071, third official example

Tasks 10, 15 and 30; workers 0, 10, 10, 10 and 10; three pills of 10. The walk tries three first with the three strongest workers, all of strength 10.

| Task | Strongest free | Booster | Pool after |
| --- | --- | --- | --- |
| 30 | 10 | spent, 10 becomes 20, short | fails |

Three fails at the first task, because no worker reaches 30 even boosted. At two tasks the chosen pair is 10 and 15 and the pool is 10 and 10.

| Task | Strongest free | Booster | Pool after |
| --- | --- | --- | --- |
| 15 | 10 | spent, 10 becomes 20 | 10 |
| 10 | 10 | not spent | empty |

Two passes and the answer is two, which is the official output. The third pill is never used, which is the row's point about spending only when needed.

## 2861, first official example

Two machines over three metals, stock empty, prices 1, 2 and 3, budget 15. The walk costs both machines for a candidate number of alloys and keeps the cheaper.

| Alloys | Machine 1 | Machine 2 | Cheapest |
| --- | --- | --- | --- |
| 1 | 6 | 36 | 6 |
| 2 | 12 | 72 | 12 |
| 3 | 18 | 108 | 18 |

Three costs 18 against a budget of 15, so the answer is two. The demo prints `q2861 first: 2`.

## What the three walks have in common

All three halve a range and ask a construction question of the middle. In the first two the construction is a pairing and the answer is a count of pairs; in the third the construction is a bill and the answer is a count of alloys. None of them counts the input in order, and none of them re-sorts inside the probe: the sort happens once, before the walk, and the probe reads the sorted arrays.

![Diagram: Three walks, one shape](../diagrams/ag-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Row lesson: workers 3, 5, 9 and tasks 4, 6, 8] --> B[Three tasks fail at 4]
    B --> C[Two tasks pass]
    C --> D[Answer two]
    E[2071 third example: three workers of ten, three pills] --> F[Thirty fails at once]
    F --> G[Two tasks pass, one pill unspent]
    G --> H[Answer two]
    I[2861 first example: two machines, budget fifteen] --> J[Two alloys cost twelve]
    J --> K[Three cost eighteen]
    K --> L[Answer two]
```

</details>

## Where to read next

- [The row itself](../notes/20-binary-search-plus-greedy.md)
- [Why the greedy test is exact](../explanations/ag-greedy.md)
- [When a booster is spent](../explanations/ag-boosters.md)
- [The practice route](../problem-sets/ag-practice.md)
- [Chapter 23](../README.md)
