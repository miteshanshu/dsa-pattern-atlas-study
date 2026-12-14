[Queue](../README.md) | [Repository root](../../README.md)

# Reverse Queue

## The row and what it asks

The row before this one built a stack out of a queue. This row keeps the queue and asks for the whole line in the opposite order: the value that arrived first must leave last, and every other value must follow it in reverse.

Two techniques are mapped to this row, and they are two ways of doing the same thing. A stack turns the order around because it gives out the last value it took, so draining the line onto a stack and pouring it back reverses it. Recursion turns the order around because the work happens on the way back up the calls, so no second container is needed at all.

## The guides this row uses

- [Stack Reversal Order](../../patterns/stack-reversal-order.md) already had a guide from the strings chapter, where a stack was used to read a sequence in the order it must be applied. This row reuses it and adds itself to that label's reviewed rows.
- [Recursion](../../patterns/recursion.md) had no guide, so this row creates it: the page, its diagram and a template implementation taken from the row's own recursive reversal.

## The two ways

- The stack way drains the line into a stack, one dequeue and one push per value, then pours it back, one pop and one enqueue per value. The line is empty in between and the order is reversed by the stack.
- The recursion way takes the front value, reverses the rest by the same call, and then enqueues the value it took. The value that was taken first is enqueued last, which is the reversal.
- Both move every value once out of the line and once back in, so both cost two passes and neither is cheaper in moves.
- The recursion uses no extra container, but it uses the call stack, so its depth is the number of values.

## The lesson

The line starts empty with four cells and takes `1` to `5`.

- The stack way drains all five values onto the stack, so the last value taken is on top, and pours them back: the line reads `5 4 3 2 1`.
- The counters read ten enqueues and five dequeues, with five pushes and five pops, because the five original values went in once and the five reversed values went back in.
- The recursion way runs the same script on a fresh line and reads the same `5 4 3 2 1` with the same counters, and its deepest call is five frames.

Two different machines, one order, one count.

## What the answer has to keep true

- Reversing twice restores the original order, on both ways.
- An empty line and a single value are unchanged, and neither way fails on them.
- The recursion stops at the empty line, which is its base case, and every call is strictly smaller.
- The stack way leaves the line empty for a moment, which is safe only because nothing reads it in between.
- Both ways agree on hundreds of random lines, in the tests and in the native harness.

## Where this goes next

The next row stops reversing and starts generating: a queue produces the binary numbers in order, one level at a time, by appending to each value it removes.


![Diagram: one line, two ways to turn it](../diagrams/08-reverse-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The line hands out the oldest first"]
 A --> B["A stack turns the order around"]
 B --> C["The recursion does it with no stack"]
```

</details>
