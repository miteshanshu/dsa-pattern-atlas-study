# The ledger

Every line below is what the demo prints. Nothing here is worked out by hand, and a cell the demo does not print is a dash.

## The lesson

| Case | Union |
| --- | --- |
| Three intervals | 9 |
| Nested intervals | 10 |
| No intervals | 0 |

The first collection covers 1 to 6 and 8 to 10, which is nine points, and marking every point prints the same nine. The nested collection covers ten points, not fifteen, because the small intervals add nothing. The lesson also prints the free days for the first collection out of ten days, which is one.

## The pair cases

| Case | Overlap |
| --- | --- |
| Crossing | two points |
| Touching | one point |
| Apart | none |

The second row is the boundary case: the two intervals meet at 6 and nothing else, and under the closed convention that counts. The third row has a real gap and shares nothing, and the demo prints zero for its shared length rather than a negative number.

The demo also prints whether 1 to 3 contains 2 to 6, which is false, and whether it overlaps 2 to 6, which is true.

## The two hundred cases

The demo builds two hundred random collections with up to four intervals and coordinates from 1 to 16, and compares the pairing reading with marking every point. All two hundred agree.

## The practice problems

| Case | Answer |
| --- | --- |
| Ten days | 2 |
| Five days | 1 |
| Six days | 0 |
| Meet at 02:00 | conflict |
| One inside | conflict |
| Two apart | none |

The first three rows are the free-day problem and the last three are the conflict problem. The first collection is the intervals 5 to 7, 1 to 3 and 9 to 10 over ten days, and the meeting case is 01:15 to 02:00 against 02:00 to 03:00.

Each answer is printed beside its own brute-force reading, and the two agree on every row. The demo also prints the minutes for 09:45, which is 585.

## What the checks add

The tests and the harness go further than the demo: every small collection the tests build, two hundred random ones in the tests, three hundred in the harness, three hundred random pairs for overlap, containment and shared length, and two hundred random free-day cases.

![Diagram: the ledger](../diagrams/sep-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check every small case]
    B --> C[The harness checks the natives]
    C --> D[Nothing is worked out by hand]
```

</details>
