[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Greedy | Best |
| --- | --- | --- |
| canonical 63 | 6 | 6 |
| canonical 30 | 2 | 2 |
| canonical 99 | 9 | 9 |
| three coin 6 | 3 | 2 |
| three coin 8 | 2 | 2 |
| two coin 6 | 2 | 2 |

| Case | Steps | Left |
| --- | --- | --- |
| canonical 63 | 4 | 0 |
| canonical 30 | 4 | 0 |
| canonical 99 | 4 | 0 |
| three coin 6 | 3 | 0 |
| three coin 8 | 3 | 0 |
| two coin 6 | 2 | 0 |

The steps are the coins in the system, because the loop looks at each coin once, and the amount left is zero on every case because all three systems can make every amount shown. The greedy and the best column agree everywhere except at 6 on the three-coin system, which is the counterexample.

## The thousand amount run

Every amount from 1 to 1000 made from 1, 5, 10 and 25 agreed with the search, in 4000 steps of the loop, which is four coins looked at for each of a thousand amounts. No amount disagreed and none was left unmade, which is what makes the system canonical for the range shown.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 860 | true and false |
| 1029 | 110 and 1859 |

Both are checked against a reading of their own rules rather than against the method they are supposed to agree with: 860 against a till that tries both ways of making change from a twenty, and 1029 against every split of small inputs.

![Diagram: the lesson cases and the counts behind them](../diagrams/gfd-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[The loop and the search agree]
  B[The loop and the search agree] --> C[Except at the counterexample]
  C[Except at the counterexample] --> D[Steps are the coins looked at]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/01-greedy-fundamentals.md)
- [Greedy or a search](../comparisons/gfd-forms.md)
- [Practice route](../problem-sets/gfd-practice.md)
