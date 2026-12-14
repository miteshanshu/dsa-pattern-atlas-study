# Three readings of one monotone test

## One search, three tests

All three readings run the same halving walk over a range of candidates, and each decides one candidate by counting how much work a fixed amount of resource buys. What changes is the shape of the count.

| Reading | The test | Answers |
|---|---|---|
| Ceiling | Divide each pile | A rate |
| Trips | Divide each bus | A time |
| Roots | Square root per rank | A time |

## Ceiling

This row's own problem divides each pile by the candidate rate and rounds up, because a partly eaten pile costs a whole hour. The count is a sum of ceilings with no order to respect, and the answer is a rate.

## Trips

The first practice problem divides a candidate time by each bus's trip time and rounds down, because only whole trips count. The count is a sum of divisions, the answer is a time, and the rounding goes the other way from this row's own problem, which is the detail worth noticing.

## Roots

The second practice problem counts the cars a mechanic can repair in a candidate time. A mechanic of rank r repairs the number of cars whose square, multiplied by r, fits in the time, so the count is an integer square root per rank. The answer is a time, and the count is the largest of the three to compute.

## What the three share

Each test is monotone in its candidate: more time or more rate buys at least as much work. Each answer is the first candidate that passes. The differences are the rounding and the arithmetic, and reading the three side by side is the point of the row.

![Diagram: three readings](../diagrams/ke-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One halving walk] --> B[Ceiling each pile]
    B --> C[Divide each bus]
    C --> D[Square root each rank]
    D --> E[Round the right way]
    E --> F[Same search, three tests]
```

</details>

## Where to read next

- [Where the two ends of the range come from](../explanations/ke-bounds.md)
- [875. Koko Eating Bananas](../solutions/koko-eating-bananas-875.md)
- [2594. Minimum Time to Repair Cars](../solutions/minimum-time-to-repair-cars-2594.md)
- [Chapter 23](../README.md)
