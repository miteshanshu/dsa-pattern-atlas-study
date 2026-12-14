[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to ask

## The three forms

- Every rectangle: choose the top row, the bottom row, the left column and the right column, then check the cells inside, which is quartic in the side of the matrix and quadratic in the cells.
- Every pair of rows with the widest run: for each top and bottom row, walk the columns and keep a running count of the columns that are all ones between them, which is quadratic in the rows and linear in the columns.
- A histogram per row: keep the run of ones above each column, run the eleventh row's pass, and repeat, which is linear in the cells.

## On the lesson matrix

- The scan over every pair of rows reads thirty seven cells on three rows and four columns, because the pair of the first and last row checks every cell of every column before it can rule a column out.
- The histogram per row reads fifteen positions, which is three rows of four columns plus the closing zero, and makes twelve pushes and twelve pops.
- Both give six, which is the check that the row's answer survives being built one row at a time.

## What separates them

The scan over pairs of rows throws away its work at every new top row: the same column is checked again for every pair it belongs to. The histogram per row carries the column history forward, so a cell is read once for its own bar and once for the pass.

The two also differ in what they need. The scan needs only the matrix. The pass needs the heights array, which is one integer per column, and that is the whole extra cost of the row.

## When each is the answer

- A matrix small enough that a quartic scan is free, where the direct check is easier to trust.
- A question that needs the rectangle itself rather than its area, where the pass keeps the best rows and columns as it goes.
- A matrix that is tall and narrow, where the pass still touches each cell once and the pair scan grows with the square of the rows.
- A follow-up that asks for the largest square rather than the largest rectangle, where the pass is not needed at all and a single dynamic pass over the cells answers it.

![Diagram: Check every rectangle](../diagrams/mr-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check every rectangle"]
 A --> B["A histogram per row"]
 B --> C["One pass each row"]
```

</details>

