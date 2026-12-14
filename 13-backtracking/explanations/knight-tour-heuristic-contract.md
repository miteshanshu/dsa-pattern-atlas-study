[Backtracking](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The class and its walk

The lesson class is KnightTour, and its work is done by one method:

- search(size, startRow, startCol, heuristic) returns a result object that carries the tour it found, or nothing, together with the counters of the walk.
- exists(size, startRow, startCol) answers the row's question with the ordered walk.
- tour(size, startRow, startCol) returns the ordered tour, or null when there is none.
- isTour(order, size, startRow, startCol) checks a tour against the board and the eight moves.

The reference class is TourOracle, which has no ordering at all and counts tours up to a limit.

## The counters and what each one means

- calls is the number of times the walk entered a square, including the entry that finds every square filled.
- placements is the number of squares the walk filled.
- deadEnds is the number of placements it took back.
- depth is the largest number of squares that were filled at the same time.

The counters are facts about one run. The demo prints them for the two boards, and the ledger page reads them one call at a time for the five by five board.

## The inputs it refuses

The class refuses a board below one square or above eight, and a start outside the board. Each of these throws an argument error rather than returning a quiet answer, because a silent answer to a malformed board would be wrong in a way a reader could not see.

The eight square limit is the class's own, not the problem's. It keeps the exhaustive runs on the boards with no tour small enough to read, and it is stated here so that a reader who wants a larger board knows to change the limit deliberately.

## What the answer is

A tour is an array of one number per square, holding the move on which the knight stood there, counting from one. A square that was never visited holds a zero. The result object hands back a copy, so a caller that edits the array cannot change what the class recorded.

isTour accepts a tour only when the array is the right size, the start square holds one, every number from one to the square count appears exactly once, and every step is one of the knight's eight moves.

## The three practice classes

The row's three practice problems have their own classes, and they keep their own promises:

- RookCaptures answers the number of pawns a rook attacks, walking out in four directions and stopping at the first piece.
- KnightTourCheck answers whether a given grid is a valid knight's tour, starting at the top left cell.
- MoveCombinations answers how many move combinations leave no two pieces on the same square at any second.

## How the promises are checked

Twelve JUnit methods hold the class to these promises. They check the two boards with their calls, placements, undos and depth, validate the ordered tour and reject a broken one, compare the ordered walk with the plain oracle on every board from one to five squares, count the tours of the five by five board, check each refused input, and check that a caller's array comes back unchanged. The three practice classes are checked against the official examples and against their own references.

![Diagram: What a call promises](../diagrams/knight-tour-heuristic-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["search returns a result"] --> B["The tour or nothing"]
 B --> C["Four counters of one run"]
 C --> D["A copy, not the record"]
 D --> E["Refused inputs throw"]
```

</details>

## What the class does not promise

It does not promise that the ordered walk is faster than the plain one on every board, and it does not promise a bound on the calls. It does not promise anything about boards above eight squares, because it refuses them. Those limits are the honest shape of a heuristic in this row.
