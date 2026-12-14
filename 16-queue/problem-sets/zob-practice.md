[Queue](../README.md) | [Repository root](../../README.md)

# Practice: Signs and Obstacles

## What the two problems ask

- 1368, Minimum Cost to Make at Least One Valid Path in a Grid, gives a grid where every cell has a sign pointing right, left, down or up, and asks for the fewest signs to change so that a path follows the signs from the top left cell to the bottom right one.
- 2290, Minimum Obstacle Removal to Reach Corner, gives a grid of empty cells and obstacles, and asks for the fewest obstacles to remove so that a path of up, down, left and right steps joins the two corners.

Both are a walk whose steps cost zero or one, which is what this row teaches.

## Why they belong to this row

- In 1368 every cell has four possible moves: the one its sign points at costs nothing and the other three cost one, so each cell is a node with one free road and three paid ones.
- In 2290 every move costs what the cell it enters holds, so the whole grid is a graph whose roads cost zero or one.
- Neither can be answered by counting layers, because a free step does not advance a layer, and neither needs a heap, because no step costs more than one.

## How to approach 1368

- Number the cells row by row, so a cell is a node and its four neighbours are the cells around it.
- Give each of the four moves a cost: zero when the cell's sign points that way, one otherwise.
- Run the deque walk from the top left cell, pushing a free move at the front and a paid one at the back.
- Answer the distance of the bottom right cell, and refuse a sign that is not one of the four.

## How to approach 2290

- Number the cells the same way, and give every move the value of the cell it enters.
- Run the same walk from the top left corner, and answer the distance of the bottom right one.
- Refuse a board whose corner holds an obstacle, because the problem guarantees both corners are empty.
- Keep the walk linear, because the board can hold a hundred thousand cells and a heap would pay a logarithm on each of them.

## What the tests check

- Both official examples of 1368, which answer 3, 0 and 1.
- A grid of one cell, which answers 0, and a grid whose only route needs one change, which answers 1.
- A sign of zero, a sign of five, a ragged grid and an empty grid, all refused.
- Both official examples of 2290, which answer 2 and 0.
- A board of one cell, which answers 0, and a two by two board whose only route crosses one obstacle, which answers 1.
- A corner that is an obstacle, a cell holding two, and an empty grid, all refused.
- The agreement of both problems with a plain sweep on a hundred and twenty random boards of each kind.

## What to say about the cost

- Both are linear in the cells, because each cell is settled once and its four moves are read once.
- Both use a distance array, a settled array and a deque, so the memory is linear in the cells.
- Neither sorts, and neither keeps a heap, which is the whole reason the two costs are worth noticing.

![Diagram: signs and obstacles, one walk](../diagrams/zob-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1368 changes signs"]
 A --> B["2290 removes walls"]
 B --> C["Both count paid steps"]
```

</details>
