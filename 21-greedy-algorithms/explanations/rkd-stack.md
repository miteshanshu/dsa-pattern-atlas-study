# Why the pop is the greedy step

## The place value argument

A digit in an earlier place is worth ten times the digit after it. So the leftmost digit where the number can be improved is the one to improve, and a digit is an improvement to drop exactly when the digit after it is smaller.

The stack keeps the digits that are still candidates for that improvement, in non-decreasing order. When a smaller digit arrives, every larger digit at the top of the stack is worth less than it, so each of them is popped while removals remain. What is left after the scan is non-decreasing, which is why any removals still unused have to come off the end.

## Why the removals never run out early

Each pop uses exactly one removal, and the scan visits each digit once, so the stack can never be asked for more pops than there are removals. When removals remain at the end, the digits are already in order, and the largest of them are at the back, so trimming the tail is the only choice left.

## What the leading zeros do

A number may not begin with a zero, so zeros at the front are dropped after the removals are made. If everything is dropped, the answer is the number zero, not an empty string, which is the case that catches a reading that returns the empty string.

## The same argument in the previous rows

This is the same shape as the interval rows: a local comparison decides, and the sorted order that the stack maintains is what makes the local decision safe. The difference is that the order is maintained on the fly rather than by an initial sort.

![Diagram: why the pop is the greedy step](../diagrams/rkd-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[An earlier digit is worth more] --> B[Drop a digit when the next is smaller]
    B --> C[The stack keeps a non-decreasing run]
    C --> D[Unused removals come off the end]
    D --> E[Zeros drop and an empty answer is zero]
```

</details>
