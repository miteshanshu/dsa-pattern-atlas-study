[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Start | Restarts |
| --- | --- | --- |
| the lesson circuit | 3 | 3 |
| no circuit | -1 | 2 |
| one station, gas 5, cost 4 | 0 | 0 |
| a thousand stations | 500 | 49 |

| Case | Steps |
| --- | --- |
| the lesson circuit | 5 |
| no circuit | 3 |
| a thousand stations | 1000 |

A step is one station the reading looked at. The lesson takes 5 because there are five stations and the reading never looks at one twice; the no-circuit case takes 3 for the same reason on a three-station circuit.

## The balances from the answer

| Station driven | Balance |
| --- | --- |
| 3 | 3 |
| 4 | 6 |
| 0 | 4 |
| 1 | 2 |
| 2 | 0 |

The lesson's circuit is gas 1, 2, 3, 4, 5 against cost 3, 4, 5, 1, 2, so from station 3 the nets are 3, 3, -2, -2 and -2. Every balance is at least zero and the last is exactly zero, because the total gas equals the total cost.

## The thousand stations

| Reading | Start | Restarts |
| --- | --- | --- |
| one balance | 500 | 49 |
| driving from every start | 500 | - |

A thousand stations with gas and cost drawn at random, and one station at index 500 given two thousand extra units. The reading restarts 49 times before it reaches 500 and then survives to the end, and driving the circuit from every start finds the same station. The extra units at 500 are what makes the total positive, and the station they sit on is the answer.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 134 | 3, -1 |
| 871 | 0, -1, 2 |

The circuit answers 3 for the first official example and none for the second. The road answers no stops for the car that starts at the target, none for the car that cannot reach its first station, and two for the car that takes the two richest stations it passes.

Both are checked against searches rather than against a second copy of the reading: the circuit by driving it from every start, and the road by trying every set of stations the car could stop at.

## What the ledger is for

Every number here is a print from the compiled code. The pair that matters most is the balances from the answer, because they show the circuit closing exactly at zero, and the thousand-station run, because it shows the reading finding a start that only becomes viable after forty nine failures.

![Diagram: The demo cases and the balances](../diagrams/gsn-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[The lesson starts at station three]
  B[The lesson starts at station three] --> C[Its balances end at zero]
  C[Its balances end at zero] --> D[A thousand stations start at five hundred]
  D[A thousand stations start at five hundred] --> E[The search agrees]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/09-gas-station.md)
- [Three readings of the same circuit](../comparisons/gsn-forms.md)
- [Practice route: a circuit and a route](../problem-sets/gsn-practice.md)
- [Why the restart is safe](../explanations/gsn-restart.md)
