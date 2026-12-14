# The table against the direct scan

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Two shapes for the same question

The direct scan answers one rectangle question by walking its cells: cost O(r * c) for the rectangle, no setup, no extra space beyond the grid. The table pays one build of O(m * n) time and space, then answers each question with four reads. The break-even is repetition: q questions cost O(q * cells) directly against O(m * n + q) with the table, so the table wins as soon as the questions together would re-read the grid more than once.

## Where each side wins

- One small question on a large grid: the scan touches only the asked rectangle, the build touches everything. Direct wins.
- Many questions, or every rectangle tried: the table turns each candidate into O(1), which is what makes problems 1292, 3070 and 2132 feasible at their limits. Table wins.
- Data that changes between questions: every update invalidates the table, and rebuilding per question is worse than scanning. Neither wins; a dynamic structure is the honest tool.
- An operation without subtraction: a rectangle minimum cannot come out of four corners, however many questions arrive. The scan, or a sparse table with its own proof, is the honest tool.

## The space cost is real

The table doubles the memory of the grid and stores it in `long`, eight bytes a cell. At the limits of problem 2132 the grid holds up to 2 * 10^5 cells, so two tables stay small; at the limits of problem 3070 one table of 10^6 cells is about eight megabytes. The lesson keeps the grid and the table, and never mutates the caller's array to save the copy.

![Diagram: the two methods](../diagrams/rect2d-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One question: scan its cells"] --> B
 B["Many questions: build once"] --> C
 C["Each query: four reads"] --> D
 D["Updates: rebuild or pick another structure"] --> E
 E["No subtraction, no table"]
```

</details>


## Measured against the tests

Every claim here is checked by oracles, not clocks. The test class sums thousands of random rectangles both ways and requires equal answers, checks the three problem methods against cell-by-cell walks on small grids, and runs the problem limits once to show the table path completes them. The practice page lists exactly which official examples anchor each problem.
