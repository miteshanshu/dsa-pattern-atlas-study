[Queue](../README.md) | [Repository root](../../README.md)

# One Layer Is One Minute

## Why a pass is a minute

Every cell in a pass was reached in the minute before it, so everything the pass reaches is reached one minute later. That makes the pass itself the unit of time: count the passes that actually reach something, and the count is the answer.

The width is read at the top of the pass for the same reason it was read in the tree row: everything waiting at that moment is at the same distance from the nearest source, so the width is exactly the ring about to spread.

## What the pass does

- Read the queue's size and loop that many times.
- Take a cell and look at its four neighbours.
- Skip a neighbour that has already been seen, whatever it holds.
- Mark and queue a fresh neighbour, and count the fresh cells down.

## What ends the walk

- The walk ends when the queue is empty, which happens after the last ring has spread and reached nothing new.
- If the fresh count is zero at that point, the answer is the number of minutes counted.
- If the fresh count is above zero, at least one fresh cell was walled off by empty cells, and the answer is `-1`.

## What the counts show

On the lesson the passes have widths of two, four and five: the two sources, then the four cells they reach, then the five cells those reach. Three passes, and two of them reached something new, so the answer is two minutes. The widest layer is five, which is the middle ring.

On a grid of four rotten cells and nothing else, one pass of width four runs and reaches nothing, so the answer is zero rather than one. That is the case worth checking, because counting the passes instead of the minutes would answer one.

## Where it goes wrong

- Counting the last pass, which reached nothing, as a minute of its own.
- Counting the sources' pass as a minute, which reports every answer one too large.
- Testing the fresh count before the walk instead of after it, so a grid that never turns answers zero.
- Answering the number of minutes even when a fresh cell is left, which hides the grid that can never be finished.

![Diagram: the width read first, the ring spread out](../diagrams/ms-layers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the width first"]
 A --> B["Spread one ring out"]
 B --> C["Minutes grow by one"]
```

</details>
