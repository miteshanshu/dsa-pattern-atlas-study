# The walk ledger

## The row's lesson, a target past the first probes

A thousand and twenty four values, each three times its index, and a target of one thousand five hundred. The probe starts at one and doubles: one, two, four, and so on to one thousand and twenty four, which passes because the last value is three thousand and sixty nine.

| Probe | Index | Value | Passes? |
| --- | --- | --- | --- |
| 1 | 1 | 3 | no |
| 2 | 2 | 6 | no |
| 3 | 4 | 12 | no |
| 4 | 8 | 24 | no |
| 5 | 16 | 48 | no |
| 6 | 32 | 96 | no |
| 7 | 64 | 192 | no |
| 8 | 128 | 384 | no |
| 9 | 256 | 768 | no |
| 10 | 512 | 1536 | yes |

The bracket is five hundred and twelve to one thousand and twenty four, and the halving closes it on five hundred, whose value is one thousand five hundred exactly. The demo prints `first at least 1500: 500`.

## The row's lesson on a test

The same walk on a predicate rather than an array: the smallest count whose triangular number reaches five hundred thousand. The probes double until one passes, which happens at one thousand and twenty four, and the halving closes on one thousand, whose triangular number is five hundred thousand five hundred. The demo prints `first triangular past 500000: 1000`.

## 2563, first official example

Values nought, one, seven, four, four and five, with a window from three to six. The sorted copy is nought, one, four, four, five and seven.

| Element | Partners | Count |
| --- | --- | --- |
| 0 | 4, 4, 5 | 3 |
| 1 | 4, 4, 5 | 3 |
| 4 | none after it | 0 |
| 4 | none after it | 0 |
| 5 | none after it | 0 |
| 7 | none after it | 0 |

The total is six, which is the official output, and the demo prints `q2563 first: 6`. The second example is one pair summing to eleven and the third is fifteen pairs of zeros, and the demo prints one and fifteen.

## 2070, first official example

Items of price and beauty: one and two, three and two, two and four, five and six, three and five. Sorted by price with a running maximum they read two, four, four, five and six.

| Query | Last price at or below | Best beauty |
| --- | --- | --- |
| 1 | 1 | 2 |
| 2 | 2 | 4 |
| 3 | 3 | 5 |
| 4 | 3 | 5 |
| 5 | 5 | 6 |
| 6 | 5 | 6 |

That is the official output, and the demo prints it. A query below every price answers nothing, which the third official example shows with a single item priced ten and a query of five.

![Diagram: the three walks of this row](../diagrams/ex-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Lesson: 1024 values, target 1500] --> B[Double to 1024, halve to 500]
    C[Lesson on a test: triangular past 500000] --> D[Double to 1024, halve to 1000]
    E[2563 first example: six values] --> F[Sort, then two bounds per element]
    F --> G[Six pairs inside the window]
    H[2070 first example: five items] --> I[Sort by price, keep a running maximum]
    I --> J[Six queries answered by one bound each]
```

</details>

## What the four walks have in common

All four find a bracket before they halve it, and none of them scans the whole input inside the walk. In the lesson the bracket comes from doubling; in the two practice problems it comes from a table built once, and the bound search inside it is the same halving.

## Where to read next

- [The row itself](../notes/22-exponential-search.md)
- [Why doubling finds the bound](../explanations/ex-bracket.md)
- [Two bounds inside the bracket](../explanations/ex-bounds.md)
- [The practice route](../problem-sets/ex-practice.md)
- [Chapter 23](../README.md)
