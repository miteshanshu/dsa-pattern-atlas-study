# The ledger of divisors

## The small list

The demo list is one, two, five and nine with a budget of six. Walking the divisors from one upward shows how the sum falls and where the answer lands.

| Divisor | Ceilings | Sum |
| --- | --- | --- |
| 1 | 1,2,5,9 | 17 |
| 2 | 1,1,3,5 | 10 |
| 3 | 1,1,2,3 | 7 |
| 4 | 1,1,2,3 | 7 |
| 5 | 1,1,1,2 | 5 |
| 9 | 1,1,1,1 | 4 |

The sum falls from seventeen to four and never rises. The first divisor whose sum is within six is five, and the divisors three and four share a sum, which is the plateau the walk has to step across without stopping early.

## The second official example

The list forty-four, twenty-two, thirty-three, eleven and one with a budget of five needs a much larger divisor, because the budget is only the length of the list.

| Divisor | Ceilings | Sum |
| --- | --- | --- |
| 11 | 4,2,3,1,1 | 11 |
| 22 | 2,1,2,1,1 | 7 |
| 33 | 2,1,1,1,1 | 6 |
| 44 | 1,1,1,1,1 | 5 |

Only the largest element brings the sum down to five, so forty-four is the answer. That example is the one that shows why the ceiling of the range is the largest element and not the total.

## The ledger of the second problem

The second practice problem searches a value rather than a divisor, and its ledger counts multiples. For the numbers two, three and five, the count up to four is three, because two, three and four are divisible by one of them, so the third value in that order is four.

| Value | Count | Divisible ones |
| --- | --- | --- |
| 1 | 0 | none |
| 2 | 1 | 2 |
| 3 | 2 | 2,3 |
| 4 | 3 | 2,3,4 |

The count is a union, so a value divisible by two of the numbers is counted once. That is why the formula subtracts the pairwise multiples and adds the triple back.

## The numbers the demo prints

The demo prints the three sums of the small list, its answer for the budget of six, the two official answers of the divisor problem and the three official answers of the second problem. Every number in the tables above is one of them.

![Diagram: the ledger of divisors](../diagrams/dv-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Divisor one: sum seventeen] --> B[Divisor four: sum seven]
    B --> C[Divisor five: sum five]
    C --> D[Budget six: answer five]
    D --> E[Budget five of five: answer forty-four]
```

</details>

## Where to read next

- [Smallest divisor given a threshold](../notes/12-smallest-divisor-given-threshold.md)
- [Why the ceilings only fall](../explanations/dv-ceilings.md)
- [The practice route](../problem-sets/dv-practice.md)
- [Chapter 23](../README.md)
