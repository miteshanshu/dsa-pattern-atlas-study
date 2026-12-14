[Stack](../README.md) | [Repository root](../../README.md)

# Trapping Rain Water

## The row and what it asks

The eleventh row found the largest rectangle under the bars and the twelfth found one inside a matrix. This row asks what the bars hold between them: how many units of water stand on top of the bars, where every cell holds the height of the shorter of its two walls minus its own height.

The source maps the row to two techniques, Monotonic Stack and Two Pointers, and both guides already exist, so this row reuses [Monotonic Stack](../../patterns/monotonic-stack-basins.md) and [Two Pointers](../../patterns/two-pointers-boundaries.md) and creates no guide of its own.

## Why a stack sees a basin

A basin is a bar with water over it, bounded by a taller bar on the left and a taller bar on the right. The stack keeps the bars whose basin is not yet closed, and their heights fall from the bottom to the top, so the top of the stack is the lowest bar still open.

A taller bar closes the basin over the bar on top. The closed bar is the floor, the bar below it on the stack is the left wall, and the arriving bar is the right wall, so the water added is the width between the walls times the depth from the floor up to the lower wall.

## Why two pointers see the same water

The shorter of the two ends decides everything. If the left bar is not taller than the right one, then no bar further right can be lower than it as a wall, so the water over the left cell is settled and the left pointer moves in. The right side waits its turn, and the pointers meet after one step per bar.

## What the row counts

- The reads, one per bar for the stack, and one per step of the pointers.
- The pushes, one per bar, because every bar waits once.
- The pops, one per bar that is ever a floor.
- The bars still open at the end, which are the bars of the last descent, and they hold no water.

## The lesson bars

Six bars: four, two, zero, three, two, five.

- The zero is the deepest floor, and the water over it is two, because the walls are the two on its left and the three on its right.
- The two at the second bar holds two, the three holds one and the two at the fifth bar holds one.
- The three at the fourth bar closes two basins at once, the one over the zero and the one over the two before it.

The total is nine, with six pushes, five pops and one bar left open, and the pointers reach it in five steps against forty two reads for the scan of both walls at every cell.

## What the answer has to keep true

- All three routes give nine on the lesson bars.
- Random bars agree with a level sweep that shares no code with any route.
- A rising run and a falling run hold nothing, and a single bar holds nothing.
- A flat run holds nothing, because no bar is lower than its neighbour.

## Where this goes next

The next rows use the same stack on strings and digits, where a pop is a choice about what to keep rather than a wall that closes a basin. The practice problems here read two sides of a sequence: a middle value with a smaller one before it and a larger one after it, and a bag spent from both ends.

![Diagram: Water sits on the shorter wall](../diagrams/13-trapping-rain-water.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Water sits on the shorter wall"]
 A --> B["The stack holds a basin"]
 B --> C["A taller bar closes it"]
 C --> D["The depth is the lower wall"]
```

</details>

