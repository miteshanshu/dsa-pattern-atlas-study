# The ledger

Every line below is what the demo prints. Nothing here is worked out by hand, and a cell the demo does not print is a dash.

## The counts

| Case | Kept | Removed | Subset search |
| --- | --- | --- | --- |
| The lesson | 2 | 2 | 2 |
| Apart | 3 | 0 | 3 |
| Three copies | 1 | 2 | 1 |
| Nested | 2 | 1 | 2 |
| No intervals | 0 | 0 | - |

The lesson is 1 to 2, 2 to 3, 3 to 4 and 1 to 3. The rule keeps 1 to 2, skips the two intervals that share a point with it, and keeps 3 to 4, so two stay and two go. Three copies of 1 to 3 keep one and remove two, and the nested collection keeps the two inner intervals and removes the container.

Every row agrees with the subset search, which tries every set of intervals.

## The weighted answers

| Boundary | Program | Scan |
| --- | --- | --- |
| Touching not allowed | 10 | 10 |
| Touching allowed | 14 | 14 |

The collection is 1 to 3, 2 to 5, 4 to 6 and 6 to 9 with weights 5, 6, 5 and 4. The two boundaries give different answers, which is the point of printing both: 6 to 9 may follow 4 to 6 only when touching is allowed, and that changes which set is best.

## The budget

| Budget | Answer |
| --- | --- |
| At most one | 6 |
| At most two | 10 |
| At most three | 10 |

One interval takes the heaviest single weight. Two reach the same total the unbudgeted program finds, and a third changes nothing because no more than two of these intervals fit together.

## The practice problems

| Case | Answer |
| --- | --- |
| Taxi, two rides | 7 |
| Taxi, six rides | 20 |
| Events, first official case | 7 |
| Events, second official case | 10 |

Each answer is the official one. The taxi problem allows a ride to start when another ends, and the events problem does not, which is why the two readings of the boundary matter here rather than in the abstract.

## The two hundred cases

The demo builds two hundred random collections and compares the rule with the subset search. All two hundred agree.

## What the checks add

The tests and the harness go further than the demo: every triple drawn from a small pool of five intervals, two hundred random collections in the tests, three hundred in the harness, both weighted readings against the quadratic scan in both boundaries, and the budget version against the unbudgeted one at a budget equal to the length.

![Diagram: the ledger](../diagrams/rmv-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check small cases]
    B --> C[The harness checks the natives]
    C --> D[Nothing is worked out by hand]
```

</details>
