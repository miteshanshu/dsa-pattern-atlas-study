# Flags, a scan of the grid, and a candidate list

[Backtracking](../README.md) | [Repository root](../../README.md)

## Three ways to fill one grid

The row publishes two techniques, Constraint Satisfaction and Backtracking, and the lesson carries one form for each plus an oracle that builds a candidate list for every cell. Putting them side by side shows what each form spends and where the constraint test sits.

- The flag form keeps one flag per digit for each row, each column and each box, so a candidate costs three lookups whatever the cell. Memory is the grid, the recursion and three arrays of ninety flags.
- The scanning form keeps no extra state and tests a candidate by walking its row, its column and its box. Memory is the grid and the recursion.
- The oracle builds the list of digits that survive a scan for the first empty cell and then tries them in order. It is the slow reference, not a solution, and its value is that it shares no bookkeeping with either form.

![Diagram: Three roads to one grid](../diagrams/sudoku-search-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The same puzzle"] --> B["Flags per row, column and box"]
 B --> C["Scan the three lines"]
 C --> D["Candidate list per cell"]
 D --> E["One full grid"]
```

</details>

## Where they differ

- The flag form is the row's first technique, and its cost per candidate is fixed. It pays for that with ninety flags that must be set and cleared with the placement, which is the same discipline the previous lesson's column and diagonal flags needed.
- The scanning form is the row's second technique, and it keeps nothing. Its cost per candidate depends on the grid, because it stops at the first cell that holds the digit, so a clash found early costs less than a clash found late.
- Both forms make the same four thousand two hundred and nine calls on the lesson puzzle and reach the same depth of fifty one, because they fill the cells in the same order and try the digits in the same order. The work counter is where they part: a hundred and twelve thousand nine hundred and fifty six lookups against three hundred and thirty four thousand six hundred and fifty three comparisons.
- The oracle is the form to reach for when the reader wants to see the candidates of one cell. It builds the list first and searches afterwards, so it does more work per call and is easier to read at a glance.

## Which one to reach for

Use the flag form when the grid is the whole state and the reader wants the constraint test to be a lookup, which is the reading the row calls Constraint Satisfaction. Use the scanning form when the code should stay short and the grid is small, or when the flags would need a shape the reader has to work out. Use the oracle to explain a cell, and never to answer a real puzzle in a hurry.
