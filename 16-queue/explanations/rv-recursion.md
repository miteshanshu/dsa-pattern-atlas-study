[Queue](../README.md) | [Repository root](../../README.md)

# The Recursion Way

## Why recursion reverses

The recursive reversal does its work after the call returns. Each call takes the front value, reverses the rest, and only then enqueues the value it took. The first value taken is therefore enqueued by the last call to finish, which puts it at the back, and the last value taken is enqueued by the innermost call, which puts it at the front.

The order of the enqueues is the reverse of the order of the dequeues, and that is the whole reversal.

## The three parts

- The base case is an empty line, which is already reversed and needs no work.
- The smaller case is the line without its front value, which is one value shorter, so every call is strictly smaller.
- The work after the call is one enqueue, which is where the reversal actually happens.

## What it costs

- One dequeue and one enqueue per value, so `2n` calls, the same count as the stack way.
- No second container, because the line itself holds the values while the calls are open.
- The call stack, one frame per value, so the depth is `n` and a very long line can overflow it.

## What the counters show

On five values the line reads ten enqueues and five dequeues, exactly as the stack way does, and the deepest call is five frames. The two ways differ in where the values wait, not in how many times they move.

## When this is the right way

- The container may not be duplicated, so a second structure is not allowed.
- The problem is already expressed as a smaller case of itself, so the reversal fits inside a recursion that is doing other work.
- The depth is known to be small enough for the call stack.

## Where it goes wrong

- Enqueuing before the call instead of after it, which keeps the original order.
- Forgetting the base case, which recurses on an empty line forever.
- Counting the depth after the decrement, which reports zero.
- Using it on a line so long that the call stack overflows, when a loop or a stack would have been safe.


![Diagram: the work happens on the way back](../diagrams/rv-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the front value"]
 A --> B["Reverse the rest the same way"]
 B --> C["Put the front at the back"]
```

</details>
