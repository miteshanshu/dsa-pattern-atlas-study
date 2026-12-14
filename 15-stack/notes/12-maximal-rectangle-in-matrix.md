[Stack](../README.md) | [Repository root](../../README.md)

# Maximal Rectangle in Matrix

## The row and what it asks

The eleventh row measured one histogram. This row hands the same pass a matrix: a grid of zeros and ones, and the question is the largest rectangle of ones anywhere inside it, counted in cells.

The source maps the row to Histogram + Monotonic Stack, and that guide did not exist before this row, so this row creates [Histogram + Monotonic Stack](../../patterns/histogram-monotonic-stack.md) with its own diagram and links the label to it.

## Why a matrix becomes rows of bars

A rectangle of ones is fixed by its top row, its bottom row, its left column and its right column, which is four choices and far too many to check one by one. The row's idea is to stop choosing the top.

Read the matrix one row at a time and keep, for every column, the number of ones directly above that cell, including the cell itself. That number is the height of a bar standing on the column, and the bars of one row are exactly a histogram.

A rectangle whose bottom edge is on this row is then a run of bars in this histogram, and its height is the shortest bar in the run. The largest rectangle that ends on this row is therefore the largest rectangle under this histogram, which the eleventh row already knows how to find in one pass.

## Why the stack still works on a matrix row

Nothing about the pass changes. The bars increase from the bottom of the stack to the top, a bar at least as tall as the arriving one is closed, and the gap to the bar below gives the width of the run it closes.

What changes is only where the heights come from. A one adds one to its column's bar and a zero drops that bar to zero, so the heights carry the whole column history and the stack never has to look above the current row.

## What the row counts

- The heights, which are rewritten once per cell, so one read per cell per row.
- The reads of the pass, which are the columns plus the closing zero, once per row.
- The pushes, one per bar per row.
- The pops, one per bar per row, because the closing zero ends every run.
- The rows scanned, which is the number of histograms the pass saw.

## The lesson matrix

Three rows and four columns:

- Row zero is one, zero, one, one, so the heights are one, zero, one, one and the best run is two.
- Row one is all ones, so the heights become two, one, two, two and the best run is four.
- Row two is zero, one, one, one, so the heights become zero, two, three, three and the best run is six.

The answer is six, from the two rows one and two and the three columns one, two and three. The pass makes twelve pushes and twelve pops over the three rows, reads fifteen positions, and leaves nothing open, against thirty seven cell reads for the scan that checks every pair of rows.

## What the answer has to keep true

- Both routes give six on the lesson matrix, with the counts above.
- Random matrices agree with a scan that shares no code with either route.
- A zero cell resets its bar, so no rectangle can cross it.
- A single row and a single column are their own cases, and a matrix of zeros answers zero.

## Where this goes next

The next row turns the bars into water: the same open bars, but the answer is what the shorter wall holds between them rather than the largest area under them. The practice problems here are about squares inside a grid, one that needs a border of ones and one whose rows, columns and diagonals all sum the same.

![Diagram: Every row is a histogram](../diagrams/12-maximal-rectangle-in-matrix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every row is a histogram"]
 A --> B["Ones raise a bar"]
 B --> C["A zero drops it"]
 C --> D["The widest run wins"]
```

</details>

