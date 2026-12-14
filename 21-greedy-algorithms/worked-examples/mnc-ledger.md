# The ledger

The ledger records what the demo prints, case by case, so every number in the row traces to a run.

## The cases

| Case | Greedy | Fewest |
| --- | --- | --- |
| 63 on 1, 5, 10, 25 | 6 | 6 |
| 6 on 1, 3, 4 | 3 | 2 |
| 10 on 1, 3, 4 | 4 | 3 |
| 3 on 5 | none | none |
| 0 on any system | 0 | 0 |
| 1000 on the money system | 40 | 40 |

## What each case shows

The lesson is the case people trust the walk on: six coins for 63 and no combination beats six, with the table spending 252 coin tries to say the same thing.

The counterexample is the case the row is built around: three coins by the walk and two by the table, from the same system, and the same system losing again at 10.

The impossible case is where both readings say there is no answer, which matters because a reading that returns zero for an amount nobody can make would look like a success.

The zero case is the empty amount, which needs no coins by either reading and no table steps at all.

The thousand case is the largest the row prints, and it is where the table's cost shows: four thousand coin tries for forty coins, which is the price of being right on any system.

## The thousand amounts

The demo also draws a thousand random amounts on 1, 2, 5, 10 and 20 and counts how often the walk and the table agree. They agree on all thousand, which is what makes the walk the cheaper reading on that system and what the tests assert.

![Diagram: the ledger](../diagrams/mnc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The demo cases"] --> B["63 takes six coins either way"]
 B --> C["6 on 1, 3 and 4 takes three or two"]
 C --> D["3 on a single 5 has no answer"]
 D --> E["A thousand amounts all agree"]
```

</details>

[Editable diagram](../diagrams/mnc-ledger.mmd).

## Where to read next

- [The row](../notes/12-minimum-coins.md)
- [The three readings](../comparisons/mnc-forms.md)
- [The practice](../problem-sets/mnc-practice.md)
