[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Capital |
| --- | --- |
| two rounds | 4 |
| three rounds | 6 |
| nothing affordable | 0 |
| one to start | 6 |
| one round only | 5 |
| a thousand projects | 8948 |

| Case | Rounds | Pushes | Pops |
| --- | --- | --- | --- |
| two rounds | 2 | 3 | 2 |
| three rounds | 3 | 3 | 3 |
| nothing affordable | 0 | 0 | 0 |
| one to start | 2 | 3 | 2 |
| one round only | 1 | 3 | 1 |
| a thousand projects | 200 | 1000 | 200 |

| Case | Scans |
| --- | --- |
| two rounds | 6 |
| three rounds | 9 |
| nothing affordable | 3 |
| one to start | 6 |
| one round only | 3 |
| a thousand projects | 200000 |

The two readings gave the same capital on every case. A push is one project becoming affordable and a pop is one project being funded, so the pops are the rounds, and the pushes are every project the capital ever reached. The scan reading looks at all the projects in a round, which is why its count is the rounds times the projects.

## The thousand project run

A thousand projects with profits from 1 to 50 and needs from 0 to 499, a starting capital of 0 and 200 rounds, ended at 8948. The sort and heap reading pushed all 1000 projects, because the capital reached every need before the rounds ran out, and took 200 of them out of the heap. The scan reading made 200000 looks, which is 200 rounds over 1000 projects, and reached the same capital.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 1383 | 60, 68 and 72 |
| 2402 | 0 and 1 |

Both are checked against a reading of their own rules rather than against the method they are supposed to agree with: 1383 against every team of at most k engineers on small inputs, and 2402 against a plain simulation of rooms over random meeting lists.

![Diagram: the lesson cases and the counts behind them](../diagrams/ipo-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[Both readings agree on capital]
  B[Both readings agree on capital] --> C[Pushes are projects reached]
  C[Pushes are projects reached] --> D[Pops are the rounds funded]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/20-ipo-project-selection.md)
- [Sort and heap or a scan](../comparisons/ipo-forms.md)
- [Practice route](../problem-sets/ipo-practice.md)
