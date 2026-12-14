# The row's practice pair

[The row itself](../notes/10-shortest-path-in-binary-matrix.md) · [Chapter 24](../README.md)

![Diagram: the practice pair](../diagrams/gridbfs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["A board of cells"] --> B["Cells on one clear path?"]
    A --> C["Throws across a board of squares?"]
    B --> D["1091: the cells"]
    C --> E["909: the throws"]
```

</details>

## 1091 Shortest Path in Binary Matrix

A grid of zeros and ones, and the question of how many cells lie on the shortest clear path from the top left corner to the bottom right, where a step may go to any of the eight neighbours. The answer is a number, and minus one stands for no path.

The route is the row's own walk: count the start, take one ring per step, and stop the moment the destination is taken. Its official examples answer two, four and minus one, and the third is the case where the start itself is blocked.

## 909 Snakes and Ladders

A square board of square numbers, where minus one is an ordinary square and any other value is a snake or a ladder. The question is the fewest throws of a die to reach the last square, or minus one when no sequence of throws gets there.

The route is the same walk over an implicit graph: the squares are the vertices, a throw of one to six is an edge, and a landing on a snake or a ladder is a jump. Its official examples answer four throws and one.

## Why the pair is these two

Both problems are the same walk and neither of them builds a graph. The first computes its neighbours from a row and a column; the second computes them from a square number and a board whose rows alternate direction.

That is the distinction the row teaches: a graph does not have to exist as a structure to be walked, and the two problems show the two ways a grid supplies its own edges. A reader who can do both has seen the technique rather than one board.

## What to check before submitting

The neighbour rule must match the statement. Eight neighbours for the first problem and not four, because a diagonal gap is a gap a four-neighbour walk cannot cross, and the first official example exists to catch that.

The count must be of cells and the stop must be at the destination. A walk that counts steps answers one less everywhere, and a walk that reads its answer after the queue empties still answers correctly but does no less work than the table form.

The board reading must be checked on a board of more than one row. The direction alternates, and a mapping that reads every row left to right passes a one-row board and answers the wrong square on every other.
