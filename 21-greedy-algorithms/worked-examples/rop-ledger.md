# The ledger

The ledger records what the demo prints, case by case, so every number in the row traces to a run.

## The cases

| Ropes | Cost | Joins |
| --- | --- | --- |
| 4, 3, 2, 6 | 29 | 3 |
| 1, 2, 3 | 9 | 2 |
| 5 | 0 | 0 |
| 5, 5, 5, 5 | 40 | 3 |
| 1, 1, 1, 1, 100 | 112 | - |
| a hundred ropes | 12579 | 99 |

## What each case shows

The lesson is the smallest case with a real choice: 2 with 3 for 5, then 4 with 5 for 9, then 6 with 9 for 15, which is 29 in three joins, and the exhaustive search agrees.

The three-rope case is the smallest that needs two joins: 1 with 2 for 3, then 3 with 3 for 6, which is 9.

The single rope is the empty problem: no joins, no cost.

The equal ropes show that the order among equals does not matter: four ropes of 5 join in any order and the total is 40.

The long-rope case is the one the row is built around: the four short ropes join among themselves and the 100 is paid for once, for 112. The join count is a dash because the demo does not print it for this case.

The hundred-rope case is the largest the row prints, and it takes ninety-nine joins, one fewer than the ropes.

## The two readings on every case

Every case prints the two-queue total beside the heap's, and the hundred-rope case prints both, so the ledger is also the record that the two readings agree.

![Diagram: the ledger](../diagrams/rop-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The demo cases"] --> B["4, 3, 2 and 6 cost 29"]
 B --> C["One rope costs nothing"]
 C --> D["Four ropes of 5 cost 40"]
 D --> E["A hundred ropes cost 12579"]
```

</details>

[Editable diagram](../diagrams/rop-ledger.mmd).

## Where to read next

- [The row](../notes/14-connect-ropes.md)
- [The three readings](../comparisons/rop-forms.md)
- [The practice](../problem-sets/rop-practice.md)
