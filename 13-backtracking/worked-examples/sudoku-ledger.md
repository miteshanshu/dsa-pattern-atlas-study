# Ledger: the first empty cell of the puzzle

[Backtracking](../README.md) | [Repository root](../../README.md)

## The case

The puzzle has fifty one empty cells and one solution. The first empty cell is row zero, column two. Its row holds five, three and seven, its column holds eight, and its box holds five, three, six, nine and eight, so the digits that survive are one, two and four. Both forms try those three in order.

![Diagram: The first empty cell](../diagrams/sudoku-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Row 0 column 2 is empty"] --> B["Row holds 5, 3, 7"]
 B --> C["Column holds 8"]
 C --> D["Box holds 5, 3, 6, 9, 8"]
 D --> E["One, two and four survive"]
 E --> F["Four leads to the grid"]
```

</details>

## The flag form, cell by cell

- Before the search starts, the flags are built from the puzzle: the five, three and seven of row zero set three flags in that row, the eight of column two sets one flag in that column, and the box that holds rows zero to two and columns zero to two sets flags for five, three, six, nine and eight.
- At row zero, column two, the flag form looks up three flags for the digit one and finds none of them set, so it places the one. That branch is walked deeper and dies, and the placement is undone with its three flags cleared.
- The digit two is placed next, that branch is walked and dies as well, and the digit four is placed. That branch reaches a full grid, so the search stops and returns it.
- The answer begins with five, three, four, six, seven, eight, nine, one, two in its first row and ends with three, four, five, two, eight, six, one, seven, nine in its last.

Four thousand two hundred and nine calls are made across the whole search, and the deepest call has fifty one digits placed, which is every empty cell.

## The scanning form, on the same tree

- The same three digits are tried in the same order at the same cell, so the same branches are walked and the same grid comes out.
- What changes is what a candidate costs. At row zero, column two the scanning form reads nine cells of the row, nine of the column and nine of the box for the digit one, and it stops as soon as it meets the digit in one of them. Across the puzzle it spends three hundred and thirty four thousand six hundred and fifty three comparisons against the flag form's hundred and twelve thousand nine hundred and fifty six lookups.

## What the branch that died shows

The digit one at row zero, column two is legal by all three tests and still leads to no grid. That is the difference between a constraint and a solution: the constraint says the digit does not clash now, and the search has to walk deeper to find out whether the rest of the grid can still be filled. A sudoku has no local rule that decides the answer cell by cell, which is why the row needs the walk at all.
