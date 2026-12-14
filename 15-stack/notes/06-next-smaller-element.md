[Stack](../README.md) | [Repository root](../../README.md)

# Next Smaller Element

## The row and what it asks

This row is the last one's question with the comparison turned around: for every position, which position to the right holds the first smaller value, or nothing if none does. The source maps the row to one technique label, Monotonic Increasing Stack.

The change looks like a one word edit and it changes the shape of the structure. The last row kept the waiters in decreasing order, because a greater arrival had to meet the smallest waiter first. This row keeps them in increasing order, because a smaller arrival has to meet the largest waiter first. The rest of the pass is the same: pop while the arriving value beats the top, record the arriving position as each popped position's answer, and push the arrival.

## Why the stack stays increasing

When a position is pushed, every value below it is at most as large as it is, because anything smaller that was waiting has just been answered and popped. So the stack increases from the bottom to the top, and the top is the largest waiter, which is the value a smaller arrival is most likely to beat.

The order is again maintained by the pops rather than by a sort, and it is what makes one comparison per pop enough.

## What the row counts

- The reads, one per position.
- The pushes, one per position.
- The pops, at most one per position, and exactly the positions that have a smaller value later.
- The waiters left at the end, which are the positions with no smaller value to their right.

The same four numbers as the last row, because the cost argument does not depend on which way the comparison points.

![Diagram: Each value waits for a smaller one](../diagrams/06-next-smaller-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each value waits for a smaller one"]
 A --> B["The stack keeps the waiters"]
 B --> C["A smaller value answers the top"]
 C --> D["The rest stay waiting"]
```

</details>

## The lesson array

Eight values: five, two, seven, four, three, eight, one, six.

- Five waits and two answers it, so the first answer is position one.
- Two waits until the one at position six arrives, because nothing between them is smaller.
- Seven is answered by four, four by three, and three by the one at position six.
- Eight is answered by the one at position six as well, and the one itself is never answered.
- Six arrives last and waits to the end.

The answers are one, six, three, four, six, six, none and none, with eight pushes, six pops and two positions left waiting. The direct scan reads twelve pairs on the same array, and the three positions answered by the one value at position six are the work the stack saves.

## The three shapes worth knowing

- A rising array answers nothing and pops nothing, so the stack grows to the length of the array. This is the mirror of the last row's falling case.
- A falling array answers every position at the next one, so the stack never holds more than one value.
- Equal values do not answer each other, because the question asks for a value strictly smaller, so a run of equal values sits on the stack together.

## What the answer has to keep true

- The lesson array gives the same answers on both routes, with eight pushes, six pops and two left waiting.
- Random arrays agree with a scan that shares no code with either route, on three hundred cases.
- Every answer points at a position to the right, at a strictly smaller value, and at the nearest such position.
- The stack route reads each position once and pushes each position once, and pops no more than the length.

## Where this goes next

The next two rows ask the same questions about the left rather than the right, which is a pass from the other end, and then the rows that measure spans and areas with the same waiters.

