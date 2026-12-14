# Kth Smallest in Sorted Matrix

## What the row asks

A matrix is given whose rows rise to the right and whose columns rise downwards, and a number k. The question asks for the k-th smallest value in the whole matrix, counting repeats, and the answer is a value rather than a position: two cells can hold it.

The matrix is too large to flatten and sort when both sides reach a few hundred, so the row has to answer without touching every cell.

## The value, not the position

The row searches the answer instead of the array. The smallest value in the matrix is the top left corner and the largest is the bottom right, because every row and every column rises, so the answer is one number inside that range and the range is ordered.

A candidate is then tested by a question with a yes or no answer: how many values in the matrix are at or below it? That count never falls as the candidate rises, so the candidates whose count reaches k form a suffix, and the smallest of them is the answer.

## The count

The count is a walk from the bottom left corner. At a cell, if the value is at or below the candidate, then every cell above it in that column is too, because the column rises downwards, so the walk adds the whole column above and moves one column right. If the value is above the candidate, the walk moves one row up.

Each step moves up or right, so the walk leaves the matrix after at most rows plus columns steps and never revisits a cell. That is the whole test, and it costs the height plus the width rather than the area.

## Why the count decides the answer

The count is a number of values, so it is at most the size of the matrix, and it reaches k exactly when the candidate is at least the answer. So the search keeps the smallest candidate whose count reaches k, which is the k-th value itself, repeats included.

The value that is returned is therefore in the matrix and not merely a bound: the smallest candidate whose count reaches k is one of the values, because the count only changes at a value.

## The edges of the range

The two corners bound the answer and both are inside the matrix, so no sentinel is needed and the search cannot leave the range. A single cell matrix answers itself at k of one, and a k outside one to the size of the matrix is refused before the search, since no value could answer it.

## What it costs

Each test is the height plus the width of the matrix, and the walk takes a logarithmic number of tests over the range of values, so the whole answer costs the height plus the width times the logarithm of the spread of the values. The matrix is never flattened and never sorted.

## What the demo prints

The demo takes the three by three matrix of one, five and nine, ten, eleven and thirteen, and twelve, thirteen and fifteen, and asks for the eighth value, which answers thirteen, the first, which answers one, and the ninth, which answers fifteen. It then prints the answers of both practice problems, and the ledger walks the same matrix count by count.

![Diagram: kth smallest in a sorted matrix](../diagrams/16-kth-smallest-in-sorted-matrix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Rows and columns rise] --> B[Guess a value]
    B --> C[Walk from bottom left]
    C --> D[Count at or below]
    D --> E{Enough values?}
    E -->|yes| F[Search lower]
    E -->|no| G[Search higher]
```

</details>

## Where to read next

- [The staircase count](../explanations/km-walk.md)
- [Where the search can start and stop](../explanations/km-bounds.md)
- [Three shapes of one count](../comparisons/km-forms.md)
- [The ledger of counts](../worked-examples/km-ledger.md)
- [The practice route](../problem-sets/km-practice.md)
- [Binary search on a monotone predicate](../../patterns/monotonic-feasibility-predicate.md)
- [Chapter 23](../README.md)
