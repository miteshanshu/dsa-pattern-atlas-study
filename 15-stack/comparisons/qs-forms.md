[Stack](../README.md) | [Repository root](../../README.md)

# Rotate on Pop or Move on Push

## The same stack, two costs

Both forms use only queue operations and both answer `push`, `pop`, `top` and `empty` correctly. They differ in one decision: whether the ordering work happens while a value goes in or while it comes out.

The one-queue form keeps the queue in arrival order and rotates at removal time. The two-queue form keeps the queue in stack order and rebuilds that order at push time.

## The one-queue form

- One queue holds everything.
- A push is one enqueue and nothing else.
- A pop rotates `n - 1` times, then dequeues.
- A top rotates `n - 1` times, reads, and puts the value back.
- Push is constant, pop and top are linear in the size.

## The two-queue form

- Two queues take turns being the front queue.
- A push parks the value, moves everything behind it, and swaps.
- A pop is one dequeue and a top is one peek.
- Push is linear in the size, pop and top are constant.
- The spare queue is empty between operations, which is the invariant to watch.

## Counting the lesson in both

Push `1`, `2`, `3`, then pop once and top once:

- The one-queue form pays two rotations for the pop and one for the top, so three rotations in total.
- The two-queue form pays one move on the second push and two on the third, so three moves in total.
- Both return `3` from the pop and `2` from the top, and both end with two values.

The totals agree here because both forms do the same amount of ordering work for this sequence; they differ in when that work is charged.

## Choosing between them

Choose the one-queue form when pushes dominate, when the follow-up asks for a single queue, or when the code should stay short. Choose the two-queue form when removals dominate, or when the queue in use has no cheap way to move a value from front to back.

Neither form is faster overall. A sequence of `n` pushes followed by `n` pops costs the same quadratic total in both, and the difference only shows when the mix is lopsided.

## What both forms must keep true

- The same value is returned by `pop` and by `top` at every point.
- `top` changes nothing that the caller can observe.
- An empty stack refuses `pop` and `top`.
- The size reported after every operation matches a plain stack.

![Diagram: the same stack with the cost moved](../diagrams/qs-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rotate on pop"]
 A --> B["Move on push"]
 B --> C["Same stack, cost moved"]
```

</details>
