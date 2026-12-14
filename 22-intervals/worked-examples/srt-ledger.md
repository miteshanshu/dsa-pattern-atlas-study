# The ledger

Every line below is what the demo prints. Nothing here is worked out by hand, and a cell the demo does not print is a dash.

## The lesson

| Case | Kept |
| --- | --- |
| The lesson | 3 |
| Intervals apart | 3 |
| Three copies | 1 |
| Nested | 2 |
| No intervals | 0 |

Every row agrees with the search over every subset. The lesson collection is 3 to 5, 1 to 4, 6 to 8 and 2 to 2, and the demo also prints the two orders: sorted on the left end they are 1 to 4, 2 to 2, 3 to 5 and 6 to 8, and sorted on the right end they are 2 to 2, 1 to 4, 3 to 5 and 6 to 8.

The three copies of 1 to 3 keep one, which is the closed convention doing its work. The nested collection keeps two, and they are the two inside intervals.

## The touching pairs

| Case | Touching |
| --- | --- |
| The lesson | 1 |
| Intervals apart | 0 |
| Three copies | 2 |
| Nested | 1 |

The touching count is taken in start order. Three copies of the same interval have two neighbouring pairs, and both touch; intervals with a real gap have none.

## The two hundred cases

The demo builds two hundred random collections with up to six intervals and compares the end-order count with the search over every subset. All two hundred agree.

## The practice problems

| Case | Answer |
| --- | --- |
| Two overlapping ranges | 2 |
| Four ranges, two chains | 4 |
| Two ranges apart | 4 |
| Floors 2 to 9, special 4 and 6 | 3 |
| Floors 6 to 8, all special | 0 |

Each answer is printed beside its own brute-force reading and the two agree on every row. The grouping answers are two to the power of the number of chains, because the two groups are told apart; a single chain therefore has two groupings, not one.

## What the checks add

The tests and the harness go further than the demo: every small collection the tests build, two hundred random ones in the tests, three hundred in the harness, two hundred random grouping cases and two hundred random floor cases.

![Diagram: the ledger](../diagrams/srt-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check every small case]
    B --> C[The harness checks the natives]
    C --> D[Nothing is worked out by hand]
```

</details>
