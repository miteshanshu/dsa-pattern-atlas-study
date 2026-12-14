# Practice: three problems on boards, squares and four numbers

[Backtracking](../README.md) | [Repository root](../../README.md)

## How these were chosen

Each problem below is free on LeetCode and was not used anywhere else in either repository. The first asks for the colour of one square of a chessboard, the second asks which queens can reach a king, and the third asks whether four cards can make twenty four. The first two are board problems that need the geometry the row's constraints are built on, and the third is the same shape of search as the lesson: a choice at each step, an undo, and a test at the end.

![Diagram: From a square to four cards](../diagrams/n-queens-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three problems"] --> B["1812 colour of one square"]
 B --> C["1222 nearest queen each way"]
 C --> D["679 make 24 from four cards"]
 D --> E["Boards and arithmetic"]
```

</details>

## Easy: Determine Color of a Chessboard Square, 1812

The input is a square of the board written as a file letter and a rank digit, and the answer is whether that square is white.

The colours alternate along every row and every column, so a square is white exactly when its file number and its rank number add to an odd number. That is the same parity the row uses when it indexes a diagonal by the row plus the column, read in the other direction. The [solution](../solutions/determine-color-of-a-chessboard-square-1812.md) page has the code.

## Medium: Queens That Can Attack the King, 1222

The input is a list of queen squares and the square of a king, and the answer is the queens that can reach the king.

This problem is the row's constraint test read backwards. Instead of asking which squares a queen attacks, it asks which queen reaches a given square first, so it walks out from the king in the eight directions and stops at the first queen it meets. A queen behind another queen cannot reach the king, which is the same reason a branch of the lesson's search stops at a clash. The [solution](../solutions/queens-that-can-attack-the-king-1222.md) page shows the walk and the pair check the tests use.

## Hard: 24 Game, 679

The input is four cards from one to nine, and the answer is whether some bracketing of the four with the four operations makes twenty four.

The search combines two numbers at a time, tries the six results of that pair, and goes deeper with three numbers left. There is no pruning rule as sharp as a column clash, so the search keeps every branch and tests the final value, which is why the lesson says the twenty four search is the row's shape without the row's pruning. The [solution](../solutions/24-game-679.md) page states the epsilon and the exact fraction check the tests use.

## What to notice

The first problem is the board's parity, the second is the row's line test read from the king outward, and the third is a search with a choice, an undo and a test at the leaf. The lesson's pruning and the second problem's stop at the first queen are the same idea: a queen that blocks another removes the farther one from the answer, exactly as a clash removes a branch.
