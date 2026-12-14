[Stack](../README.md) | [Repository root](../../README.md)

# The rule that keeps the stack decreasing

## The invariant

At every moment the stack holds the positions that can still answer a later value, and their values decrease from the bottom to the top. The top is therefore the nearest and smallest candidate, which is the one an arrival should be compared with first.

The invariant explains both halves of the loop. A position is pushed after every candidate not greater than it has been popped, so the value below it is greater than it. A position is popped only when an arrival is greater than or equal to it, and the value that remains on top is that arrival's answer.

## The loop

For each position from left to right:

- While the stack is not empty and the value at the top is less than or equal to the arriving value, pop the top.
- If the stack is not empty, the top is the answer for this position.
- Push the arriving position.

The comparison is less than or equal, not less than, because an equal value is not a greater one. That single character decides whether a run of equal values can answer itself, and it is the opposite choice from the next smaller row.

## Why the top is the right comparison

Suppose the stack holds five below and two above, and a value four arrives. Four is not less than two, so two is popped, because two can never answer anything to its right that four would not answer first. Five is greater than four, so five answers four, and four is pushed above five.

If the stack had kept two below five, four would have been answered by two, which is to the left of five and not the nearest greater value. The decreasing order is what prevents that.

## Why the total work is linear

Each position is pushed once and popped at most once, so the pops over the whole pass are bounded by the length. A rising array pops every position at the next one and still totals one pop per position.

## What the pass cannot do

It answers the previous greater value for each position. The next greater value needs a pass from the other end, and a problem that needs both bounds, like the sum of subarray strengths, needs two passes or a stack that carries the boundary as it goes.

![Diagram: The top is the nearest candidate](../diagrams/pg-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The top is the nearest candidate"]
 A --> B["A value not greater is popped"]
 B --> C["The new top answers the arrival"]
 C --> D["A greater top just waits"]
```

</details>

