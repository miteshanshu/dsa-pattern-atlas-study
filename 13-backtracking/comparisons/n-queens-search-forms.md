# Scan, track, and the plain walk over every column choice

[Backtracking](../README.md) | [Repository root](../../README.md)

## Three ways to reach one list of boards

The row publishes two techniques, Constraint Checking and Column and Diagonal Tracking, and the lesson carries one form for each plus an oracle that has no pruning at all. Putting them side by side shows what each form spends and where the pruning happens.

- The scanning form keeps the array of placed columns and tests a candidate against every queen above it. Memory is the array and the recursion.
- The tracking form keeps three arrays of flags, one per column and one per diagonal in each direction, so a candidate costs three lookups. Memory is the array, three flag arrays and the recursion.
- The oracle walks every permutation of the columns, which is one queen per row and every column used once, and keeps the permutations that pass the placement check. It is the slow reference, not a solution.

![Diagram: Three roads to one list](../diagrams/n-queens-search-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The same board"] --> B["Scan the placed queens"]
 B --> C["Three arrays of flags"]
 C --> D["Every permutation of columns"]
 D --> E["One list of boards"]
```

</details>

## Where they differ

- The scanning form is the one the row's first technique names, and it needs nothing but the placed array. Its cost per candidate grows with the row, because a candidate in row r compares against r queens.
- The tracking form is the second technique, and its cost per candidate is three lookups whatever the row. It pays for that with three flag arrays of size n, 2n and 2n, and with the discipline of clearing a flag on the way out.
- The two forms visit the same tree, so they make the same number of calls: two thousand and fifty seven for eight queens. What differs is the work counter, forty six thousand seven hundred and fifty two comparisons against forty seven thousand one hundred and sixty lookups at that size.
- The oracle costs n factorial placements for a list that the search reaches far sooner, and it keeps every column used once, which the search does not require. It is there so the tests have a second opinion that shares no pruning rule with either form.

## Which one to reach for

Use the scanning form when the board is small or when the reader is meeting the constraint test for the first time, because the rule is visible in one line. Use the tracking form when the board grows, or when the same three-array bookkeeping is needed for a related problem such as a sudoku grid or a board with more than one piece. Use the oracle only to check a form, never to answer a real board.
