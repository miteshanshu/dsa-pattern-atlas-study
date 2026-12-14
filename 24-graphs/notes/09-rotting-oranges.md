# Rotting Oranges

## What the row asks

The last two rows walked a grid from one cell, and then from a whole edge. This row walks it from a set: every rotten orange in the box is a start, and the question is how many minutes pass before no fresh orange is left.

Nothing about the walk changes. The queue starts with more than one cell, which is the only new idea in the row, and everything else follows from it. A cell is reached in the minute that matches its distance to the nearest rotten orange, because the walk spreads one layer at a time and the layer that arrives first is the closest one.

## The board

The board holds three values: zero for an empty cell, one for a fresh orange and two for a rotten one. Empty cells are walls, so the walk passes through neither of them, and a fresh orange that no rotten orange can reach by a path of fresh oranges is never turned.

That last case is the whole of the negative answer. If a fresh cell is left when the queue empties, the board can never be cleared, and the answer is minus one rather than a large number. The row's code decides that by counting the fresh cells first and answering only when the count reaches zero.

## The spread in four steps

Seed the queue with every rotten orange before anything is read. Count the queue's width, then take exactly that many cells and turn the fresh neighbours of each one. Each pass is one minute, and the answer is the number of passes that turned something.

Reading the width at the top of a pass is what makes the count a count of minutes rather than a count of cells. A pass that turns nothing never happens, because the loop stops as soon as no fresh cell is left, so the last pass is always one that turned something and the count is exact.

![Diagram: the rotting spread](../diagrams/09-rotting-oranges.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Board of fresh and rotten"] --> B["Seed every rotten cell"]
    B --> C["Spread one ring a minute"]
    C --> D["Fresh left? answer -1"]
    D --> E["Else the ring count"]
```

</details>

## The same walk, a second question

The second practice problem asks for the distance of every cell from the nearest zero. That is the same seeded walk with the sources being the zeros, and with the answer kept per cell rather than counted once.

The difference is only what is written down. In the rotting board the ring count is the answer and no table is needed; in the matrix every cell needs its own number, so the distance is stored when the cell is first reached and the walk reads it back from the neighbour it came from.

## The row's code

`FloodFill`'s chapter neighbour here is `MultiSourceBfs`: `minutesToRot` seeds every rotten cell, counts the rings and answers minus one when a fresh cell is left, `nearestZeroDistance` seeds every zero and answers a distance matrix with minus one for a cell no zero can reach, and `countSources` reports the seed count the lesson quotes. `Q994` hands its grid to the minutes, `Q542` answers a new matrix, and `MultiSourceBfsDemo` prints the lesson and both official example pairs.

The refusals are the chapter's usual four: a null grid, an empty one, a grid whose rows are not all the same length, and a value the grid cannot hold. The second walk has one more, because a distance walk over a grid that may hold a two has no meaning.

## Where the row sits

This is the ninth row of chapter 24, and the first whose queue starts with more than one cell. The two rows before it filled one region and marked one edge; this one answers a question about all the sources at once, and the rows after it use the same seeding for the shortest path in a maze and for the nearest exit.
