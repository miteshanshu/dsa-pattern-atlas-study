[Backtracking](../README.md) | [Repository root](../../README.md)

# Practice route for the knight's tour

## What this route is for

The row's technique is a search whose only addition is the order in which candidates are tried. The three problems below practise reading a board, validating a search result, and searching a board where several pieces move at once. None of them orders knight moves, and the page says so plainly.

## The three problems

- Easy: 999 Available Captures for Rook. A rook walks out in four directions and stops at the first piece it meets, counting a pawn and stopping on a bishop. It is the row's move generation without the search: the four directions are the move list, and the stop rule is what keeps the walk short.
- Medium: 2596 Check Knight Tour Configuration. A filled grid holds the move number of every square, and the question is whether a knight starting at the top left could have visited the squares in that order. This is the validator reading of the row, and it is the closest of the three to the row's own subject.
- Hard: 2056 Number of Valid Move Combinations On Chessboard. Every piece picks a direction and a number of squares, all pieces travel at the same time, and no two may share a square at any second. The choices per piece are listed and then combined with a collision check, which is a search over move combinations with pruning.

![Diagram: Practice route](../diagrams/knight-tour-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["999 walks out and stops"] --> B["2596 validates a tour"]
 B --> C["2056 combines moves"]
 C --> D["Only 2596 is a tour"]
```

</details>

## How each one is read

999 is solved by finding the rook, then walking out in four directions until the edge or a piece. A pawn is counted and the walk in that direction stops; a bishop stops the walk without a count. Eight squares each way makes the walk constant work per direction.

2596 is solved by reading the grid into where each move happened, then walking the moves in order and testing each step against the eight moves. It also has to reject a grid whose zero is not the top left cell, which is the rule that a tour starts where the statement says it starts.

2056 is solved by listing every way each piece can travel, including standing still, and then trying one way per piece. A combination is rejected as soon as two pieces share a square at the same second, which is checked by walking the seconds up to the longer of the two journeys.

## What the practice does not cover

None of the three needs a heuristic ordering. 999 has one piece and no search, 2596 validates an answer instead of searching for one, and 2056 searches combinations of pieces rather than a single walk over a board.

The row's own search is exponential, and the practice problems are not: 999 is linear in the board, 2596 is linear in the squares, and 2056 is exponential only in the number of pieces, which the statement keeps at four.

## The order to solve them

Start with 999, because the four directions and the stop rule are the row's move list in its simplest form. Then 2596, which is the validator of the row written as a whole problem. Then 2056, which needs the collision check written down before any code.
