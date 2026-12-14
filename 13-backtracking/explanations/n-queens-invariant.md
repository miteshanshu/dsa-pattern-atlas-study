# Why every board appears exactly once

[Backtracking](../README.md) | [Repository root](../../README.md)

## The claim

The search writes every placement of n queens with one queen per row and no shared column or diagonal, and it writes each of them once. Nothing that breaks a constraint reaches the list, and no valid board is missed.

The argument has two halves, as in every search of this chapter. Everything written is a board, because a queen is placed only after the three constraints allow its square. Every valid board is written, because following a board down the rows chooses, at each row, the column that board puts its queen in, and that column is allowed at that moment.

![Diagram: One board, one path](../diagrams/n-queens-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A solution board"] --> B["Its first row has one column"]
 B --> C["The search takes that column"]
 C --> D["Each row narrows to one choice"]
 D --> E["One path only"]
 E --> F["Every board written once"]
```

</details>

## Why there is only one path

A board names one column for each row, so the path that follows it is fixed: at row zero the search must take the column of the board, and at every later row it must take the next column of the board. There is no second path, because a path is a sequence of choices and the board is exactly that sequence. This is what one queen per row buys: the choices are already a sequence, not a set, so no two orders of the same set of squares can both be built.

## Why the pruning loses nothing

A candidate is refused only when it shares a column or a diagonal with a queen already placed. Any board that contains that square also contains those queens in the rows above, so the board itself would break the constraint. Refusing the candidate therefore drops only boards that are not solutions.

The refusal is also final. Nothing placed in a deeper row can remove a clash between two queens already on the board, so a branch that is refused at row r cannot become valid at row r plus one. That is why the search may return from the branch instead of trying to repair it.

## Why the two forms agree

The scanning form refuses a candidate when an earlier queen shares its column or sits at the same distance in rows and columns. The tracking form refuses it when the column flag, the down-right flag or the down-left flag is set. The flags are set exactly for the squares those earlier queens attack: the column is the column, the down-right diagonal is the row plus the column, and the down-left diagonal is the row minus the column. Two forms, one rule, so the same tree and the same list.

## What this does not cover

The argument says nothing about how many boards exist, which is the search's own count and not a formula the lesson derives. It also says nothing about the order of the boards inside the list, which is not promised: the two forms reach the boards in the same sequence here because they try the columns in the same order, and a different order of trying the columns would change the sequence and not the set.
