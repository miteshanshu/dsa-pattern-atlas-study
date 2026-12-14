[Stack](../README.md) | [Repository root](../../README.md)

# The three matrix shapes

## Why the shapes matter

The pass costs one push and one pop per bar per row whatever the matrix holds, but the shape decides how tall the bars grow and whether a run survives from one row to the next.

## A matrix of ones

Two rows of three ones. Every column grows by one each row, so the heights are one, one, one and then two, two, two.

- Six pushes and six pops over the two rows.
- The largest area is six, which is the whole matrix.
- The bars never reset, so the last row's heights are the tallest the matrix allows.

## A matrix with one zero

Two rows of three, with the middle cell of the second row a zero. The heights are one, one, one and then two, zero, two.

- Six pushes and six pops again, because the counts depend on the cells and not on their values.
- The largest area is three, from the first row, because the zero splits the second row into two single bars.
- One zero is enough to cut a rectangle that would otherwise span the row.

## A matrix with alternating columns

Two rows of one, zero, one. The heights are one, zero, one and then two, zero, two.

- Six pushes and six pops.
- The largest area is two, a single column two rows tall.
- The zero column keeps the two live columns apart for every row, so no rectangle can ever join them.

## What the shapes share

The counts are the same in all three: six pushes and six pops over two rows of three columns, because every bar is pushed once and closed once whatever its height. What changes is only the areas, which follow the heights, and the heights follow the zeros. A reader who predicts the counts from the shape is reading the wrong thing; the counts come from the cells, and the shape only decides where the areas are.

![Diagram: All ones grow](../diagrams/mr-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["All ones grow"]
 A --> B["One zero splits"]
 B --> C["Alternating restarts"]
```

</details>

