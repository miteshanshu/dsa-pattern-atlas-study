# 130 Surrounded Regions

[The row itself](../notes/08-flood-fill.md) · [The practice pair](../problem-sets/flood-practice.md) · [Chapter 24](../README.md)

![Diagram: capturing the surrounded regions](../diagrams/flood-solution-130.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Walk in from the border"] --> B["Mark every O reached"]
    B --> C["Read the board once"]
    C --> D["O still standing becomes X"]
    D --> E["Marked cells go back to O"]
```

</details>

## The problem

A board of X and O, and the question of which O regions are surrounded, where a region is surrounded when none of its cells lies on the edge. The answer is written into the board, and nothing is returned.

## The route

The compiled [Q130](../src/main/java/atlas/graphs/Q130.java) marks what the border reaches, then reads the board once and swaps the two remaining cases:

```java
                if (board[row][column] == OPEN) {
                    board[row][column] = WALL;
```

The mark is a third character the board cannot hold, which is what lets the second pass tell a kept cell from a captured one. Without it the pass could not know whether an O had been reached from the edge.

## Why the border is the right start

A region is surrounded exactly when no cell of it lies on the edge, and a cell lies on the edge exactly when the outside reaches it. So the regions that survive are the ones the border walk marks, and everything the walk does not mark is captured.

Stating it that way is the whole proof, and it is why the route never has to test a region cell by cell for a border cell.

## The official examples

The first board has a block of three O cells in the middle and a single O at the bottom left. The block is captured and the single cell survives, because it lies on the edge.

The second board is a single X, which the route leaves alone. Both are in [the practice tests](../src/test/java/atlas/graphs/FloodFillPracticeTest.java), with a diagonal board that keeps the two corners and captures the middle.

## Costs

The border walk costs the perimeter to seed and then reads every cell the outside reaches once, and the pass afterwards reads the whole board once, so the time is the number of cells. The space is the frontier, which is one ring of the outside region.

Nothing is allocated beyond the queue, because the mark lives in the board itself and the second pass puts it back. That is the reason this route is the one to write under an interviewer's eye: it is one walk and one pass, with no second structure to explain.
