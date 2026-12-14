# N-Queens

[Backtracking](../README.md) | [Repository root](../../README.md)

## The row and what it asks

The row of the PDF is N-Queens and its techniques are Constraint Checking and Column and Diagonal Tracking. The board is n by n and the answer is every way to put n queens on it so that no two share a column or a diagonal. Rows are free, because one queen is placed in each row.

The counts start small and then grow quickly: one board for n equal to one, none for two and three, two for four, ten for five, four for six, forty for seven and ninety two for eight. The lesson writes those boards two ways and counts them a third time without keeping a list.

![Diagram: N-Queens](../diagrams/09-n-queens.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n by n board"] --> B["One queen per row"]
 B --> C["Test the column against placed queens"]
 C --> D["Or three boolean arrays"]
 D --> E["Place, recurse, undo"]
 E --> F["92 boards at n=8"]
```

</details>

## One queen per row

The first decision removes a whole constraint. If every row holds exactly one queen, no two queens can share a row, so the only clashes left are a shared column and a shared diagonal. The search then becomes a walk down the rows: at row zero it tries every column, and at each later row it tries only the columns that the queens already placed allow.

That is why the answer can be written as an array of n numbers, one per row, where the value is the column of the queen in that row. The board [0, 4, 7, 5, 2, 6, 1, 3] is the first board the search reaches for eight queens, and the lesson draws it with a Q in the named column of every row.

## The two forms

The scanning form keeps the array of placed columns and, for a candidate column, compares it against every queen placed above. Two comparisons decide it: the columns are equal, or the distance between the columns equals the distance between the rows, which is the diagonal.

The tracking form keeps three arrays of flags instead. One flag per column says whether that column is taken, one flag per diagonal that runs down to the right, indexed by the row plus the column, and one flag per diagonal that runs down to the left, indexed by the row minus the column plus n minus one. A candidate then costs three lookups, and the three flags are set on the way into the row and cleared on the way out.

Both forms walk the same tree, so both reach the same boards. For eight queens each makes two thousand and fifty seven calls and places eight queens at its deepest.

## Why the tracking form is worth it

The work counter shows the difference. For eight queens the scanning form spends forty six thousand seven hundred and fifty two comparisons and the tracking form spends forty seven thousand one hundred and sixty lookups, and the lookups are a fixed three per candidate while the comparisons grow with the row. At six queens the scanning form already spends two thousand and sixteen comparisons against two thousand six hundred and eighty two lookups, and the two are close because the boards are small. What changes with n is the shape of the cost per candidate, not the number of candidates.

## The count

The number of boards is asked without a list. The counting method runs the tracking search and returns how many boards it found, so the answer for eight queens is ninety two and the memory stays the recursion, not ninety two arrays. The number of boards is not a formula anyone is expected to recall: it is the search's own count, and the tests hold it to the published values for one through eight.

## Cost

The search visits every prefix that survives the constraints, which is far fewer than n to the n boards and still grows quickly. Eight queens needs two thousand and fifty seven calls, and twelve queens needs fourteen thousand two hundred boards, which is why the lesson stops at twelve. The memory is the array of placed columns, three flag arrays of size n, 2n and 2n, and the recursion of depth n.

## What to read next

The [invariant](../explanations/n-queens-invariant.md) page argues why every board appears once and nothing else does, the [contract](../explanations/n-queens-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/n-queens-search-forms.md) page puts the two forms and the oracle side by side. The [ledger](../worked-examples/n-queens-ledger.md) follows a four by four board through both forms row by row.
