# The ledger

The ledger records what the demo prints, case by case, so every number in the row traces to a run.

## The cases

| Number | Removals | Kept |
| --- | --- | --- |
| 1432219 | 3 | 1219 |
| 10200 | 1 | 200 |
| 10 | 2 | 0 |
| 112 | 1 | 11 |
| 12345 | 2 | 123 |
| 9 | 0 | 9 |
| a hundred digits | 40 | 55 |

## What each case shows

The lesson is the case the row is built around: the 4 goes for the 3, the second 3 goes for the 2, and one more 2 goes the same way.

The leading-zero case shows why the zeros are dropped after the removals and not before.

The two-removal case removes everything and answers zero, not the empty string.

The equal digits show that no pop is worth making when the digits are the same.

The rising digits are the case that sends the removals to the end, because there is nothing to pop.

The single digit with no removals is the empty problem.

The hundred-digit case is the largest the row prints, and the demo also prints its first digit, which is 1.

## The two readings on every case

Every case prints the window reading beside the stack reading, and the lesson also prints the exhaustive search, so the ledger is the record that the readings agree.

![Diagram: the ledger](../diagrams/rkd-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo cases] --> B[The lesson keeps 1219]
    B --> C[A leading zero drops]
    C --> D[Rising digits lose the tail]
    D --> E[A hundred digits keep 55]
```

</details>
