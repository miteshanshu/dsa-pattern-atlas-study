# The ledger

Every line below is what the demo prints. Nothing here is worked out by hand, and a cell the demo does not print is a dash.

## The lesson

| Case | Budget |
| --- | --- |
| Two rounds from 0 | 3 |
| Costs 5 and 6 from 0 | 0 |
| One round, three free | 1 |
| Equal gains from 10 | 18 |
| No tasks from 7 | 7 |

The heap, the scan and the search print the same budget on every row; the no-tasks row prints the start budget and the search, and the demo prints no scan there.

The lesson earns 3: the first round can only afford the free task and adds 1, and the second round can afford the cost-1 task and adds 2, which is 3. The cost-2 task stays out of reach, which is the whole point of the affordability test.

The two equal gains reach 18 from 10 in either order, which is the tie case.

## The two hundred cases

The demo builds two hundred random cases with up to six tasks, costs from 0 to 5, gains from 1 to 5 and a starting budget from 0 to 3, and runs three rounds on each. The heap, the scan and the search give the same budget on all two hundred.

## The pass-ratio problem

| Case | Average |
| --- | --- |
| Three classes, two students | 0.78333 |
| Three classes, one student | 0.57778 |

The first row is the official example. The demo prints the full doubles, 0.7833333333333333 and 0.5777777777777778, and its search reading prints the same average on both rows. The table shows five decimals because that is what the official statement quotes.

The first case is the official example, where both students go to the class at one half. The second is a smaller case the demo carries to show a placement that moves between classes.

## The seat problem

Three seats with reserve, reserve, release 2, reserve and reserve prints 1, 2, -1, 2, 3, where minus one marks the release, and the scan reading prints the same. The released seat 2 comes back before seat 3 is ever handed out.

## What the checks add

The tests and the harness go further than the demo: every combination of up to three tasks with costs 0 to 2 and gains 1 to 3, starting budgets 0 to 2 and up to three rounds, then two hundred random cases up to six tasks; the official examples of both practice problems, including the four-class case the demo does not print; and a distribution search and a seat scan on random cases.

![Diagram: the ledger](../diagrams/sbc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case]
    B[The tests check every small case]
    C[The harness checks the natives]
    D[Nothing is worked out by hand]
    A --> B
    B --> C
    C --> D
```

</details>
