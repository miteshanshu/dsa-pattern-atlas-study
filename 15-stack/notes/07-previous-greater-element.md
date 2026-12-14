[Stack](../README.md) | [Repository root](../../README.md)

# Previous Greater Element

## The row and what it asks

This row turns the last two around twice: the comparison is greater again, and the direction is now the left. For every position, which position to its left holds the first greater value, or nothing if none does. The source maps the row to one technique label, Monotonic Stack, which already has a guide, so this row reuses it.

The change is a pass in the same direction as the array but a look backwards. Each value can answer every position that is still waiting and smaller than it, which is a property of the future for those positions and of the past for this one. The stack holds the candidates, and the candidates decrease from the bottom to the top, so the top is the nearest candidate and the smallest one.

## Why the stack stays decreasing

When a position is pushed, every value below it is greater than it, because anything not greater has just been popped. So the stack decreases from the bottom to the top, and the top is the value most likely to be beaten by the next arrival.

The order is maintained by the pops rather than by a sort, and it is what makes one comparison per pop enough.

## What the row counts

- The reads, one per position.
- The pushes, one per position.
- The pops, at most one per position, and exactly the positions that meet a greater value later.
- The waiters left at the end, which are the positions with no greater value to their right.

## The lesson array

Eight values: two, five, one, six, three, eight, four, seven.

- Two waits, and five arrives and pops it without answering it, because five is greater and being popped is not the same as being answered.
- Five waits, and nothing after it is greater, so it is never answered.
- One is answered at position one, and six pops one and five before waiting itself.
- Three is answered by six, and eight pops three and six before waiting.
- Four is answered by eight, and seven pops four and answers at eight.

The answers are none, none, one, none, three, none, five and five, with eight pushes, six pops and two positions left waiting. The direct scan reads fourteen pairs on the same array, and the two positions answered by the eight are the work the stack saves.

## The three shapes worth knowing

- A rising array pops every position at the next one and answers nothing, so the stack never holds more than one value.
- A falling array pops nothing and answers every position at the one before it, so the stack grows to the length of the array.
- Equal values pop each other, because the question asks for a value strictly greater and an equal value is not one, so a run of equal values leaves only its last position on the stack.

## What the answer has to keep true

- The lesson array gives the same answers on both routes, with eight pushes, six pops and two left waiting.
- Random arrays agree with a scan that shares no code with either route.
- Every answer points at a position to the left, at a strictly greater value, and at the nearest such position.
- The stack route reads each position once and pushes each position once, and pops no more than the length.

## Where this goes next

The next row asks the same question about smaller values, and the two rows after it measure spans and areas with the same candidates, which is where the guide for this label is worked out in full.

![Diagram: Each value looks left](../diagrams/07-previous-greater-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each value looks left"]
 A --> B["The stack holds the candidates"]
 B --> C["A greater value answers the top"]
 C --> D["The rest keep waiting"]
```

</details>

