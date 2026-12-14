[Stack](../README.md) | [Repository root](../../README.md)

# Previous Smaller Element

## The row and what it asks

This row is the seventh one with the comparison turned around: for every position, which position to its left holds the first smaller value, or nothing if none does. The source maps the row to the same technique label, Monotonic Stack, and the same guide serves it.

The pass runs left to right and looks backwards. The stack holds the candidates, and they increase from the bottom to the top, because every candidate that is not smaller than an arrival is popped before the arrival waits. The top is therefore the nearest candidate, and the candidate left on top after the pops is the answer.

## Why the stack stays increasing

When a position is pushed, every value below it is smaller than it, because anything not smaller has just been popped. So the stack increases from the bottom to the top, and the top is the value most likely to answer the next arrival.

The order is maintained by the pops rather than by a sort, and it is what makes one comparison per pop enough.

## What the row counts

- The reads, one per position.
- The pushes, one per position.
- The pops, at most one per position, and exactly the positions that meet a smaller value later.
- The waiters left at the end, which are the positions with no smaller value to their right.

## The lesson array

Eight values: six, two, seven, four, one, five, three, eight.

- Six waits, and two pops it without answering it, because being popped is not the same as being answered.
- Two answers seven and four, which are the two positions that find a smaller value right behind them.
- One pops four and two, and nothing answers it, because no value before it is smaller.
- Five and three are both answered by the one at position four, and eight is answered by the three.

The answers are none, none, one, one, none, four, four and six, with eight pushes, five pops and three positions left waiting. The direct scan reads twelve pairs on the same array, and the three positions answered by the one at position four are the work the stack saves.

## The three shapes worth knowing

- A rising array pops nothing and answers every position at the one before it, so the stack grows to the length of the array.
- A falling array pops every position at the next one and answers nothing, so the stack never holds more than one value.
- Equal values pop each other, because the question asks for a value strictly smaller and an equal value is not one, so a run of equal values leaves only its last position on the stack.

## What the answer has to keep true

- The lesson array gives the same answers on both routes, with eight pushes, five pops and three left waiting.
- Random arrays agree with a scan that shares no code with either route.
- Every answer points at a position to the left, at a strictly smaller value, and at the nearest such position.
- The stack route reads each position once and pushes each position once, and pops no more than the length.

## Where this goes next

The next row measures spans with the same candidates, and the two after it count submatrices and rectangles, where the previous smaller value and the next smaller value are the two bounds of every band.

![Diagram: Each value looks left](../diagrams/08-previous-smaller-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each value looks left"]
 A --> B["The stack holds the candidates"]
 B --> C["A smaller value answers the top"]
 C --> D["The rest keep waiting"]
```

</details>

