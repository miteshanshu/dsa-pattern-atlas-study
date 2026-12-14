[Queue](../README.md) | [Repository root](../../README.md)

# The Stack Way

## Why a stack reverses

A stack gives out the value it took last. A line gives out the value it took first. So if every value of the line is pushed onto a stack in the line's order, the stack's first pop is the line's last value, and pouring the stack back into the line writes the values in reverse.

The move is exactly two drains:

- Drain the line into the stack: one dequeue and one push per value, so the stack's top is the newest value in the line.
- Drain the stack into the line: one pop and one enqueue per value, so the line now starts with the value that was last.

## What it costs

- Two passes over the values, one each way, so `2n` calls in total.
- One extra container holding every value at the same time, which is `n` cells.
- The line is empty between the two drains, so the peak size is the original `n` rather than `2n`.

## What the counters show

On five values the counters read ten enqueues and five dequeues: five values entered at the start and five more entered during the pour back. The stack reads five pushes and five pops. Every value was taken out of the line once and put back once, and no value was moved twice.

## When this is the right way

- The line is a real object with only enqueue and dequeue, and a second container is allowed.
- The reversal is a step in a larger routine and the stack is already there.
- The order has to be turned around at a known point, so the two drains can be written as one block.

## Where it goes wrong

- Pushing only part of the line, which reverses only that part.
- Pouring back into a line that still holds values, which puts the reversed block behind them instead of in front.
- Reading the line between the drains, when it is empty and will refuse.
- Claiming the stack makes the reversal cheaper than the recursion, when both move every value once.


![Diagram: two drains, one reversal](../diagrams/rv-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Drain the line onto a stack"]
 A --> B["The last value is on top"]
 B --> C["Pour it back into the line"]
```

</details>
