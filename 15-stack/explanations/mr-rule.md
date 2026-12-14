[Stack](../README.md) | [Repository root](../../README.md)

# The rule that turns a row into bars

## The invariant

Before each row's pass, the heights array holds the run of ones above every column, counting the current row. The stack inside the pass holds the columns whose bars are still open, and their heights increase from the bottom to the top.

## The loop

For each row:

- Rewrite the heights: a one adds one to its column, a zero sets that column to zero.
- Run the histogram pass over the heights: for each column and then one past the last, close every open bar at least as tall, take the width as the gap to the bar below, and record the area.
- Push the column when it is a real one.

The two steps are the whole row. The first is one read per cell, the second is one read, one push and one pop per bar.

## Why the heights are enough

A rectangle that ends on this row and covers columns from left to right is all ones exactly when every column in that range has a height of at least the number of rows the rectangle spans. The shortest bar in the range is that number, so the rectangle is a run of bars whose height is its shortest bar.

No other information about the rows above is needed, because a zero anywhere in a column already shows up as a zero height for every row after it.

## Why the total work is linear in the cells

The heights cost one read per cell. The pass costs one push and one pop per bar, so its work is bounded by the columns, and the closing zero makes that true for the last run as well. Over the whole matrix the work is the number of cells times a constant, which is why a two hundred row matrix is no harder per cell than a two row one.

## What the pass cannot do

It gives the area, not the rectangle. A question that needs the corners keeps the best top and bottom rows and the best left and right columns as it goes, and a question about the number of rectangles rather than the largest one needs a different count entirely.

![Diagram: Heights run above a column](../diagrams/mr-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heights run above a column"]
 A --> B["A zero resets the bar"]
 B --> C["The stack closes tall bars"]
 C --> D["The gap is the width"]
```

</details>

