# The staircase count

## The walk

The count of values at or below a candidate is one walk, and the walk starts at the bottom left corner of the matrix. Two things are known at every cell: the row rises to the right and the column rises downwards.

So if the cell holds a value at or below the candidate, everything above it in that column is also at or below, and the walk can add the whole column above in one step, which is the row index plus one values. Then the only place left to look is the next column, so the walk moves one column right.

If the cell holds a value above the candidate, nothing in that row to the right can be at or below it either, because the row rises, so the walk moves one row up and stays in the same column.

## Why it never doubles back

Every step either moves one column right or one row up, and neither ever reverses. So the walk visits at most rows plus columns cells, and the count is finished when it leaves the matrix through the top or the right edge.

That is what makes the test cheap enough to run a logarithmic number of times. A walk that restarted in every row would cost the area of the matrix, and the search would be slower than flattening it.

## A worked count

Take the three by three matrix of one, five and nine, ten, eleven and thirteen, and twelve, thirteen and fifteen, and ask how many values are at or below eleven. The walk starts at the bottom left, which holds twelve, and twelve is above eleven, so the walk moves one row up and adds nothing. The cell it lands on holds ten, so it adds the two cells of that column, ten and one, and moves one column right. The next cell holds eleven, so it adds the two cells of that column, eleven and five, and moves right again. The last cell of the top row holds nine, so it adds one, and then the walk leaves the matrix through the right edge.

The count is two plus two plus one, which is five, and the five smallest values of the matrix are one, five, nine, ten and eleven, so a count of five at eleven is consistent with eleven being the fifth value.

## The failure that the walk avoids

The obvious count tests every cell, which is correct and unusable. The other obvious count tests every row with its own search, which is correct and costs the height times the logarithm of the width for each test. The staircase is better than both because the two directions of the matrix let one comparison discard a whole row or a whole column at once.

![Diagram: The staircase count](../diagrams/km-walk.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Bottom left corner] --> B{Value at or below?}
    B -->|yes| C[Add the whole column]
    C --> D[Move one column right]
    B -->|no| E[Move one row up]
    D --> F[Count the columns added]
    E --> F
```

</details>

## Where to read next

- [Kth smallest in a sorted matrix](../notes/16-kth-smallest-in-sorted-matrix.md)
- [Where the search can start and stop](km-bounds.md)
- [The ledger of counts](../worked-examples/km-ledger.md)
- [Chapter 23](../README.md)
