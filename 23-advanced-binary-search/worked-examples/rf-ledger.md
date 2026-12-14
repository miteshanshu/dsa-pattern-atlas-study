# The walk ledger

## The row's lesson, budget of five

Heights 2, 2, 3 and 8, budget 5. The prefix is 0, 2, 4, 7 and 15, and the walk runs over levels.

| Level | Below | Total below | Cost |
| --- | --- | --- | --- |
| 5 | 3 | 7 | 8 |
| 4 | 3 | 7 | 5 |

The halving tries five first, which costs eight and fails, then four, which costs five and passes, so the answer is four. The demo prints `raised to: 4`.

## 1889, first official example

Packages 2, 3 and 5, and two suppliers: one offering boxes of 4 and 8, the other of 2 and 8. The prefix over the packages is 0, 2, 5 and 10.

| Supplier | Box | Covers | Waste |
| --- | --- | --- | --- |
| first | 4 | 2 | 4 |
| first | 8 | 3 | 6 |
| second | 2 | 1 | 0 |
| second | 8 | 3 | 7 |

The first supplier's total is six and the second's is seven, so the answer is six, which is the official output. The demo prints `q1889 first: 6`.

## 2967, second official example

Values 10, 12, 13, 14 and 15, sorted already, with a prefix of 0, 10, 22, 35, 49 and 64. The median is 13, and the palindromes around it are 11 and 22.

| Target | Below | Cost |
| --- | --- | --- |
| 11 | 1 | 11 |
| 22 | 5 | 26 |

Eleven costs one for the value below it and two, two, three and four for the four above, which is eleven in all; twenty two costs far more. The answer is eleven, which is the official output, and the demo prints `q2967 second: 11`.

## What the three walks have in common

All three halve a range and price a candidate from a table built once. In the lesson the table is a prefix over heights and the price reaches upward. In the first practice problem the table is a prefix over packages and the price covers a run. In the second the same table answers both directions, because the total above a target is the whole total less the total below it.

None of them reads the array inside the loop beyond a boundary search, and none of them rebuilds the prefix per probe.

![Diagram: Three walks priced from a prefix](../diagrams/rf-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Lesson: heights 2, 2, 3, 8 and budget five] --> B[Level five costs eight]
    B --> C[Level four costs five]
    C --> D[Answer four]
    E[1889 first example: packages 2, 3, 5] --> F[First supplier wastes six]
    F --> G[Second wastes seven]
    G --> H[Answer six]
    I[2967 second example: 10 to 15] --> J[Target 11 costs eleven]
    J --> K[Target 22 costs twenty six]
    K --> L[Answer eleven]
```

</details>

## Where to read next

- [The row itself](../notes/21-binary-search-plus-prefix-sum.md)
- [Why the prefix makes the test constant time](../explanations/rf-prefix.md)
- [Two bounds, two counts](../explanations/rf-bounds.md)
- [The practice route](../problem-sets/rf-practice.md)
- [Chapter 23](../README.md)
