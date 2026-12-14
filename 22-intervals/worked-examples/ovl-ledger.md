# The ledger

Every line below is what the demo prints. Nothing here is worked out by hand, and a cell the demo does not print is a dash.

## The overlap answers

| Case | Overlap | Pairs | Depth | By point |
| --- | --- | --- | --- | --- |
| The lesson | yes | 2 | 2 | 2 |
| Apart | no | 0 | 1 | 1 |
| Touching | yes | 1 | 2 | 2 |
| Three copies | yes | 3 | 3 | - |
| No intervals | no | 0 | 0 | - |

The lesson is 0 to 30, 5 to 10 and 15 to 20. Two pairs share a point, because both inner meetings sit inside the first one, and the depth is two because the two inner meetings do not reach each other. The touching case is 1 to 5 and 5 to 8, which share the point 5 under the closed convention, so they overlap and the depth there is two.

Every depth agrees with a count of every covered point, which is the reading the row keeps as its check.

## The slot totals

| Slots 1 to 5 | Totals |
| --- | --- |
| 1 to 3 and 2 to 5 | 1, 2, 2, 1, 1 |

The first slot is covered by one interval, the next two by both, and the last two by the second only. The difference array prints the same numbers in one pass.

## The practice problems

| Case | Answer |
| --- | --- |
| Population, two spans | 1993 |
| Population, two overlapping spans | 1960 |
| Flights, three bookings | 10, 55, 45, 25, 25 |
| Flights, two bookings | 10, 25 |

Each answer is the official one. The population case is the interesting one for the boundary: a person is alive from their birth year to the year before their death, so the death year is dropped before the count.

## The two hundred cases

The demo builds two hundred random collections and checks that the neighbour test agrees with the pair count and that the sweep agrees with the point count. All two hundred agree.

## What the checks add

The tests and the harness go further than the demo: every triple drawn from a small pool of five intervals, two hundred random collections in the tests, three hundred in the harness, every slot compared with a direct count, and the official cases of both practice problems.

![Diagram: the ledger](../diagrams/ovl-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check small cases]
    B --> C[The harness checks the natives]
    C --> D[Nothing is worked out by hand]
```

</details>
