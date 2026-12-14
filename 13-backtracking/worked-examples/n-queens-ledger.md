# Ledger: a four by four board through both forms

[Backtracking](../README.md) | [Repository root](../../README.md)

## The case

The board is four by four and the answer is two placements: [1, 3, 0, 2] and [2, 0, 3, 1], where the value is the column of the queen in each row. Both forms should write those two, make seventeen calls, and place four queens at their deepest.

![Diagram: Following the tracking form](../diagrams/n-queens-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four by four board"] --> B["Row 0 takes column 0"]
 B --> C["Row 2 runs out of columns"]
 C --> D["Undo, row 0 takes column 1"]
 D --> E["Rows 1, 2 and 3 follow"]
 E --> F["First board 1 3 0 2"]
```

</details>

## The tracking form, row by row

- Row zero tries column zero, which sets the flag for column zero, the down-right flag for zero and the down-left flag for three.
- Row one then has two choices. Column zero is taken. Column one clashes on the down-left diagonal, because one minus one equals zero minus zero. Column two is free and is taken. Row two has no column left: zero is taken, one clashes with the queen at row one, two is taken, and three clashes with the queen at row one on the down-right diagonal. The branch returns with nothing, and the flags of row zero are cleared.
- Row zero tries column one. Row one takes column three, row two takes column zero, and row three takes column two, which gives the first board, [1, 3, 0, 2].
- Row zero tries column two. Row one takes column zero, row two takes column three and row three takes column one, which gives the second board, [2, 0, 3, 1]. Column three at row zero dies at row two, as column zero did.
- Every flag is cleared on the way out, so the three arrays are all false when the search returns, and the two boards are the only ones written.

Seventeen calls: one at the root, four at row zero, and twelve more down the branches that survive.

## The scanning form, on the same tree

- The same decisions are made in the same order, because the scanning rule refuses exactly the candidates the flags refuse: a shared column, or a column distance equal to a row distance.
- The same two boards come out, in the same sequence, and the same seventeen calls are made.
- The work counter is where the two forms part. The scanning form spends eighty four comparisons on this board and the tracking form spends a hundred and eighty lookups, which is three for each of the sixty candidates it tests.

## The permutations that were dropped

The oracle walks twenty four permutations of the columns for this board and keeps two of them. The search never builds the other twenty two, because a candidate is refused as soon as it clashes instead of after the whole arrangement is complete. That difference is the row's point: the constraint test runs at every row, not at the end.
