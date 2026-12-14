[Stack](../README.md) | [Repository root](../../README.md)

# The rule that keeps the stack increasing

## The invariant

At every moment the stack holds the positions that can still answer a later value, and their values increase from the bottom to the top. The top is therefore the nearest candidate, which is the one an arrival should be compared with first.

The invariant explains both halves of the loop. A position is pushed after every candidate not smaller than it has been popped, so the value below it is smaller than it. A position is popped only when an arrival is smaller than or equal to it, and the value that remains on top is that arrival's answer.

## The loop

For each position from left to right:

- While the stack is not empty and the value at the top is greater than or equal to the arriving value, pop the top.
- If the stack is not empty, the top is the answer for this position.
- Push the arriving position.

The comparison is greater than or equal, not greater than, because an equal value is not a smaller one. That single character decides whether a run of equal values can answer itself, and the seventh row makes the opposite choice.

## Why the top is the right comparison

Suppose the stack holds two below and five above, and a value three arrives. Three is not greater than five, so five is popped, because five can never answer anything to its right that three would not answer first. Two is smaller than three, so two answers three, and three is pushed above two.

If the stack had kept five below two, three would have been answered by five, which is not the nearest smaller value. The increasing order is what prevents that.

## Why the total work is linear

Each position is pushed once and popped at most once, so the pops over the whole pass are bounded by the length. A falling array pops every position at the next one and still totals one pop per position.

## What the pass cannot do

It answers the previous smaller value for each position. The next smaller value needs a pass from the other end, and a problem that needs both bounds, like counting all ones submatrices row by row, needs two passes or a stack that carries the boundary as it goes.

![Diagram: The top is the nearest candidate](../diagrams/ps-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The top is the nearest candidate"]
 A --> B["A value not smaller is popped"]
 B --> C["The new top answers the arrival"]
 C --> D["A smaller top just waits"]
```

</details>

