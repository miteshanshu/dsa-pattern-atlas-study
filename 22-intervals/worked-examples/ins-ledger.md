# The ledger

Every line below is what the demo prints. Nothing here is worked out by hand, and a cell the demo does not print is a dash.

## The inserts

| Case | Pieces after | Agrees with the append reading |
| --- | --- | --- |
| First official | 2 | yes |
| Second official | 3 | yes |
| Touching both ends | 1 | yes |
| Inside one piece | 1 | yes |
| Before everything | 3 | yes |
| Empty list | 1 | yes |

The first official case inserts 2 to 5 into 1 to 3 and 6 to 9 and prints 1 to 5 and 6 to 9. The second inserts 4 to 8 into 1 to 2, 3 to 5, 6 to 7, 8 to 10 and 12 to 16 and prints 1 to 2, 3 to 10 and 12 to 16. Inserting 2 to 4 into 1 to 2 and 4 to 5 prints one piece, because both of its ends touch a piece. Inserting 4 to 5 into 1 to 10 prints 1 to 10 unchanged. Inserting 1 to 2 before 5 to 6 and 8 to 9 prints it first. Inserting 7 to 8 into an empty list prints 7 to 8.

Every row agrees with the append reading, which adds the interval to the list and merges the whole list again.

## The runs

| List | Runs |
| --- | --- |
| 0, 1, 2, 4, 5, 7 | 0->2, 4->5, 7 |
| 0, 2, 3, 4, 6, 8, 9 | 0, 2->4, 6, 8->9 |
| Empty | none |
| 5 | 5 |

A run of one prints as the value alone, and a longer run prints with the arrow. The empty list prints no runs at all, which is a dash in the table because there is nothing to print.

## The right interval

| Case | Answer | Brute |
| --- | --- | --- |
| One interval | -1 | -1 |
| Three intervals, out of order | -1, 0, 1 | -1, 0, 1 |
| Three intervals, nested | -1, 2, -1 | -1, 2, -1 |

Each answer is printed beside its own brute-force reading and the two agree on every row. The middle row is the one that shows the index: the intervals arrive as 3 to 4, 2 to 3 and 1 to 2, and the answer names positions in the list as it was given, not in the sorted order.

## The two hundred inserts

The demo builds two hundred random lists, merges each one, and inserts a random interval, then compares the walk with the append reading. All two hundred agree.

## What the checks add

The tests and the harness go further than the demo: the official cases, two hundred random inserts in the tests, three hundred in the harness, three hundred random sorted lists for the runs, and two hundred random cases for the right interval in the tests with three hundred in the harness.

![Diagram: the ledger](../diagrams/ins-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check small cases]
    B --> C[The harness checks the natives]
    C --> D[Nothing is worked out by hand]
```

</details>
