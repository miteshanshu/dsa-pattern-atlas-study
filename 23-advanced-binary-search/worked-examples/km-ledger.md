# The ledger of counts

## The matrix, count by count

The three by three matrix of one, five and nine, ten, eleven and thirteen, and twelve, thirteen and fifteen holds nine values. The search runs from one to fifteen, and each row of the table is one candidate with the count the staircase walk returns.

| Candidate | Count | Enough for eight |
| --- | --- | --- |
| 8 | 2 | no |
| 10 | 4 | no |
| 12 | 6 | no |
| 13 | 8 | yes |

The counts are read off the walk and not guessed: at eight the walk adds one cell in the top row and then leaves, so the count is two, and at thirteen it adds three, three and two, so the count is eight. So the smallest candidate whose count reaches eight is thirteen, and the eighth value of the matrix is thirteen, which the demo prints.

## The same matrix at the two ends

At k of one the search keeps moving down until no smaller candidate reaches one, and the answer is the top left corner, which is one. At k of nine the count reaches nine only at the largest value, so the answer is the bottom right corner, which is fifteen. The demo prints both.

## A single cell

A matrix of one cell holding minus five answers minus five at k of one, and the search never runs because its two ends are already the same value. The case matters because it is the one place where a range with negative values and no sentinel has to be right on its own.

## The two practice problems

The subarray problem is asked three times on the same array of one, two, three and four: the first five sorted sums, which answer thirteen; the third and fourth, which answer six; and all ten, which answer fifty. The grid problem is asked three times: a grid whose corners are thieves, which answers zero because every path starts or ends on one; and two grids where the best path keeps a distance of two, which answer two.

![Diagram: The ledger of counts](../diagrams/km-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Range one to fifteen] --> B[Guess eight]
    B --> C[Count two]
    C --> D[Too few]
    D --> E[Guess thirteen]
    E --> F[Count eight]
    F --> G[Answer thirteen]
```

</details>

## Where to read next

- [Kth smallest in a sorted matrix](../notes/16-kth-smallest-in-sorted-matrix.md)
- [The staircase count](../explanations/km-walk.md)
- [The practice route](../problem-sets/km-practice.md)
- [Chapter 23](../README.md)
