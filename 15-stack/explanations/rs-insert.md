[Stack](../README.md) | [Repository root](../../README.md)

# Inserting at the Bottom

## The shape

`insertAtBottom` answers one question: how do you put a value under everything else when the only thing you can reach is the top?

The answer is to lift the top off, insert the value at the bottom of what remains, and then put the lifted value back. Each lift is one frame, so the recursion walks down the stack to the empty bottom, places the value there, and rebuilds the stack on the way back up.

## The insertion, step by step

With the stack holding `2`, `3` from bottom to top, and the value `1` to insert:

- The top is `3`, so it is lifted and the call repeats on `2`.
- The top is `2`, so it is lifted and the call repeats on the empty stack.
- The stack is empty, so `1` is pushed, which is the bottom.
- The frames unwind: `2` is pushed back, then `3` is pushed back.

The stack now holds `1`, `2`, `3` from bottom to top, and `1` is under both values that were already there.

## Why the order survives

Every lifted value is pushed back in the reverse order of lifting, and the frames unwind in exactly that order, so each value returns to the position it had. The only new position is the bottom, which was empty before the call.

That is why the insertion does not disturb the stack: it moves values out of the way and puts them back unchanged.

## The cost

The insertion costs one pop and one push for every value above the bottom, so its cost is the height of the stack, and the recursion depth is that same height. Used inside the reversal, the total is the sum of the heights, which is quadratic.

The form is worth choosing when a value has to go under everything and no second structure is allowed. With a list or a deque the same placement is a single insert at the front.

## Where it goes wrong

- Pushing the value before lifting the top, which puts it above everything instead of below.
- Pushing the lifted values back in the order they were lifted, which reverses the stack on the way out.
- Stopping at the last value rather than at the empty stack, which leaves the value above the bottom one.
- Counting the lifts as placements, which reports more placements than values.
- Recursing without a base case, which runs until the stack overflows.

![Diagram: inserting a value at the bottom](../diagrams/rs-insert.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Place a value at the bottom"]
 A --> B["Take the top off first"]
 B --> C["Place the value on the empty stack"]
 C --> D["Put the top back"]
```

</details>
