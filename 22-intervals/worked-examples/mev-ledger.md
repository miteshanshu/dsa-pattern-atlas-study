# The ledger

## What the demo prints

| Case | Most events | Days attended |
| --- | --- | --- |
| lesson | 3 | 1, 2, 3 |
| copies | 2 | 1, 2 |
| single | 1 | 1 |
| late | 3 | 1, 2, 3 |
| crowded | 4 | 1, 2, 3, 4 |
| apart | 2 | 1, 5 |
| empty | 0 | none |

The first column is how many events can be attended with one a day, and the second is the days the greedy pass chose.

## Two events a day

With a capacity of two the same cases answer 3 for the lesson, 3 for three copies of 1 to 2, 1 for the single day, 3 for the long event with two short ones, 4 for the crowded set, 2 for the two apart, and 0 for the empty list. The copies case is the one that moves, from 2 to 3, because two of the three events fit on day 1.

## What the practice prints

215 answers 5 and then 4. 1046 answers 1 and then 0.

## What is checked rather than printed

Two hundred random event sets are checked against a maximum matching between events and the days they cover, which shares no code with the heap and can fail in ways the greedy pass cannot hide. Nothing in this ledger is worked out by hand: every number above is what the run printed.

![Diagram: the ledger](../diagrams/mev-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Lesson 3] --> B[Copies 2]
    B[Copies 2] --> C[Crowded 4]
    C[Crowded 4] --> D[Empty 0]
```

</details>
