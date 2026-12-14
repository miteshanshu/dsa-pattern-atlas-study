# Ledger for the lesson maze

[Backtracking](../README.md) | [Repository root](../../README.md)

## The maze

Three rows and four columns, with the wall at the second row and the third column:

```text
row 0: . . . .
row 1: . . # .
row 2: . . . .
```

The walk starts at row 0, column 0 and ends at row 2, column 3. It tries down, right, up, left.

![Diagram: Ledger of the lesson maze](../diagrams/rat-in-a-maze-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the top left"] --> B["Try down first"]
 B --> C["A branch reaches the goal"]
 C --> D["Record the path and return"]
 D --> E["Clear the mark, try the next move"]
 E --> F["Seven paths, then the walk ends"]
```

</details>

## The seven paths

The walk records seven paths, in this order:

- D D R R R, five moves, the shortest.
- D D R U U R R D D, nine moves.
- D R D R R, five moves.
- D R U R R D D, seven moves.
- R D D R R, five moves.
- R D L D R R R, seven moves.
- R R R D D, five moves.

Four of the paths have five moves, which is the smallest possible, because the goal is five steps from the start, two rows down and three columns right, and the wall leaves the bottom row open. Two paths have seven moves and one has nine. The nine move path is the one that climbs back to the top row and comes down the far column.

## The counters

One call of the walk made thirty eight calls in all, reached a depth of ten cells and tried thirty seven moves. The depth of ten is longer than any path: the walk descends into a branch that cannot reach the goal, and that branch is deeper than the paths it records. The difference between the number of moves tried and the number of calls is the move that starts the walk, which is not tried but taken.

The same walk on a three by three grid with no walls records twelve paths in fifty one calls at depth nine, and a three by three grid with the centre closed records two paths in nine calls at depth five. The four by three version of the lesson maze records two paths in nineteen calls, which shows how much one wall can change the tree.

## What the ledger shows

The numbers move together. More open cells mean more paths and more calls, and a wall near the start cuts the tree before it grows. The path form is the one that lets a reader check the count by hand, which is why the lesson uses it as the evidence for the count and the shortest forms.
