[Queue](../README.md) | [Repository root](../../README.md)

# Three Ways to Answer One Time

## One queue with every source in it

- Every source is queued before the first pass, and each pass spreads one ring outwards.
- The first source to reach a cell is the nearest one, so the cell's distance is its distance to the nearest source.
- Every cell is queued once and taken once, so the walk is linear in the grid.
- This is the walk this row teaches, and the one the guide's template implementation writes.

## One source at a time, repeated

- Walk from the first source to the end, then from the second, and keep the smallest distance each cell received.
- It answers the same distances, because a cell's nearest source is found by one of the walks.
- It costs the grid once per source, which is fine for two sources and hopeless for a grid that is mostly rotten.
- It is the shape to reach for when the sources appear one at a time and each walk has to be reported separately.

## Relaxation, with no queue at all

- Start every source at zero, every fresh cell unknown and every empty cell never.
- Sweep the whole grid and lower a fresh cell's distance whenever a neighbour offers one less than it holds.
- Repeat until a whole sweep changes nothing, which happens after at most as many sweeps as the longest distance.
- It is slower than the queue and needs no frontier, which is why it makes a good oracle for the tests.

## Which is which

- The queue with every source in it is the definition of the nearest source written out.
- One source at a time is the same definition with the comparing done by hand, and it is the version to write when the sources cannot be queued together.
- Relaxation is the definition written as a fixed point, and it costs more time but no queue.

## What all three keep

All three agree on the minutes and on the cells that can never be reached, and the tests compare the walk with the relaxation oracle on a hundred and fifty random grids. They differ in how many times the grid is read, not in what they answer.

![Diagram: three ways, one answer](../diagrams/ms-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A queue from many starts"]
 A --> B["A single start repeated"]
 B --> C["Both agree on the time"]
```

</details>
