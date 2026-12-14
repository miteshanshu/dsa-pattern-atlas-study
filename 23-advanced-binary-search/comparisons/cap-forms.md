# Three readings of one monotone test

## One search, three tests

All three readings run the same halving walk over a range of candidates, and each decides one candidate by counting how much work a fixed amount of resource covers. What changes is the shape of the count.

| Reading | The test | Answers |
|---|---|---|
| Fill | Fill the days | A capacity |
| Capped sum | Sum the minutes | A running time |
| Ceiling | Divide each pile | A rate |

## Fill

This row's own problem walks the packages in their given order and counts the days, because the belt fixes the order and a day takes a prefix of what is left. The count needs the whole order, and the answer is a capacity.

## Capped sum

The practice problem on computers sums each battery capped at the candidate time and compares the total with the machines times the time. Order does not matter there, because a battery can move between machines, so the count is a sum rather than a fill.

## Ceiling

The rate row before this one divides each pile by the candidate rate and rounds up, because a partly eaten pile still costs a whole hour. The count is a sum of ceilings with no order to respect, and the answer is a rate.

## What the three share

Each test is monotone in its candidate: a larger capacity or a longer time covers at least as much work. Each answer is the first candidate that passes. The differences are what the count needs, order or only a sum, and reading the three side by side is the point of the row.

![Diagram: three readings](../diagrams/cap-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One halving walk] --> B[Fill the days in order]
    B --> C[Sum the capped minutes]
    C --> D[Divide and round up]
    D --> E[Order, or only a sum]
    E --> F[Same search, three tests]
```

</details>

## Where to read next

- [Where the two ends of the range come from](../explanations/cap-bounds.md)
- [1011. Capacity To Ship Packages Within D Days](../solutions/capacity-to-ship-packages-1011.md)
- [2141. Maximum Running Time of N Computers](../solutions/maximum-running-time-of-n-computers-2141.md)
- [Chapter 23](../README.md)
