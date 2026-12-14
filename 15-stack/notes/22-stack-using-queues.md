[Stack](../README.md) | [Repository root](../../README.md)

# Stack Using Queues

## The row and what it asks

The last row made a stack answer a second question about itself. This row takes the stack's own machinery away: build a stack out of queues, using only the queue operations, and keep `push`, `pop`, `top` and `empty` behaving exactly as a stack does.

A queue hands out the oldest value first and a stack hands out the newest, so the two disagree about which end matters. The whole row is about that disagreement. Nothing about the stored values changes; only the order in which the structure is allowed to look at them.

The row has one mapped technique, [Queue Rotation](../../patterns/queue-rotation.md), and it had no guide before it, so this row creates the guide and its diagram.

## Why a queue is the wrong shape

A queue's `poll` gives the value that went in first, and a stack's `pop` has to give the value that went in last. The newest value sits at the back of the queue where nothing can reach it directly, so it has to be brought to the front before it can be taken out.

There are only two moments to do that work. Either the structure pays when a value goes in, so that every pop is a plain dequeue, or it pays when a value comes out, so that every push is a plain enqueue. Both are correct, and the difference is only where the cost lands.

## Two ways to pay

The first form keeps one queue. A push is an ordinary enqueue at the back, and a pop rotates the queue until the newest value reaches the front, then removes it. With a queue of size `n`, that is `n - 1` moves before the removal.

The second form keeps two queues. A push parks the new value in the spare queue, moves everything from the first queue behind it, and swaps the two queues, so the front of the first queue is always the newest value and a pop is a plain dequeue.

Both forms are in the package and both are checked against a plain stack.

## What the row counts

- One enqueue per push in both forms.
- One dequeue per pop in both forms.
- Rotations in the one-queue form, counted one per move from front to back.
- Moves in the two-queue form, counted one per value moved to the spare queue.
- The size, which both forms report after every operation.

## The lesson sequence

Push `1`, push `2`, push `3`, then pop once and ask for the top.

- The pop rotates twice, because the queue holds three values and two moves bring `3` to the front.
- The pop returns `3`, and the queue holds `1` then `2`.
- The top rotates once, reads `2`, and puts it back at the back, so the queue is unchanged in content and order.

One pop and one top cost three rotations in the one-queue form and three moves in the two-queue form, and both leave two values.

## What the answer has to keep true

- Both forms agree with a plain stack on sixty random sequences of pushes, pops, tops and empty checks.
- A top leaves the stack exactly as it found it, so asking twice gives the same answer.
- A single value can be topped and popped without rotating anything.
- Negative values are stored and returned unchanged, because the structure moves values and never reads them.
- An empty stack refuses `pop` and `top` instead of returning a guess.

## Where this goes next

The next row reverses a stack without a second stack, using recursion to hold the values that a loop would otherwise need. The practice problems here build the stack the problem asks for and replay a card reveal that rotates a deck.

![Diagram: building a stack out of queues](../diagrams/22-stack-using-queues.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push joins the back"]
 A --> B["Pop rotates to the newest"]
 B --> C["The front is the top"]
 C --> D["Rotation pays the cost"]
```

</details>
